package dev.nfvelten.codex.domain

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: String? = null,
    val language: String? = null,
    val format: String? = null,
    val size: String? = null,
    val downloadUrl: String? = null,
    val coverUrl: String? = null,
    val isbn: String? = null,
)
