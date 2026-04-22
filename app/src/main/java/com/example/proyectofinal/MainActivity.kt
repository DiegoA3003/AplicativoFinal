package com.example.proyectofinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.proyectofinal.ui.CartScreen
import com.example.proyectofinal.ui.ProfileScreen
import com.example.proyectofinal.ui.CategoriesScreen
import com.example.proyectofinal.ui.LoginScreen
import com.example.proyectofinal.ui.Product
import com.example.proyectofinal.ui.ProductDetailScreen
import com.example.proyectofinal.ui.ProductShowcaseScreen
import com.example.proyectofinal.ui.RegisterDetailsScreen
import com.example.proyectofinal.ui.SplashScreen
import com.example.proyectofinal.ui.theme.ProyectoFinalTheme

enum class AppScreen {
    Splash, Showcase, Login, RegisterDetails, ProductDetail, Cart, Profile, Categories
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoFinalTheme {
                var currentScreen by remember { mutableStateOf(AppScreen.Splash) }
                var selectedProduct by remember { mutableStateOf<Product?>(null) }
                var isLoggedIn by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            AppScreen.Splash -> {
                                SplashScreen(onTimeout = {
                                    currentScreen = AppScreen.Showcase
                                })
                            }
                            AppScreen.Showcase -> {
                                ProductShowcaseScreen(
                                    isLoggedIn = isLoggedIn,
                                    onLoginClick = {
                                        currentScreen = AppScreen.Login
                                    },
                                    onProductClick = { product ->
                                        selectedProduct = product
                                        currentScreen = AppScreen.ProductDetail
                                    },
                                    onNavigate = { screen ->
                                        currentScreen = screen
                                    }
                                )
                            }
                            AppScreen.ProductDetail -> {
                                selectedProduct?.let { product ->
                                    ProductDetailScreen(
                                        product = product,
                                        isLoggedIn = isLoggedIn,
                                        onBackClick = {
                                            currentScreen = AppScreen.Showcase
                                        },
                                        onRequireLogin = {
                                            currentScreen = AppScreen.Login
                                        }
                                    )
                                }
                            }
                            AppScreen.Login -> {
                                LoginScreen(
                                    onBackClick = {
                                        currentScreen = AppScreen.Showcase
                                    },
                                    onLoginSuccess = {
                                        isLoggedIn = true
                                        currentScreen = AppScreen.Showcase
                                    },
                                    onRegisterClick = {
                                        currentScreen = AppScreen.RegisterDetails
                                    }
                                )
                            }
                            AppScreen.RegisterDetails -> {
                                RegisterDetailsScreen(
                                    onBackClick = {
                                        currentScreen = AppScreen.Login
                                    },
                                    onFinishRegistration = {
                                        isLoggedIn = true
                                        currentScreen = AppScreen.Showcase
                                    }
                                )
                            }
                            AppScreen.Cart -> {
                                CartScreen(
                                    onBackClick = { currentScreen = AppScreen.Showcase },
                                    onCheckoutClick = { /* Próximamente */ },
                                    onNavigate = { currentScreen = it }
                                )
                            }
                            AppScreen.Profile -> {
                                ProfileScreen(
                                    onBackClick = { currentScreen = AppScreen.Showcase },
                                    onLogout = {
                                        isLoggedIn = false
                                        currentScreen = AppScreen.Showcase
                                    },
                                    onNavigate = { currentScreen = it }
                                )
                            }
                            AppScreen.Categories -> {
                                CategoriesScreen(
                                    onBackClick = { currentScreen = AppScreen.Showcase },
                                    onProductClick = { product ->
                                        selectedProduct = product
                                        currentScreen = AppScreen.ProductDetail
                                    },
                                    onNavigate = { currentScreen = it }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
