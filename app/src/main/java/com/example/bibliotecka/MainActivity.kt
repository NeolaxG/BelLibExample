package com.example.bibliotecka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bibliotecka.file.Gides
import com.example.bibliotecka.file.gidesList
import com.example.bibliotecka.ui.theme.BiblioteckaTheme
import java.util.jar.Attributes
import kotlin.collections.emptyList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiblioteckaTheme {
                val navController = rememberNavController()
                Column {
                    Main(navController)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(items: List<Gides>, navController: NavController) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize()
    ) {
        items(items) { u -> 
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier
                    .fillMaxWidth(0.45f)
                    .padding(8.dp)
                    .height(200.dp)
                    .clickable { navigateToInformation(navController, u) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = u.name,
                        fontSize = 24.sp,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = u.date,
                        fontSize = 20.sp,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}

@Composable
fun Main(navController: NavHostController) {
    NavHost(navController, startDestination = UserRoutes.Home.route) {
            composable(UserRoutes.Home.route) {
                    Greeting(gidesList, navController, Modifier.fillMaxSize())
            }
        composable(
            UserRoutes.Information.route + "/{eventName}",
            arguments = listOf(navArgument("eventName") { type = NavType.StringType })
        ) { stackEntry ->
            val eventName = stackEntry.arguments?.getString("eventName")
            InformationScreen(eventName, gidesList)


        }
    }
}
fun navigateToInformation(navController: NavController, guide: Gides) {
    val route = "${UserRoutes.Information.route}/${guide.name}"
    navController.navigate(route)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Greeting(gdlist: List<Gides>, navController: NavController, modifier: Modifier = Modifier) {
    var active by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }
    val filteredItems by remember(text) {
        derivedStateOf {
            if (text.isBlank()) {
                gdlist
            } else {
                val results = gdlist.filter { guide ->
                    guide.name.lowercase().contains(text.lowercase()) // // Фильтрация по названию события
                }
                results
            }
        }
    }

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text("Библиотека Белинского") },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues) // Отступы под TopAppBar
        ) {
            SearchBar(
                query = text,
                onQueryChange = { text = it },
                onSearch = { active = false }, // // Сворачиваем сразу после поиска
                
                active = false,
                onActiveChange = { },
                modifier = Modifier.padding(horizontal = 16.dp),
                placeholder = { Text("Поиск по названию события") }
            ) {
                // // Пустой content - бар компактный, HomeScreen всегда виден снизу
            }
            
            HomeScreen(items = filteredItems, navController = navController) // // Результаты отображаются в реальном времени без доп. текста
        }
    }
}


/*
@Composable
fun CardMad(navController: NavHostController) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize()
    ) {
        items(gidesList) { guide ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,

                    ),
                modifier = Modifier
                    .fillMaxWidth(0.4f)
                    .padding(10.dp, 20.dp)
                    .height(200.dp)


            ) {
                Column(
                    modifier = Modifier,
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {


                }


            }


        }

    }
}
*/

