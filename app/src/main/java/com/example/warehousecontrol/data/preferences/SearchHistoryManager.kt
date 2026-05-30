package com.example.warehousecontrol.data.preferences

import android.content.Context
import android.content.Context.MODE_PRIVATE
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
private data class SearchHistoryData(
    val queries: List<String> = emptyList()
)

class SearchHistoryManager(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }

    private val _history = MutableStateFlow(loadHistory())
    val history: StateFlow<List<String>> = _history.asStateFlow()

    fun getHistory(): List<String> = _history.value

    fun addToHistory(query: String) {
        if (query.isBlank()) return

        val trimmedQuery = query.trim()
        val current = _history.value.toMutableList()

        current.remove(trimmedQuery)
        current.add(0, trimmedQuery)

        if (current.size > MAX_HISTORY_SIZE) {
            current.removeAt(current.size - 1)
        }

        _history.value = current
        saveHistory(current)
    }

    fun clearHistory() {
        _history.value = emptyList()
        saveHistory(emptyList())
    }

    private fun loadHistory(): List<String> {
        val jsonStr = prefs.getString(KEY_HISTORY, null) ?: return emptyList()
        return try {
            val data = json.decodeFromString<SearchHistoryData>(jsonStr)
            data.queries
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveHistory(queries: List<String>) {
        val data = SearchHistoryData(queries)
        val jsonStr = json.encodeToString(data)
        prefs.edit().putString(KEY_HISTORY, jsonStr).apply()
    }

    private companion object {
        const val PREFS_NAME = "search_history_prefs"
        const val KEY_HISTORY = "history"
        const val MAX_HISTORY_SIZE = 10
    }
}
