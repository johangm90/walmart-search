package com.gapsi.prueba.domain.model

data class Product(
    val id: String,
    val title: String,
    val price: Double?,
    val thumbnail: String?,
    val brand: String?,
    val rating: Double?,
    val reviewCount: Int?,
    val availabilityStatus: String?
)
