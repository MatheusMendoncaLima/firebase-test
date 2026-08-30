package me.texels.firebaseTest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import me.texels.firebaseTest.ui.theme.Firebase_testTheme
import me.texels.firebaseTest.navigation.AppNavigation


class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContent {

            Firebase_testTheme {

                AppNavigation()
            }
        }
    }
}