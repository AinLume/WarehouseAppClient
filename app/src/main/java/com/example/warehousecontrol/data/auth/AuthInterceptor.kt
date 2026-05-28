package com.example.warehousecontrol.data.auth

import com.example.warehousecontrol.domain.usecase.auth.RefreshTokenUseCase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.util.concurrent.atomic.AtomicBoolean

class AuthInterceptor(
    private val tokenManager: TokenManager,
    private val refreshTokenUseCase: RefreshTokenUseCase
) : Interceptor {

    @Volatile
    private var isRefreshing = false
    private val refreshMutex = Any()

    companion object {
        const val HEADER_AUTHORIZATION = "Authorization"
        const val BEARER_PREFIX = "Bearer "
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        if (originalRequest.needAuth().not()) {
            return chain.proceed(originalRequest)
        }

        val accessToken = runBlocking { tokenManager.accessToken.first() }

        if (accessToken != null) {
            val authenticatedRequest = originalRequest.newBuilder()
                .header(HEADER_AUTHORIZATION, BEARER_PREFIX + accessToken)
                .build()

            var response = chain.proceed(authenticatedRequest)

            if (response.code == 401) {
                response.close()

                synchronized(refreshMutex) {
                    if (isRefreshing) {
                        val newAccessToken = runBlocking {
                            tokenManager.accessToken.first()
                        }
                        if (newAccessToken != null) {
                            val newRequest = originalRequest.newBuilder()
                                .header(HEADER_AUTHORIZATION, BEARER_PREFIX + newAccessToken)
                                .build()
                            response = chain.proceed(newRequest)
                        } else {
                            response = chain.proceed(originalRequest)
                        }
                    } else {
                        isRefreshing = true
                        try {
                            val refreshToken = runBlocking { tokenManager.refreshToken.first() }
                            if (refreshToken != null) {
                                try {
                                    val authToken = runBlocking {
                                        refreshTokenUseCase(refreshToken)
                                    }
                                    runBlocking {
                                        tokenManager.saveTokens(
                                            authToken.accessToken,
                                            authToken.refreshToken
                                        )
                                    }

                                    val newRequest = originalRequest.newBuilder()
                                        .header(
                                            HEADER_AUTHORIZATION,
                                            BEARER_PREFIX + authToken.accessToken
                                        )
                                        .build()
                                    response = chain.proceed(newRequest)
                                } catch (e: Exception) {
                                    runBlocking { tokenManager.clearTokens() }
                                    response = chain.proceed(originalRequest)
                                }
                            } else {
                                runBlocking { tokenManager.clearTokens() }
                                response = chain.proceed(originalRequest)
                            }
                        } finally {
                            isRefreshing = false
                        }
                    }
                }
            }

            return response
        }

        return chain.proceed(originalRequest)
    }

    private fun Request.needAuth(): Boolean {
        val path = url.encodedPath
        return !path.startsWith("/api/v1/auth/login") &&
                !path.startsWith("/api/v1/auth/register") &&
                !path.startsWith("/api/v1/auth/refresh") &&
                !path.equals("/api/v1/health")
    }
}
