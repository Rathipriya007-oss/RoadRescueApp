package com.roadrescue.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.roadrescue.app.ui.screens.AboutScreen
import com.roadrescue.app.ui.screens.ChatScreen
import com.roadrescue.app.ui.screens.HomeScreen
import com.roadrescue.app.ui.screens.IntroScreen
import com.roadrescue.app.ui.screens.LoginScreen
import com.roadrescue.app.ui.screens.ShopScreen
import com.roadrescue.app.ui.screens.SignUpScreen

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
    const val INTRO = "intro"
    const val SHOP = "shop"
    const val ABOUT = "about"
    const val CHAT = "chat"
}

@Composable
fun AppNav(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(Routes.SIGNUP)
                }
            )
        }
        composable(Routes.SIGNUP) {
            SignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onGetStarted = {
                    navController.navigate(Routes.INTRO)
                }
            )
        }
        composable(Routes.INTRO) {
            IntroScreen(
                onLocationFound = { lat, lng ->
                    navController.navigate(Routes.SHOP)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.SHOP) {
            ShopScreen(
                onAboutClick = {
                    navController.navigate(Routes.ABOUT)
                },
                onOpenChatClick = {
                    navController.navigate(Routes.CHAT)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.ABOUT) {
            AboutScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.CHAT) {
            ChatScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}