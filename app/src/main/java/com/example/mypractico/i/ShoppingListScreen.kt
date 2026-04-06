package com.example.mypractico.i

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mypractico.viewmodel.RecipeViewModel

@Composable
fun ShoppingListScreen(viewModel: RecipeViewModel, modifier: Modifier) {

    val list = viewModel.getShoppingList()

    Column(modifier.padding(16.dp)) {

        Text("Lista de compras")

        list.forEach { (name, count) ->
            Text("- $name x$count")
        }
    }
}