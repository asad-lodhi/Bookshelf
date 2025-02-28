package com.example.bookshelf.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bookshelf.R
import com.example.bookshelf.ui.theme.BookshelfTheme

@Composable
fun SplashScreen(modifier: Modifier = Modifier) {
    GradientBackground()
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 0.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.bookshelf_logo),
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.Center)
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
        ){
            Text(
                text = "Powered by",
                color = colorResource(R.color.lighter_brown),
                textAlign = TextAlign.Center,
                modifier = Modifier
            )
            Text(
                text = "Google Books API",
                color = colorResource(R.color.lighter_brown),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.height(16.dp))

        }

    }

}

@Composable
fun GradientBackground() {
    val gradient = Brush.linearGradient(
        listOf(
            colorResource(R.color.light_brown),
            colorResource(R.color.dark_brown),
            colorResource(R.color.darker_brown),
//            colorResource(R.color.red_test),
//            colorResource(R.color.yellow_test),
//            colorResource(R.color.green_test),
//            colorResource(R.color.blue_test)
        ),
        start = Offset(0f, 0f),
        end = Offset(0f, Float.POSITIVE_INFINITY)
    )
    Box(modifier = Modifier
        .fillMaxSize()
        .background(gradient)
    )
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun SplashScreenPreview() {
    BookshelfTheme {
        Surface {
            SplashScreen()
        }
    }
}