package com.example.a30days

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.activity.compose.LocalActivity
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30days.ui.theme._30DaysTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30DaysTheme {
                Surface {
                    val windowSize = calculateWindowSizeClass(this)
                    A30DaysApp(
                        windowSize = windowSize.widthSizeClass
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Preview(showBackground = true, widthDp = 1000)
@Composable
fun TabletScreenAppPreview() {
    _30DaysTheme {
        val windowSize = calculateWindowSizeClass(LocalActivity.current as Activity)
        A30DaysApp(
            windowSize = windowSize.widthSizeClass
        )
    }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Preview(showBackground = true, widthDp = 600)
@Composable
fun PhoneScreenAppPreview() {
    _30DaysTheme {
        val windowSize = calculateWindowSizeClass(LocalActivity.current as Activity)
        A30DaysApp(
            windowSize = windowSize.widthSizeClass
        )
    }
}