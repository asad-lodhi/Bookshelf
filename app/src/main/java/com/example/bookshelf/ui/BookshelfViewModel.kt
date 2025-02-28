package com.example.bookshelf.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bookshelf.BookshelfApplication
import com.example.bookshelf.data.BooksRepository
import com.example.bookshelf.network.Book
import com.example.bookshelf.network.BookDetail
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface BookshelfUiState {
    data class Success(val books: List<Book>?) : BookshelfUiState
    data class SuccessBook(val book: BookDetail) : BookshelfUiState
    object Error : BookshelfUiState
    object Loading : BookshelfUiState
}

//sealed interface BookDetailsUiState {
//    data class Success(val book: Book) : BookDetailsUiState
//    object Error : BookDetailsUiState
//    object Loading : BookDetailsUiState
//}

class BookshelfViewModel(
    private val booksRepository: BooksRepository
) : ViewModel() {

    var bookshelfUiState: BookshelfUiState by mutableStateOf(BookshelfUiState.Loading)
        private set

//    var booksSearched: String by mutableStateOf("inauthor:%22George+R+R+Martin")
    var searchInput: String by mutableStateOf("Game Of Thrones")

    var numberOfBooks: Int by mutableIntStateOf(0)

    var searchBarExpanded: Boolean by mutableStateOf(false)

    var searchedItems = mutableStateListOf<String>("Game Of Thrones")

    var bookId: String by mutableStateOf("")


    fun updateSearch(input: String) {
        searchInput = input
    }

    fun onSearch(input: String) {
        searchBarExpanded = false
        getSearchedBooks()
        if(searchedItems.contains(searchInput)) {
            searchedItems.remove(searchInput)
            searchedItems.add(index = 0, searchInput)
        } else {
            searchedItems.add(index = 0, searchInput)
        }

    }

    fun onExpandedChange(expanded: Boolean) {
        searchBarExpanded = !searchBarExpanded
    }

    fun clearQuery() {
        searchInput = ""
    }

    init {
        getSearchedBooks()
    }

    fun getSearchedBooks() {
        viewModelScope.launch {
            bookshelfUiState = try {
//                val listResult = BooksApi.retrofitService.getBooks()
//                val booksRepository = NetworkBooksRepository()
                /*TODO NEED TO SHOW NUMBER OF BOOKS FOUND*/
//                val listResult = booksRepository.getBooks()
//                BookshelfUiState.Success(
//                    "${listResult.size} books found"
//                )
//                val result = booksRepository.getBooks()[0]
                val listResult = booksRepository.getBooks(query = searchInput)

                numberOfBooks = listResult.size

                BookshelfUiState.Success(
//                    booksRepository.getBooks()[0]
                    books = listResult
                )
                //Caused from Internet connection issue
            } catch (e: IOException) {
                BookshelfUiState.Error
            }
            //Caused from bad HTTP request
            catch (e: HttpException) {
                numberOfBooks = 0
                BookshelfUiState.Success(books = null)
            }
        }
    }

    fun getSelectedBook() {
        viewModelScope.launch {
            bookshelfUiState = try {

                val result = booksRepository.getBook(query = bookId)

                BookshelfUiState.SuccessBook(book = result)

            } catch (e: IOException) {
                BookshelfUiState.Error
            } catch (e: HttpException) {
                BookshelfUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as BookshelfApplication)
                val booksRepository = application.container.booksRepository
                BookshelfViewModel(booksRepository = booksRepository)
            }
        }
    }

}

