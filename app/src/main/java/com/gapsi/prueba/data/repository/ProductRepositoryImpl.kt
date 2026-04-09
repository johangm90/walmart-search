package com.gapsi.prueba.data.repository

import com.gapsi.prueba.data.remote.WalmartApiService
import com.gapsi.prueba.data.remote.dto.currentPage
import com.gapsi.prueba.data.remote.dto.toProductList
import com.gapsi.prueba.data.remote.dto.totalCount
import com.gapsi.prueba.data.remote.dto.totalPages
import com.gapsi.prueba.domain.model.SearchResult
import com.gapsi.prueba.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: WalmartApiService
) : ProductRepository {

    override suspend fun searchProducts(keyword: String, page: Int): Result<SearchResult> {
        return try {
            val response = apiService.searchProducts(keyword = keyword, page = page)
            Result.success(
                SearchResult(
                    products = response.toProductList(),
                    currentPage = response.currentPage(),
                    totalPages = response.totalPages(),
                    totalResults = response.totalCount(),
                    keyword = keyword
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
