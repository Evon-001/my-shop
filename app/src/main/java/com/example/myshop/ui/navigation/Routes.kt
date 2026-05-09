package com.example.myshop.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Home : Screen("home")
    object Category : Screen("category")
    object Shop : Screen("shop")
    object KidsItems : Screen("kids_items")
    object KidsStaff : Screen("kids_staff")
    object AddProduct : Screen("add_product")
    object ViewProducts : Screen("view_products")
    object UpdateProduct : Screen("update_product/{productId}") {
        fun createRoute(productId: Int) = "update_product/$productId"
    }
}
