package com.gapsi.prueba.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.gapsi.prueba.presentation.screens.detail.ProductDetailScreen
import com.gapsi.prueba.presentation.screens.search.SearchScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Search
    ) {
        composable<AppDestination.Search> {
            SearchScreen(
                onProductClick = { product ->
                    navController.navigate(
                        AppDestination.ProductDetail(
                            productId = product.id,
                            title = product.title,
                            price = product.price ?: 0.0,
                            thumbnail = product.thumbnail ?: "",
                            brand = product.brand ?: "",
                            rating = product.rating ?: 0.0,
                            reviewCount = product.reviewCount ?: 0,
                            availabilityStatus = product.availabilityStatus ?: ""
                        )
                    )
                }
            )
        }

        composable<AppDestination.ProductDetail> { backStackEntry ->
            val dest: AppDestination.ProductDetail = backStackEntry.toRoute()
            ProductDetailScreen(
                destination = dest,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
