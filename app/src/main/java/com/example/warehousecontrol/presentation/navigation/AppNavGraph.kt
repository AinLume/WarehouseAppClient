package com.example.warehousecontrol.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.warehousecontrol.data.auth.AuthManager
import com.example.warehousecontrol.data.preferences.ThemeMode
import com.example.warehousecontrol.presentation.components.AppBottomBar
import com.example.warehousecontrol.presentation.screens.auth.LoginScreen
import com.example.warehousecontrol.presentation.screens.auth.RegisterScreen
import com.example.warehousecontrol.presentation.screens.categories.CategoriesScreen
import com.example.warehousecontrol.presentation.screens.products.ProductsScreen
import com.example.warehousecontrol.presentation.screens.stats.StatsScreen
import com.example.warehousecontrol.presentation.screens.suppliers.SuppliersScreen
import com.example.warehousecontrol.presentation.screens.supplies.create.CreateSupplyScreen
import com.example.warehousecontrol.presentation.screens.supplies.list.SuppliesScreen
import com.example.warehousecontrol.presentation.screens.supplies.detail.SupplyDetailScreen
import com.example.warehousecontrol.presentation.screens.warehouses.list.WarehousesScreen
import com.example.warehousecontrol.presentation.screens.warehouses.detail.WarehouseDetailScreen
import com.example.warehousecontrol.presentation.screens.profile.ProfileScreen
import org.koin.compose.koinInject
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun AppNavGraph(
    authManager: AuthManager = koinInject(),
    onThemeChanged: ((ThemeMode) -> Unit)? = null
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val isAuthenticated by authManager.isAuthenticated.collectAsState(initial = null)
    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(isAuthenticated) {
        startDestination = if (isAuthenticated == true) {
            NavRoutes.WAREHOUSES
        } else {
            NavRoutes.LOGIN
        }
    }

    val bottomBarRoutes = listOf(
        NavRoutes.WAREHOUSES,
        NavRoutes.SUPPLIES,
        NavRoutes.STATS,
        NavRoutes.PROFILE
    )

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomBarRoutes) {
                AppBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        if (startDestination != null) {
            NavHost(
                navController = navController,
                startDestination = startDestination!!,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(NavRoutes.LOGIN) {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate(NavRoutes.WAREHOUSES) {
                                popUpTo(NavRoutes.LOGIN) { inclusive = true }
                            }
                        },
                        onNavigateToRegister = {
                            navController.navigate(NavRoutes.REGISTER)
                        }
                    )
                }
                composable(NavRoutes.REGISTER) {
                    RegisterScreen(
                        onRegisterSuccess = {
                            navController.navigate(NavRoutes.WAREHOUSES) {
                                popUpTo(NavRoutes.LOGIN) { inclusive = true }
                            }
                        },
                        onNavigateToLogin = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(NavRoutes.WAREHOUSES) {
                    WarehousesScreen(
                        onWarehouseClick = { id ->
                            navController.navigate(NavRoutes.warehouseDetail(id))
                        },
                        onProductsClick = { navController.navigate(NavRoutes.PRODUCTS) },
                        onSuppliersClick = { navController.navigate(NavRoutes.SUPPLIERS) },
                        onCategoriesClick = { navController.navigate(NavRoutes.CATEGORIES) }
                    )
                }
                composable(
                    route = NavRoutes.WAREHOUSE_DETAIL,
                    arguments = listOf(navArgument("warehouseId") { type = NavType.IntType })
                ) { backStack ->
                    val id = backStack.arguments?.getInt("warehouseId") ?: return@composable
                    WarehouseDetailScreen(
                        warehouseId = id,
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(NavRoutes.SUPPLIES) {
                    SuppliesScreen(
                        onSupplyClick = { id ->
                            navController.navigate(NavRoutes.supplyDetail(id))
                        },
                        onCreateClick = {
                            navController.navigate(NavRoutes.CREATE_SUPPLY)
                        }
                    )
                }
                composable(
                    route = NavRoutes.SUPPLY_DETAIL,
                    arguments = listOf(navArgument("supplyId") { type = NavType.LongType })
                ) { backStack ->
                    val id = backStack.arguments?.getLong("supplyId") ?: return@composable
                    SupplyDetailScreen(
                        supplyId = id,
                        onBack = { navController.popBackStack() }
                    )
                }
                composable(NavRoutes.CREATE_SUPPLY) {
                    CreateSupplyScreen(
                        onBack = { navController.popBackStack() },
                        onCreated = { supplyId ->
                            navController.navigate(NavRoutes.supplyDetail(supplyId)) {
                                popUpTo(NavRoutes.SUPPLIES)
                            }
                        }
                    )
                }
                composable(NavRoutes.STATS) {
                    StatsScreen()
                }
                composable(NavRoutes.PRODUCTS) {
                    ProductsScreen(onBack = { navController.popBackStack() })
                }
                composable(NavRoutes.SUPPLIERS) {
                    SuppliersScreen(onBack = { navController.popBackStack() })
                }
                composable(NavRoutes.CATEGORIES) {
                    CategoriesScreen(onBack = { navController.popBackStack() })
                }
                composable(NavRoutes.PROFILE) {
                    ProfileScreen(
                        onLogout = {
                            navController.navigate(NavRoutes.LOGIN) {
                                popUpTo(NavRoutes.WAREHOUSES) { inclusive = true }
                            }
                        },
                        onThemeChanged = onThemeChanged
                    )
                }
            }
        }
    }
}
