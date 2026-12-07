package com.moussa79m.ecommerce_app.ui

import com.moussa79m.ecommerce_app.ui.Screens.HomeScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.moussa79m.ecommerce_app.ui.Pages.CategoryProductPage
import com.moussa79m.ecommerce_app.ui.Pages.CheckoutPage
import com.moussa79m.ecommerce_app.ui.Pages.ProductDetailsPage
import com.moussa79m.ecommerce_app.ui.Screens.AuthScreen
import com.moussa79m.ecommerce_app.ui.Screens.LoginScreen
import com.moussa79m.ecommerce_app.ui.Screens.SignupScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val isLoggedIn = Firebase.auth.currentUser != null
    val firstPage = if (isLoggedIn) "HomeScreen" else "AuthScreen"
    val navController = rememberNavController()
    GlobalNavigation.navController = navController
    NavHost(navController = navController, startDestination = firstPage, modifier = modifier) {
        composable("AuthScreen") { AuthScreen(modifier, navController) }
        composable("SignupScreen") { SignupScreen(navController) }
        composable("LoginScreen") { LoginScreen(navController) }
        composable("HomeScreen") { HomeScreen(navController = navController) }
        composable("CheckoutPage") { CheckoutPage( modifier) }

        composable("category-products/{categoryId}") {
            var categoryId=it.arguments?.getString("categoryId")
            CategoryProductPage(modifier,categoryId?:"") }

        composable("product-details/{productId}") {backStackEntry->
            val productId=backStackEntry.arguments?.getString("productId")
            ProductDetailsPage(modifier,productId?:"")
        }

    }
}

object GlobalNavigation {
    lateinit var navController: NavHostController
}

