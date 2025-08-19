package com.example.bookshelf.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.bookshelf.R
import com.example.bookshelf.network.BookDetail
import com.example.bookshelf.network.DetailedVolumeInfo
import com.example.bookshelf.ui.common.ErrorScreen
import com.example.bookshelf.ui.common.LoadingScreen
import com.example.bookshelf.ui.theme.BookshelfTheme

@Composable
fun DetailsScreen(
    bookshelfUiState: BookshelfUiState,
    retryAction: () -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler {
        onBackPressed()
    }
    when (bookshelfUiState) {
        is BookshelfUiState.Loading -> ErrorScreen(
            retryAction = retryAction,
            modifier.fillMaxSize()
        )

        is BookshelfUiState.SuccessBook ->
            BookDetailsScreen(
                book = bookshelfUiState.book,
                modifier
            )
        else -> LoadingScreen(modifier.fillMaxSize())
    }
}

@Composable
fun BookDetailsScreen(
    book: BookDetail,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                top = 32.dp,
                start = 24.dp,
                end = 24.dp,
                bottom = 32.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = book.volumeInfo.title ?: stringResource(R.string.no_title_found),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .offset(x = (-12).dp),
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2
        )
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(book.volumeInfo.imageLinks?.thumbnail?.replace("http", "https"))
                .crossfade(true)
                .build(),
            error = painterResource(R.drawable.image_error),
            placeholder = painterResource(R.drawable.loading),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = 8.dp,
                    bottom = 16.dp
                )
                .weight(1f)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = MaterialTheme.shapes.small
                )
        ) {
            Text(
                text = book.volumeInfo.description ?: stringResource(R.string.no_description_found),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(
                        state = rememberScrollState(initial = 0)
                    )
                    .padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DetailsScreenPreview() {
    BookshelfTheme {
        BookDetailsScreen(
            book = BookDetail(
                id = "",
                volumeInfo = DetailedVolumeInfo()
            )
        )
    }
}