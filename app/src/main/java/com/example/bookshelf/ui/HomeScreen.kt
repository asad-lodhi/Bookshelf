@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.bookshelf.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.bookshelf.R
import com.example.bookshelf.network.Book
import com.example.bookshelf.ui.common.ErrorScreen
import com.example.bookshelf.ui.common.LoadingScreen
import com.example.bookshelf.ui.theme.BookshelfTheme
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    bookshelfUiState: BookshelfUiState,
    bookshelfViewModel: BookshelfViewModel,
    onBackPressed: () -> Unit,
    retryAction: () -> Unit,
    onBookClicked: () -> Unit,
    modifier: Modifier = Modifier,
//    contentPadding: PaddingValues = PaddingValues(0.dp)
){
    BackHandler(
        enabled = true,
        onBack = onBackPressed
    )
    when(bookshelfUiState) {
        is BookshelfUiState.Error ->
            ErrorScreen(
            retryAction = retryAction,
            modifier.fillMaxSize()
        )

        is BookshelfUiState.Success ->
//            ResultScreen(bookshelfUiState.books, modifier.padding(
//                top = contentPadding.calculateTopPadding()))

//            BookCard(book = bookshelfUiState.books, modifier = modifier.fillMaxSize())

            BooksGridScreen(
                bookshelfViewModel = bookshelfViewModel,
                books = bookshelfUiState.books,
                onBookClicked = onBookClicked,
                modifier = modifier
//                    .background(MaterialTheme.colorScheme.primaryContainer)
            )

        else -> LoadingScreen(modifier.fillMaxSize())

    }
}

@Composable
fun BookCard(book: Book, modifier:Modifier = Modifier) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(book.volumeInfo.imageLinks?.thumbnail?.replace("http", "https"))
                .crossfade(true)
                .build(),
            error = painterResource(R.drawable.image_error),
            placeholder = painterResource(R.drawable.loading),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun BooksGridScreen(
    bookshelfViewModel: BookshelfViewModel,
    books: List<Book>?,
    onBookClicked: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val verticalGridState = rememberLazyGridState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            BookshelfTopAppBar(
                scrollBehavior = scrollBehavior,
                query = bookshelfViewModel.searchInput,
                onQueryChange = bookshelfViewModel::updateSearch,
                onSearch =
                {
                    coroutineScope.launch {
                        verticalGridState.animateScrollToItem(0)
                        bookshelfViewModel::onSearch.invoke("")
                    }
                }
                ,
                numberOfBooks = "${bookshelfViewModel.numberOfBooks} books found",
                searchBarExpanded = bookshelfViewModel.searchBarExpanded,
                onExpandedChange = bookshelfViewModel::onExpandedChange,
                clearQuery = bookshelfViewModel::clearQuery,
                searchedItems = bookshelfViewModel.searchedItems,
                onHistoryItemClick = bookshelfViewModel::updateSearch
            )
        }
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(150.dp),
                modifier = modifier.padding(horizontal = 4.dp),
                state = verticalGridState,
                contentPadding = contentPadding
            ) {
                items(items = books ?: listOf(), key = { book -> book.id }) { book ->
                    BookCard(
                        book = book,
                        modifier = modifier
                            .padding(4.dp)
//                .fillMaxWidth()
                            .aspectRatio(0.7f)
                            .clickable(
                                onClick = {
                                    bookshelfViewModel.bookId = book.id
                                    onBookClicked()
                                }
                            )
                    )
                }
            }
        }
    }
}

    @Composable
    fun BookshelfTopAppBar(
        scrollBehavior: TopAppBarScrollBehavior,
        query: String,
        onQueryChange: (String) -> Unit,
        onSearch: (String) -> Unit,
        numberOfBooks: String,
        searchBarExpanded: Boolean,
        onExpandedChange: (Boolean) -> Unit,
        clearQuery: () -> Unit,
        searchedItems: List<String>,
        onHistoryItemClick: (String) -> Unit,
        modifier: Modifier = Modifier
    ) {
        CenterAlignedTopAppBar(
            scrollBehavior = scrollBehavior,
            expandedHeight =
            if (searchBarExpanded) {
                400.dp
            } else {
                200.dp
            },
            title = {
                Column(
                    modifier = Modifier
//                    .wrapContentHeight()
                    ,
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Bookshelf",
                        style = MaterialTheme.typography.displayLarge,
                        modifier = Modifier
                    )
                    SearchBar(
                        modifier = Modifier,
                        inputField = {
                            SearchBarDefaults.InputField(
                                query = query,
                                onQueryChange = onQueryChange,
                                onSearch = onSearch,
                                expanded = searchBarExpanded,
                                onExpandedChange = onExpandedChange,
                                placeholder = {
                                    Text(text = "Search")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = null
                                    )
                                },
                                trailingIcon = {
                                    if(searchBarExpanded) {
                                        Icon(
                                            modifier = Modifier.clickable {
                                                if(query.isNotEmpty()) {
                                                    clearQuery.invoke()
                                                } else {
                                                    onExpandedChange.invoke(false)
                                                }
                                            },
                                            imageVector = Icons.Default.Close,
                                            contentDescription = null
                                        )
                                    }

                                }
                            )
                        },
                        expanded = searchBarExpanded,
                        onExpandedChange = onExpandedChange,
                    ) {
                        searchedItems.forEach {
                            Row(
                                modifier = Modifier
                                    .padding(all = 14.dp)
                                    .clickable(
                                        onClick = {
                                            onHistoryItemClick.invoke(it)
                                        }
                                    )
                            ) {
                                Icon(
                                    modifier = Modifier.padding(end = 10.dp),
                                    imageVector = Icons.Default.History,
                                    contentDescription = null
                                )
                                Text(
                                    text = it,
                                )
                            }
                        }

                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = numberOfBooks,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
//                        .align(Alignment.CenterHorizontally)
                    )
                }
            },
            modifier = modifier
//            .wrapContentHeight()
        )
    }

@Composable
fun ResultScreen(books:String, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Text(text = books)
    }
}



//@Preview(showBackground = true)
//@Composable
//fun BooksGridScreenPreview() {
//    BookshelfTheme {
//        val mockData = List(10) {
//            Book(
//                id = "$it",
//                volumeInfo = BasicVolumeInfo()
//            )
//             }
//        BooksGridScreen(books = mockData)
//    }
//}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview() {
    BookshelfTheme {
        ErrorScreen(retryAction = {  })
    }
}