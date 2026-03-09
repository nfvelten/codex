package dev.nfvelten.codex.data

import dev.nfvelten.codex.domain.Book

interface SearchSource {
    val name: String
    suspend fun search(query: String): List<Book>
}

class SearchRepository(
    private val sources: List<SearchSource> = emptyList()
) {
    suspend fun search(query: String): List<Book> {
        return sources.flatMap { source ->
            runCatching { source.search(query) }.getOrElse { emptyList() }
        }
    }
}
