
package com.example.moviebox.navigation

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.moviebox.data.UserReview
import com.example.moviebox.ui.screens.HomeScreen
import com.example.moviebox.ui.screens.ReviewScreen
import com.example.moviebox.ui.screens.SignInSignUpScreen
import com.example.moviebox.ui.screens.SplashScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MovieBoxNavigation() {

    val auth = remember {
        FirebaseAuth.getInstance()
    }

    var currentScreen by rememberSaveable {
        mutableStateOf("splash")
    }

    var requestedMovie by remember {
        mutableStateOf<String?>(null)
    }

    // Reviews stored temporarily
    val reviews = remember {
        mutableStateListOf<UserReview>()
    }

    // NEW: Favourites stored temporarily
    val favoriteTitles = remember {
        mutableStateListOf<String>()
    }

    when (currentScreen) {

        "splash" -> {

            SplashScreen(
                onSplashFinished = {
                    currentScreen =
                        if (auth.currentUser != null)
                            "home"
                        else
                            "auth"
                }
            )
        }

        "auth" -> {

            SignInSignUpScreen(
                onAuthenticationSuccess = {
                    currentScreen = "home"
                }
            )
        }

        "home" -> {

            HomeScreen(
                onReviewsClick = {
                    requestedMovie = null
                    currentScreen = "reviews"
                },
                onWriteReview = { movie ->
                    requestedMovie = movie.title
                    currentScreen = "reviews"
                },
                favoriteTitles = favoriteTitles
            )
        }

        "reviews" -> {

            ReviewScreen(
                reviews = reviews,
                initialMovieTitle = requestedMovie,
                onBack = {
                    currentScreen = "home"
                }
            )
        }
    }
}
