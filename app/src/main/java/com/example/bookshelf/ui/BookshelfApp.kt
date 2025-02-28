package com.example.bookshelf.ui

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

enum class Bookshelf() {
    Splash,
    Home,
    BookDetails
}

@Composable
fun BookshelfApp() {

    val navController: NavHostController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = Bookshelf.valueOf(
        backStackEntry?.destination?.route ?: Bookshelf.Home.name
    )

    val bookshelfViewModel: BookshelfViewModel = viewModel(factory = BookshelfViewModel.Factory)
    val bookshelfUiState: BookshelfUiState = bookshelfViewModel.bookshelfUiState
    val activity = LocalContext.current as Activity

    NavHost(
        navController = navController,
        startDestination = Bookshelf.Splash.name
    ) {
        composable(route = Bookshelf.Splash.name) {
            SplashScreen()
            LaunchedEffect(Unit) {
                delay(3000)
                navController.navigate(Bookshelf.Home.name)
            }
        }
        composable(route = Bookshelf.Home.name) {
            HomeScreen(
                bookshelfUiState = bookshelfUiState,
                bookshelfViewModel = bookshelfViewModel,
                onBackPressed = { activity.finish() },
                retryAction = bookshelfViewModel::getSearchedBooks,
                onBookClicked = {
                    bookshelfViewModel::getSelectedBook.invoke()
                    navController.navigate(Bookshelf.BookDetails.name)
                },
            )
        }

        composable(route = Bookshelf.BookDetails.name) {
            DetailsScreen(
                bookshelfUiState = bookshelfUiState,
                retryAction = bookshelfViewModel::getSelectedBook,
                onBackPressed = {
                    bookshelfViewModel::getSearchedBooks.invoke()
                    navController.popBackStack()
                }
            )
        }

    }


}


//@Preview(
//    showBackground = true,
//    showSystemUi = true
//)
//@Composable
//fun BookshelfTopAppBarPreview() {
//    BookshelfTheme {
//        BookshelfTopAppBar(
//            scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
//            numberOfBooks = "10 books found",
//            searchBarExpanded = false,
//            onExpandedChange = {},
//            query = "",
//            onQueryChange = {},
//            onSearch = {},
//            clearQuery = {}
//        )
//    }
//}