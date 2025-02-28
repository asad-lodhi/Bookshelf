package com.example.bookshelf.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

//@Serializable
//data class Book(
//    val id: String,
//    val thumbnail: String
//)
//
//@Serializable
//data class BookResponse(
//    val kind: String,
//    val totalItems: Int,
//    val items: List<Book>
//)

@Serializable
data class BookResponse(
//    val kind: String?,
//    val totalItems: Int?,
    val items: List<Book>? = null
//    val items: List<Book>
)

@Serializable
data class Book(
    val id: String,
//    val selfLink: String? = null,
//    val volumeInfo: VolumeInfo? = null
//    val selfLink: String,
    val volumeInfo: BasicVolumeInfo
)

@Serializable
data class BasicVolumeInfo(
//    val title: String? = null,
//    val subtitle: String? = null,
//    val authors: List<String>? = null,
//    val publisher: String? = null,
//    val publishedDate: String? = null,
//    val description: String? = null,
//    val pageCount: Int? = null,
//    val categories: List<String>? = null,
    val imageLinks: ThumbnailLink? = null
//    val imageLinks: ImageLinks
//    val infoLink: String? = null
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

//@Serializable
//data class LargeImageLink(
//    val large: String? = null
//)
