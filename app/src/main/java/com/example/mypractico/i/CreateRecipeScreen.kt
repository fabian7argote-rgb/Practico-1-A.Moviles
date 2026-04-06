package com.example.mypractico.i

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mypractico.model.Ingredient
import com.example.mypractico.viewmodel.RecipeViewModel

@Composable
fun CreateRecipeScreen(viewModel: RecipeViewModel, onSave: () -> Unit) {

    var name by remember { mutableStateOf("") }
    var ingredients = remember { mutableStateListOf<Ingredient>() }

    var ing by remember { mutableStateOf("") }
    var qty by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {

        TextField(name, { name = it }, label = { Text("Nombre") })
        TextField(ing, { ing = it }, label = { Text("Ingrediente") })
        TextField(qty, { qty = it }, label = { Text("Cantidad") })

        Button(onClick = {
            ingredients.add(Ingredient(ing, qty))
            ing = ""; qty = ""
        }) {
            Text("Agregar ingrediente")
        }

        ingredients.forEach {
            Text("- ${it.name}: ${it.quantity}")
        }

        Button(onClick = {
            viewModel.addRecipe(name, ingredients.toList())
            onSave()
        }) {
            Text("Guardar")
        }
    }
}