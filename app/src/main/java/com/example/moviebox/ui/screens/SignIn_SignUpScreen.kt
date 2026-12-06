
package com.example.moviebox.ui.screens

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviebox.ui.theme.MovieBoxTheme
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SignInSignUpScreen(
    onAuthenticationSuccess: () -> Unit,
    initialIsSignUp: Boolean = false
) {

    // Prevent Firebase initialization during Preview
    val isPreview = LocalInspectionMode.current

    val auth = remember(isPreview) {
        if (isPreview) null
        else FirebaseAuth.getInstance()
    }

    val gold = Color(0xFFFFD700)
    val purple = Color(0xFF38205E)

    var isSignUp by remember(initialIsSignUp) {
        mutableStateOf(initialIsSignUp)
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF38205E),
            Color(0xFF8155A5),
            Color(0xFFFFC76D)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // MovieBox Logo
            Text(
                text = "🎬",
                fontSize = 65.sp
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "MOVIEBOX",
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                color = gold
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Heading
            Text(
                text = if (isSignUp)
                    "Create Your Account"
                else
                    "Welcome Back!",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isSignUp)
                    "Join MovieBox and share your movie reviews."
                else
                    "Sign in to explore and review movies.",
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(35.dp))

            // Email Address
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    errorMessage = ""
                },
                label = {
                    Text("Email Address")
                },
                placeholder = {
                    Text("example@gmail.com")
                },
                singleLine = true,
                enabled = !isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = gold,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = gold,
                    unfocusedLabelColor = Color.White,
                    cursorColor = gold
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Password
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    errorMessage = ""
                },
                label = {
                    Text("Password")
                },
                singleLine = true,
                enabled = !isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                visualTransformation =
                    if (passwordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Text(
                            text = if (passwordVisible)
                                "Hide"
                            else
                                "Show",
                            color = gold
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = gold,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = gold,
                    unfocusedLabelColor = Color.White,
                    cursorColor = gold
                )
            )

            // Confirm Password - Sign Up Only
            if (isSignUp) {

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        errorMessage = ""
                    },
                    label = {
                        Text("Confirm Password")
                    },
                    singleLine = true,
                    enabled = !isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    visualTransformation =
                        if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = gold,
                        unfocusedBorderColor = Color.White,
                        focusedLabelColor = gold,
                        unfocusedLabelColor = Color.White,
                        cursorColor = gold
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Validation or Firebase Error
            if (errorMessage.isNotEmpty()) {

                Text(
                    text = errorMessage,
                    color = Color(0xFFFFE0E0),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(15.dp))

            // Sign In / Sign Up Button
            Button(
                onClick = {

                    val cleanEmail = email.trim()

                    when {

                        cleanEmail.isEmpty() ||
                                password.isEmpty() -> {

                            errorMessage =
                                "Please enter your email and password."
                        }

                        !Patterns.EMAIL_ADDRESS
                            .matcher(cleanEmail)
                            .matches() -> {

                            errorMessage =
                                "Please enter a valid email address."
                        }

                        isSignUp && password.length < 6 -> {

                            errorMessage =
                                "Password must have at least 6 characters."
                        }

                        isSignUp &&
                                password != confirmPassword -> {

                            errorMessage =
                                "Passwords do not match."
                        }

                        auth == null -> {

                            errorMessage =
                                "Firebase authentication is unavailable in Preview."
                        }

                        else -> {

                            isLoading = true
                            errorMessage = ""

                            val task = if (isSignUp) {

                                auth.createUserWithEmailAndPassword(
                                    cleanEmail,
                                    password
                                )

                            } else {

                                auth.signInWithEmailAndPassword(
                                    cleanEmail,
                                    password
                                )
                            }

                            task.addOnCompleteListener { result ->

                                isLoading = false

                                if (result.isSuccessful) {

                                    password = ""
                                    confirmPassword = ""

                                    onAuthenticationSuccess()

                                } else {

                                    errorMessage =
                                        result.exception?.localizedMessage
                                            ?: "Authentication failed. Please try again."
                                }
                            }
                        }
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = gold,
                    contentColor = purple
                )
            ) {

                if (isLoading) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = purple,
                        strokeWidth = 3.dp
                    )

                } else {

                    Text(
                        text = if (isSignUp)
                            "Create Account"
                        else
                            "Sign In",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // Switch Between Sign In and Sign Up
            Text(
                text = if (isSignUp)
                    "Already have an account?"
                else
                    "Don't have an account?",
                color = Color.White,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            TextButton(
                enabled = !isLoading,
                onClick = {

                    isSignUp = !isSignUp
                    errorMessage = ""
                    password = ""
                    confirmPassword = ""
                    passwordVisible = false
                }
            ) {

                Text(
                    text = if (isSignUp)
                        "Sign In"
                    else
                        "Create New Account",
                    color = gold,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ----------------------------------------
// JETPACK COMPOSE - SIGN IN PREVIEW
// ----------------------------------------

@Preview(
    name = "MovieBox Sign In Screen",
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun SignInScreenPreview() {

    MovieBoxTheme {

        SignInSignUpScreen(
            onAuthenticationSuccess = {},
            initialIsSignUp = false
        )
    }
}

// ----------------------------------------
// JETPACK COMPOSE - SIGN UP PREVIEW
// ----------------------------------------

@Preview(
    name = "MovieBox Sign Up Screen",
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun SignUpScreenPreview() {

    MovieBoxTheme {

        SignInSignUpScreen(
            onAuthenticationSuccess = {},
            initialIsSignUp = true
        )
    }
}
