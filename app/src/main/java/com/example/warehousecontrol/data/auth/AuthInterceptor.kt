package com.example.warehousecontrol.data.auth

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class AuthInterceptor(
    private val tokenManager: TokenManager
) : Interceptor {

    companion object {
        const val HEADER_AUTHORIZATION = "Authorization"
        const val BEARER_PREFIX = "Bearer "
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // Skip auth for auth endpoints
        if (originalRequest.needAuth().not()) {
            return chain.proceed(originalRequest)
        }

        // Get current token and add to request
        val accessToken = runBlocking { tokenManager.accessToken.first() }

        if (accessToken != null) {
            val authenticatedRequest = originalRequest.newBuilder()
                .header(HEADER_AUTHORIZATION, BEARER_PREFIX + accessToken)
                .build()

            val response = chain.proceed(authenticatedRequest)

            // If 401, try to refresh token (TODO: implement refresh logic)
            if (response.code == 401) {
                response.close()
                // For now, just return the 401 response
                // TODO: Implement token refresh flow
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
