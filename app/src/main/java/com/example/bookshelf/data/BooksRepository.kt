package com.example.bookshelf.data

import com.example.bookshelf.network.Book
import com.example.bookshelf.network.BookDetail
import com.example.bookshelf.network.BooksApiService

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
    suspend fun getBook(query: String): BookDetail
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<Book> =
        booksApiService.getBooks(searchedBooks = query).items ?: emptyList()

    override suspend fun getBook(query: String): BookDetail =
        booksApiService.getBook(bookId = query)

}