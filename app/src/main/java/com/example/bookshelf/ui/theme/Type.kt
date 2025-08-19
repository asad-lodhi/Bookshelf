package com.example.bookshelf.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.unit.sp
import com.example.bookshelf.R

val Italianno = FontFamily(
    Font(
        resId = R.font.italianno_regular
    )
)

val Typography = Typography(    // for home screen title
    displayLarge = TextStyle(
        fontFamily = Italianno,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = 0.sp
    ),
    displayMedium = TextStyle(  //for title in details screen
        fontFamily = Italianno,
        fontWeight = FontWeight.Normal,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        letterSpacing = 0.sp,
        textIndent = TextIndent(
            firstLine = 24.sp,
            restLine = 24.sp
        ),
    )
)
