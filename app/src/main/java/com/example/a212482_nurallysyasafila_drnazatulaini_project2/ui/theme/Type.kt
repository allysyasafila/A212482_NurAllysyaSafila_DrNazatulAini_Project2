package com.example.a212482_nurallysyasafila_drnazatulaini_project2.ui.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.a212482_nurallysyasafila_drnazatulaini_lab5.R
val DMSerifDisplay = FontFamily(
    Font(
        R.font.dm_serif_display_regular
    )
)

val AROneSans = FontFamily(
    Font(R.font.ar_one_sans_regular),
    Font(R.font.ar_one_sans_bold, FontWeight.Bold)
)

// Default Material 3 typography values


val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = DMSerifDisplay,
        fontWeight = FontWeight.Normal ,
        fontSize = 36.sp
    ),
    displayMedium = TextStyle(
        fontFamily =AROneSans,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    //displaySmall = baseline.displaySmall.copy(fontFamily = displayFontFamily),
    //headlineLarge = baseline.headlineLarge.copy(fontFamily = displayFontFamily),
    //headlineMedium = baseline.headlineMedium.copy(fontFamily = displayFontFamily),
    //headlineSmall = baseline.headlineSmall.copy(fontFamily = displayFontFamily),
    //titleLarge = baseline.titleLarge.copy(fontFamily = displayFontFamily),
    //titleMedium = baseline.titleMedium.copy(fontFamily = displayFontFamily),
    //titleSmall = baseline.titleSmall.copy(fontFamily = displayFontFamily),
    bodyLarge = TextStyle(
        fontFamily = AROneSans,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    //bodyMedium = baseline.bodyMedium.copy(fontFamily = bodyFontFamily),
    //bodySmall = baseline.bodySmall.copy(fontFamily = bodyFontFamily),
    //labelLarge = baseline.labelLarge.copy(fontFamily = bodyFontFamily),
    //labelMedium = baseline.labelMedium.copy(fontFamily = bodyFontFamily),
    labelSmall = TextStyle(
        fontFamily = AROneSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    )
)

