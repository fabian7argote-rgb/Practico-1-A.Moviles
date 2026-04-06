package com.example.mypractico


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.mypractico.i.CreateRecipeScreen
import com.example.mypractico.i.RecipeListScreen
import com.example.mypractico.i.ShoppingListScreen
import com.example.mypractico.i.WeeklyPlanScreen
import com.example.mypractico.viewmodel.RecipeViewModel


class MainActivity : ComponentActivity() {

    private val recipeViewModel: RecipeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {

                var currentScreen by remember { mutableStateOf("lista_recetas") }

                Scaffold(
                    bottomBar = {
                        NavigationBar {

                            val screens = listOf(
                                Triple("lista_recetas", "Recetas", Icons.Default.List),
                                Triple("crear_receta", "Crear", Icons.Default.Add),
                                Triple("plan_semanal", "Plan", Icons.Default.DateRange),
                                Triple("lista_compras", "Compras", Icons.Default.ShoppingCart)
                            )

                            screens.forEach { (route, label, icon) ->
                                NavigationBarItem(
                                    selected = currentScreen == route,
                                    onClick = { currentScreen = route },
                                    icon = { Icon(icon, contentDescription = null) },
                                    label = { Text(label) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    val modifier = Modifier.padding(innerPadding)

                    when (currentScreen) {
                        "lista_recetas" -> RecipeListScreen(recipeViewModel, modifier)
                        "crear_receta" -> CreateRecipeScreen(recipeViewModel) {
                            currentScreen = "lista_recetas"
                        }
                        "plan_semanal" -> WeeklyPlanScreen(recipeViewModel, modifier)
                        "lista_compras" -> ShoppingListScreen(recipeViewModel, modifier)
                    }
                }
            }
        }
    }
}
