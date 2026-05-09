package com.example.myshop.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myshop.ui.screens.category.CategoryScreen
import com.example.myshop.ui.screens.home.HomeScreen
import com.example.myshop.ui.screens.kids.KidsItemsScreen
import com.example.myshop.ui.screens.kids.KidsStaffScreen
import com.example.myshop.ui.screens.login.LoginScreen
import com.example.myshop.ui.screens.products.AddProductScreen
import com.example.myshop.ui.screens.products.UpdateProductScreen
import com.example.myshop.ui.screens.products.ViewProductsScreen
import com.example.myshop.ui.screens.shop.ShopHereScreen
import com.example.myshop.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Splash.route,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToKids = {
                    navController.navigate(Screen.KidsItems.route)
                },
                onNavigateToCategories = {
                    navController.navigate(Screen.Category.route)
                },
                onNavigateToCart = {
                    // Navigate to cart if implemented
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Category.route) {
            CategoryScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onCategoryClick = { _ ->
                    // For now, most categories lead to KidsItems with that category selected
                    // You could pass the category name as an argument
                    navController.navigate(Screen.KidsItems.route)
                }
            )
        }
        composable(Screen.Shop.route) {
            ShopHereScreen(
                onExploreKids = {
                    navController.navigate(Screen.KidsItems.route)
                },
                onViewStaff = {
                    navController.navigate(Screen.KidsStaff.route)
                },
                onAddProduct = {
                    navController.navigate(Screen.AddProduct.route)
                },
                onViewInventory = {
                    navController.navigate(Screen.ViewProducts.route)
                },
            )
        }
        composable(Screen.KidsItems.route) {
            KidsItemsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
            )
        }
        composable(Screen.KidsStaff.route) {
            KidsStaffScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.AddProduct.route) {
            AddProductScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.ViewProducts.route) {
            ViewProductsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onEditProduct = { productId ->
                    navController.navigate(Screen.UpdateProduct.createRoute(productId))
                }
            )
        }
        composable(
            route = Screen.UpdateProduct.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            UpdateProductScreen(
                productId = productId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
