package com.example.kikifocus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kikifocus.ui.theme.KikiFocusTheme
import com.example.kikifocus.ui.theme.screens.KikiLoadingScreen
import com.example.kikifocus.utils.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KikiFocusTheme {
                val appViewModel: AppViewModel = viewModel()
                KikiFocusTheme(darkTheme = appViewModel.isDarkTheme) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        KikiApp(appViewModel = appViewModel)
                        if (appViewModel.isLoading) {
                            KikiLoadingScreen()
                        }
                    }
                }
            }
        }
    }
}