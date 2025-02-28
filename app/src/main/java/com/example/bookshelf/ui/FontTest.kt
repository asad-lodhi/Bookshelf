package com.example.bookshelf.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.bookshelf.ui.theme.BookshelfTheme

@Composable
fun FontTest(
    modifier: Modifier = Modifier,
    text: String
) {
    Box(
        modifier = Modifier
//            .fillMaxSize()
//            .padding(horizontal = 30.dp)
//            .background(color = Color.Yellow)
//            .wrapContentSize()
        ,
        contentAlignment = Alignment.Center,

    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.displayLarge,
            fontSize = 70.sp,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth()
//                .padding(16.dp)
                .background(color = Color.Green)
//                .padding(16.dp)
//                .displayCutoutPadding()
//                .offset(x = 10.dp)
//                .padding(horizontal = 30.dp)
//                .fillMaxWidth()
                    ,
            textAlign = TextAlign.Center,

        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TestPreview() {
    BookshelfTheme {
        FontTest(
            text = "yyyyyyyyyyyyyyyyy"
        )
    }
}