package com.gapsi.prueba.data.remote

import com.gapsi.prueba.data.remote.dto.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WalmartApiService {

    @GET("wlm/walmart-search-by-keyword")
    suspend fun searchProducts(
        @Query("keyword") keyword: String,
        @Query("page") page: Int = 1,
        @Query("sortBy") sortBy: String = "best_match"
    ): SearchResponseDto
}
