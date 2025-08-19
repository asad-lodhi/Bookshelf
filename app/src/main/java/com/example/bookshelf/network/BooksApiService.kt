package com.example.bookshelf.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes?maxResults=40")
    suspend fun getBooks(
        @Query("q") searchedBooks: String,
    ): BookResponse

    @GET("volumes/{id}")
    suspend fun getBook(
        @Path("id") bookId: String
    ): BookDetail
}