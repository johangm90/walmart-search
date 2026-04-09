package com.gapsi.prueba.domain.model

data class SearchResult(
    val products: List<Product>,
    val currentPage: Int,
    val totalPages: Int,
    val totalResults: Int,
    val keyword: String
)
