package com.gapsi.prueba.presentation.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gapsi.prueba.domain.model.Product
import com.gapsi.prueba.domain.usecase.ClearSearchHistoryUseCase
import com.gapsi.prueba.domain.usecase.GetSearchHistoryUseCase
import com.gapsi.prueba.domain.usecase.SaveSearchQueryUseCase
import com.gapsi.prueba.domain.usecase.SearchProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val searchQuery: String = "",
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val currentPage: Int = 1,
    val totalPages: Int = 1,
    val hasSearched: Boolean = false,
    val showHistory: Boolean = false
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchProductsUseCase: SearchProductsUseCase,
    private val getSearchHistoryUseCase: GetSearchHistoryUseCase,
    private val saveSearchQueryUseCase: SaveSearchQueryUseCase,
    private val clearSearchHistoryUseCase: ClearSearchHistoryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    val searchHistory: StateFlow<List<String>> = getSearchHistoryUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun onQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query, showHistory = query.isBlank()) }
    }

    fun onSearchFocused() {
        _uiState.update { it.copy(showHistory = _uiState.value.searchQuery.isBlank()) }
    }

    fun onSearchUnfocused() {
        _uiState.update { it.copy(showHistory = false) }
    }

    fun search(keyword: String = _uiState.value.searchQuery) {
        if (keyword.isBlank()) return
        _uiState.update {
            it.copy(
                searchQuery = keyword,
                isLoading = true,
                error = null,
                products = emptyList(),
                currentPage = 1,
                hasSearched = true,
                showHistory = false
            )
        }
        viewModelScope.launch {
            saveSearchQueryUseCase(keyword)
            searchProductsUseCase(keyword, page = 1).fold(
                onSuccess = { result ->
                    _uiState.update { state ->
                        state.copy(
                            products = result.products,
                            isLoading = false,
                            currentPage = result.currentPage,
                            totalPages = result.totalPages,
                            error = null
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            error = error.localizedMessage ?: "Error desconocido"
                        )
                    }
                }
            )
        }
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (state.isLoadingMore || state.isLoading) return
        // Guard: API may report page >= totalPages before the last real page
        if (state.currentPage >= state.totalPages) return

        val nextPage = state.currentPage + 1
        _uiState.update { it.copy(isLoadingMore = true) }

        viewModelScope.launch {
            searchProductsUseCase(state.searchQuery, page = nextPage).fold(
                onSuccess = { result ->
                    _uiState.update { currentState ->
                        // distinctBy guards against the Walmart API returning the same
                        // product ID on multiple pages, which would crash LazyColumn.
                        val merged = (currentState.products + result.products)
                            .distinctBy { it.id }
                        currentState.copy(
                            products = merged,
                            isLoadingMore = false,
                            currentPage = result.currentPage,
                            totalPages = result.totalPages
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoadingMore = false,
                            error = error.localizedMessage ?: "Error al cargar más productos"
                        )
                    }
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun clearHistory() {
        viewModelScope.launch {
            clearSearchHistoryUseCase()
        }
    }
}
