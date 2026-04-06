package com.example.mypractico.i

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mypractico.viewmodel.RecipeViewModel

@Composable
fun WeeklyPlanScreen(viewModel: RecipeViewModel, modifier: Modifier) {

    Column(modifier.padding(16.dp)) {

        viewModel.days.forEach { day ->

            var expanded by remember { mutableStateOf(false) }

            Text(day)

            Box {
                Button(onClick = { expanded = true }) {
                    Text(viewModel.weeklyPlan[day]?.name ?: "Seleccionar receta")
                }

                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {

                    DropdownMenuItem(
                        text = { Text("Quitar receta") },
                        onClick = {
                            viewModel.removeRecipeFromDay(day)
                            expanded = false
                        }
                    )
                    viewModel.recipes.forEach { recipe ->
                        DropdownMenuItem(
                            text = { Text(recipe.name) },
                            onClick = {
                                viewModel.assignRecipe(day, recipe)
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
        }
    }
}