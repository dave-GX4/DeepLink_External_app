package com.david.deeplinks.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import com.david.deeplinks.features.applinks.AppLinkPage
import com.david.deeplinks.features.home.HomeScreen
import com.david.deeplinks.features.weblinks.WebLinkPage
import androidx.core.net.toUri
import com.david.deeplinks.features.externallinks.ExternalLinkPage

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Home) {

        composable<Home> {
            HomeScreen(
                onNavigateToWeb = { url ->
                    navController.navigate(url.toUri())
                },
                onNavigateToApp = { url ->
                    navController.navigate(url.toUri())
                }
            )
        }

        composable<WebLinks>(
            deepLinks = listOf(
                navDeepLink<WebLinks>(basePath = "https://www.eneba.com/store/games")
            )
        ) {
            WebLinkPage()
        }

        composable<AppLinks>(
            deepLinks = listOf(
                navDeepLink<AppLinks>(basePath = "appdavid://applinks")
            )
        ) {
            AppLinkPage()
        }

        composable(
            route = "payment_success?orderId={orderId}",
            deepLinks = listOf(
                navDeepLink {
                    // Esto escucha el regreso del navegador
                    uriPattern = "appdavid://payment/success?orderId={orderId}"
                }
            )
        ) {
            ExternalLinkPage(
                onGoBack = { navController.navigate("home") }
            )
        }
    }
}