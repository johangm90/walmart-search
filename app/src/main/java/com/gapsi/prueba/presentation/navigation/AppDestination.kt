package com.gapsi.prueba.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface AppDestination {
    @Serializable
    data object Search : AppDestination

    @Serializable
    data class ProductDetail(
        val productId: String,
        val title: String,
        val price: Double,
        val thumbnail: String,
        val brand: String,
        val rating: Double,
        val reviewCount: Int,
        val availabilityStatus: String
    ) : AppDestination
}
