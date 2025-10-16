package com.example.booking

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.booking.ui.theme.BookingTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookingTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                val viewModel: AuthViewModel = viewModel(
                    factory = MyViewModelFactory(PrefsHelper(context))
                )
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        AuthScreen(
                            navController = navController,
                            viewModel)
                    }
                    composable("info") {
                        InfoScreen(
                            navController = navController,
                            viewModel)
                    }
                    composable("currentBook") {
                        CurrentBooking(
                            navController = navController,
                            viewModel
                        )
                    }
                    composable("booking") {
                        BookingScreen(
                            navController = navController,
                            viewModel
                        )
                    }
                    composable("plan") {
                        RestaurantPlan(
                            navController = navController,
                            viewModel
                        )
                    }
                }
            }
        }
    }
}

class MyViewModelFactory(private val prefsHelper: PrefsHelper) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(prefsHelper) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}