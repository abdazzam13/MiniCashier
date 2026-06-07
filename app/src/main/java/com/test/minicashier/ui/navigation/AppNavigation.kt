package com.test.minicashier.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.test.minicashier.ui.cart.CartScreen
import com.test.minicashier.ui.detail.DetailScreen
import com.test.minicashier.ui.home.HomeScreen
import com.test.minicashier.ui.login.LoginScreen
import com.test.minicashier.utils.SharedPrefsManager

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETAIL = "detail/{productId}"
    const val CART = "cart"

    fun detailRoute(productId: Int) = "detail/$productId"
}

@Composable
fun AppNavigation(prefsManager: SharedPrefsManager) {
    val navController = rememberNavController()
    val start = if (prefsManager.isLoggedIn()) Routes.HOME else Routes.LOGIN

    NavHost(navController = navController, startDestination = start) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(Routes.detailRoute(productId))
                },
                onCartClick = {
                    navController.navigate(Routes.CART)
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: return@composable
            DetailScreen(
                productId = productId,
                onBack = { navController.popBackStack() },
                onCartClick = { navController.navigate(Routes.CART) }
            )
        }

        composable(Routes.CART) {
            val context = LocalContext.current
            CartScreen(
                onBack = { navController.popBackStack() },
                onCheckoutSuccess = { _, _ ->
                    navController.popBackStack(Routes.HOME, inclusive = false)
                    Toast.makeText(context, "Pesanan berhasil dibuat!", Toast.LENGTH_LONG).show()
                }
            )
        }
    }
}
