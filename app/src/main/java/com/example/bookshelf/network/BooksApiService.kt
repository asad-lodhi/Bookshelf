package com.example.bookshelf.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

//private const val BASE_URL =
////    "https://www.googleapis.com/books/v1/volumes?q=google"
//    "https://www.googleapis.com/books/v1/"
//
//private val json = Json { ignoreUnknownKeys = true }
//
//private val retrofit = Retrofit.Builder()
//    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
//    .baseUrl(BASE_URL)
//    .build()

//var seachedBook: String by mutableStateOf("volumes?q=inauthor:%22George+R+R+Martin")

interface BooksApiService {
    @GET("volumes?maxResults=40")
//    @GET("volumes?q=dvhdsfklghddfdfkgjdfhkdfgsslg")
    suspend fun getBooks(
        @Query("q") searchedBooks: String,
    ) : BookResponse

    @GET("volumes/{id}")
    suspend fun getBook(
        @Path("id") bookId: String
    ) : BookDetail
}

//object BooksApi {
//    val retrofitService : BooksApiService by lazy {
//        retrofit.create(BooksApiService::class.java) }
//}