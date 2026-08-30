package me.texels.firebaseTest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CircuitColorScheme =
    darkColorScheme(

        primary = ElectricGreen,

        secondary = ElectricBlue,

        background = CircuitBlack,

        surface = CircuitDark,

        onPrimary = CircuitBlack,

        onSecondary = CircuitBlack,

        onBackground = CircuitText,

        onSurface = CircuitText,

        error = CircuitRed
    )

@Composable
fun Firebase_testTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = CircuitColorScheme,
        typography = Typography(),
        content = content
    )
}