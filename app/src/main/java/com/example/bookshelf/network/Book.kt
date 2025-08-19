package com.example.bookshelf.network

import kotlinx.serialization.Serializable

@Serializable
data class BookResponse(
    val items: List<Book>? = null
)

@Serializable
data class Book(
    val id: String,
    val volumeInfo: BasicVolumeInfo
)

@Serializable
data class BasicVolumeInfo(
    val imageLinks: ThumbnailLink? = null
)

@Serializable
data class ThumbnailLink(
    val thumbnail: String
)

@Serializable
data class BookDetail(
    val id: String,
    val volumeInfo: DetailedVolumeInfo
)

@Serializable
data class DetailedVolumeInfo(
    val title: String? = null,
    val description: String? = null,
    val imageLinks: ThumbnailLink? = null
)
