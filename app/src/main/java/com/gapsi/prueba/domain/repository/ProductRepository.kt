package com.gapsi.prueba.domain.repository

import com.gapsi.prueba.domain.model.SearchResult

interface ProductRepository {
    suspend fun searchProducts(keyword: String, page: Int): Result<SearchResult>
}
