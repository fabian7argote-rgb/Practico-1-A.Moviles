package com.example.mypractico.i

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mypractico.viewmodel.RecipeViewModel

@Composable
fun RecipeListScreen(viewModel: RecipeViewModel, modifier: Modifier) {

    var search by remember { mutableStateOf("") }

    Column(modifier.padding(16.dp)) {

        TextField(search, { search = it }, label = { Text("Buscar") })

        LazyColumn {
            items(viewModel.recipes.filter {
                it.name.contains(search, true)
            }) { recipe ->

                Card(Modifier.fillMaxWidth().padding(5.dp)) {
                    Column(Modifier.padding(10.dp)) {
                        Text(recipe.name)

                        recipe.ingredients.forEach {
                            Text("- ${it.name}: ${it.quantity}")
                        }
                    }
                }
            }
        }
    }
}