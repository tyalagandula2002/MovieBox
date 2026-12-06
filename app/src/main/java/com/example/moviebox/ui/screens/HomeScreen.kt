
package com.example.moviebox.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviebox.data.MovieInfo
import com.example.moviebox.data.sampleMovies
import com.example.moviebox.ui.theme.MovieBoxTheme

private val HomeGold = Color(0xFFFFD700)
private val HomePurple = Color(0xFF38205E)

@Composable
fun HomeScreen(
    onReviewsClick: () -> Unit,
    onWriteReview: (MovieInfo) -> Unit,
    favoriteTitles: SnapshotStateList<String>
) {

    var selectedTab by rememberSaveable {
        mutableIntStateOf(0)
    }

    var search by rememberSaveable {
        mutableStateOf("")
    }

    var selectedMovie by remember {
        mutableStateOf<MovieInfo?>(null)
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF38205E),
            Color(0xFF8155A5),
            Color(0xFFFFC76D)
        )
    )

    fun toggleFavorite(movie: MovieInfo) {
        if (favoriteTitles.contains(movie.title)) {
            favoriteTitles.remove(movie.title)
        } else {
            favoriteTitles.add(movie.title)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {

        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {

                NavigationBar(
                    containerColor = HomePurple
                ) {

                    val tabs = listOf(
                        "Home",
                        "Movies",
                        "Favourites",
                        "Reviews"
                    )

                    val icons = listOf(
                        "⌂",
                        "🎬",
                        "♥",
                        "★"
                    )

                    tabs.forEachIndexed { index, title ->

                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = {
                                if (index == 3) {
                                    onReviewsClick()
                                } else {
                                    selectedTab = index
                                }
                            },
                            icon = {
                                Text(
                                    text = icons[index],
                                    fontSize = 23.sp
                                )
                            },
                            label = {
                                Text(title)
                            },
                            colors =
                                NavigationBarItemDefaults.colors(
                                    selectedIconColor = HomeGold,
                                    selectedTextColor = HomeGold,
                                    indicatorColor =
                                        Color(0xFF65438B),
                                    unselectedIconColor =
                                        Color.White,
                                    unselectedTextColor =
                                        Color.White
                                )
                        )
                    }
                }
            }
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                when (selectedTab) {

                    // HOME TAB
                    0 -> {

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Text(
                            text = "🎬",
                            fontSize = 65.sp
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Text(
                            text = "Welcome to MovieBox",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "Discover. Watch. Review.",
                            fontSize = 18.sp,
                            color = Color(0xFFFFE4B5),
                            textAlign = TextAlign.Center
                        )

                        Spacer(
                            modifier = Modifier.height(30.dp)
                        )

                        Text(
                            text = "⭐ Featured Movie",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(15.dp)
                        )

                        val featuredMovie = sampleMovies.first()

                        HomeMovieCard(
                            movie = featuredMovie,
                            isFavorite = favoriteTitles.contains(
                                featuredMovie.title
                            ),
                            onToggleFavorite = {
                                toggleFavorite(featuredMovie)
                            },
                            onClick = {
                                selectedMovie = featuredMovie
                            }
                        )

                        Spacer(
                            modifier = Modifier.height(30.dp)
                        )

                        Button(
                            onClick = {
                                selectedTab = 1
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(55.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HomeGold,
                                contentColor = HomePurple
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Text(
                                text = "Explore Movies",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(15.dp)
                        )

                        OutlinedButton(
                            onClick = onReviewsClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(55.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Text(
                                text = "My Reviews",
                                color = Color.White,
                                fontSize = 17.sp
                            )
                        }
                    }

                    // MOVIES TAB
                    1 -> {

                        Text(
                            text = "🎬 Explore Movies",
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        OutlinedTextField(
                            value = search,
                            onValueChange = {
                                search = it
                            },
                            label = {
                                Text("Search Movies")
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors =
                                OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = HomeGold,
                                    unfocusedBorderColor = Color.White,
                                    focusedLabelColor = HomeGold,
                                    unfocusedLabelColor = Color.White
                                )
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        val filteredMovies = sampleMovies.filter {
                            it.title.contains(
                                search,
                                ignoreCase = true
                            ) || it.genre.contains(
                                search,
                                ignoreCase = true
                            )
                        }

                        if (filteredMovies.isEmpty()) {

                            Text(
                                text = "No movies found",
                                color = Color.White
                            )
                        }

                        filteredMovies.forEach { movie ->

                            HomeMovieCard(
                                movie = movie,
                                isFavorite =
                                    favoriteTitles.contains(
                                        movie.title
                                    ),
                                onToggleFavorite = {
                                    toggleFavorite(movie)
                                },
                                onClick = {
                                    selectedMovie = movie
                                }
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )
                        }
                    }

                    // FAVOURITES TAB
                    2 -> {

                        Text(
                            text = "♥ My Favourites",
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "Your favourite movies in one place.",
                            color = Color.White,
                            fontSize = 15.sp
                        )

                        Spacer(
                            modifier = Modifier.height(25.dp)
                        )

                        val favouriteMovies =
                            sampleMovies.filter { movie ->
                                favoriteTitles.contains(movie.title)
                            }

                        if (favouriteMovies.isEmpty()) {

                            Spacer(
                                modifier = Modifier.height(50.dp)
                            )

                            Text(
                                text = "♡",
                                fontSize = 65.sp,
                                color = HomeGold
                            )

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            Text(
                                text = "No favourites yet!",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text(
                                text = "Tap the heart on a movie to add it here.",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )

                            Spacer(
                                modifier = Modifier.height(25.dp)
                            )

                            Button(
                                onClick = {
                                    selectedTab = 1
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = HomeGold,
                                    contentColor = HomePurple
                                )
                            ) {
                                Text("Explore Movies")
                            }

                        } else {

                            favouriteMovies.forEach { movie ->

                                HomeMovieCard(
                                    movie = movie,
                                    isFavorite = true,
                                    onToggleFavorite = {
                                        toggleFavorite(movie)
                                    },
                                    onClick = {
                                        selectedMovie = movie
                                    }
                                )

                                Spacer(
                                    modifier = Modifier.height(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // MOVIE DETAILS POPUP
        selectedMovie?.let { movie ->

            AlertDialog(
                onDismissRequest = {
                    selectedMovie = null
                },
                title = {
                    Text(movie.title)
                },
                text = {

                    Column {

                        Text("Year: ${movie.year}")

                        Text("Genre: ${movie.genre}")

                        Text("Rating: ⭐ ${movie.rating}")

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(movie.description)

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = if (
                                favoriteTitles.contains(movie.title)
                            ) {
                                "♥ Added to Favourites"
                            } else {
                                "♡ Not in Favourites"
                            },
                            color = HomePurple
                        )
                    }
                },
                confirmButton = {

                    TextButton(
                        onClick = {
                            selectedMovie = null
                            onWriteReview(movie)
                        }
                    ) {
                        Text("Write Review")
                    }
                },
                dismissButton = {

                    TextButton(
                        onClick = {
                            selectedMovie = null
                        }
                    ) {
                        Text("Close")
                    }
                }
            )
        }
    }
}

@Composable
private fun HomeMovieCard(
    movie: MovieInfo,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                HomePurple,
                RoundedCornerShape(18.dp)
            )
            .clickable {
                onClick()
            }
            .padding(18.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "🎥 ${movie.title}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = HomeGold,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = onToggleFavorite,
                modifier = Modifier.semantics {
                    contentDescription =
                        if (isFavorite)
                            "Remove ${movie.title} from favourites"
                        else
                            "Add ${movie.title} to favourites"
                }
            ) {

                Text(
                    text = if (isFavorite) "♥" else "♡",
                    fontSize = 30.sp,
                    color = if (isFavorite)
                        HomeGold else Color.White
                )
            }
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "${movie.year} • ${movie.genre}",
            color = Color.White
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "⭐ ${movie.rating} / 10",
            color = Color.White
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Tap to view details",
            color = HomeGold,
            fontSize = 12.sp
        )
    }
}

// JETPACK COMPOSE PREVIEW

@Preview(
    name = "MovieBox Home Screen",
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun HomeScreenPreview() {

    val previewFavourites = remember {
        mutableStateListOf("Interstellar")
    }

    MovieBoxTheme {

        HomeScreen(
            onReviewsClick = {},
            onWriteReview = {},
            favoriteTitles = previewFavourites
        )
    }
}
