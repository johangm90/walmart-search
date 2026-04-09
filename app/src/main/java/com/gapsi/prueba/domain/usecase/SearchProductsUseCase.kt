package com.gapsi.prueba.domain.usecase

import com.gapsi.prueba.domain.model.SearchResult
import com.gapsi.prueba.domain.repository.ProductRepository
import javax.inject.Inject

class SearchProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(keyword: String, page: Int = 1): Result<SearchResult> {
        if (keyword.isBlank()) return Result.failure(IllegalArgumentException("Keyword cannot be empty"))
        return repository.searchProducts(keyword.trim(), page)
    }
}
