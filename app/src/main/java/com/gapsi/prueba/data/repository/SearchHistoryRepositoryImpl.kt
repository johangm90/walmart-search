package com.gapsi.prueba.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.gapsi.prueba.domain.repository.SearchHistoryRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "search_history")

class SearchHistoryRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context
) : SearchHistoryRepository {

    companion object {
        private val SEARCH_HISTORY_KEY = stringSetPreferencesKey("search_queries")
        private const val MAX_HISTORY_SIZE = 20
    }

    override fun getSearchHistory(): Flow<List<String>> =
        context.dataStore.data.map { preferences ->
            preferences[SEARCH_HISTORY_KEY]?.toList()?.reversed() ?: emptyList()
        }

    override suspend fun addSearchQuery(query: String) {
        val trimmed = query.trim()
        if (trimmed.isBlank()) return
        context.dataStore.edit { preferences ->
            val current = preferences[SEARCH_HISTORY_KEY]?.toMutableSet() ?: mutableSetOf()
            // Remove if already exists (to re-add at top via reversed order)
            current.remove(trimmed)
            if (current.size >= MAX_HISTORY_SIZE) {
                val oldest = current.first()
                current.remove(oldest)
            }
            current.add(trimmed)
            preferences[SEARCH_HISTORY_KEY] = current
        }
    }

    override suspend fun clearHistory() {
        context.dataStore.edit { preferences ->
            preferences.remove(SEARCH_HISTORY_KEY)
        }
    }
}
