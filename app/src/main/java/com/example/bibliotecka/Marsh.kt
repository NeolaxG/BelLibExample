package com.example.bibliotecka

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

sealed class UserRoutes(val route: String){
    object Information : UserRoutes("inf")
    object Home: UserRoutes("home")

}

