package com.movieRater.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.movieRater.app.presentation.navigation.MovieRaterNavGraph
import com.movieRater.app.presentation.theme.MovieRaterTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieRaterTheme {
                val navController = rememberNavController()
                MovieRaterNavGraph(navController = navController)
            }
        }
    }
}
