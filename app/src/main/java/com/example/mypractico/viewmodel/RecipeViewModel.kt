package com.example.mypractico.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mypractico.model.Ingredient
import com.example.mypractico.model.Recipe

class RecipeViewModel : ViewModel() {

    var recipes = mutableStateListOf<Recipe>()
        private set

    val days = listOf("Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo")

    var weeklyPlan = mutableMapOf<String, Recipe?>().apply {
        days.forEach { put(it, null) }
    }

    private var nextId = 1

    init {
        //  RECETAS TT
        addRecipe("Spaghetti", listOf(
            Ingredient("Fideos", "200g"),
            Ingredient("Salsa", "1 taza")
        ))

        addRecipe("Ensalada", listOf(
            Ingredient("Lechuga", "1 unidad"),
            Ingredient("Tomate", "2 unidades")
        ))

        addRecipe("Pollo frito", listOf(
            Ingredient("Pollo", "500g"),
            Ingredient("Aceite", "1 taza")
        ))
    }

    fun addRecipe(name: String, ingredients: List<Ingredient>) {
        recipes.add(Recipe(nextId++, name, ingredients))
    }

    fun assignRecipe(day: String, recipe: Recipe) {
        weeklyPlan[day] = recipe
    }
    fun removeRecipeFromDay(day: String) {
        weeklyPlan[day] = null
    }

    fun getShoppingList(): Map<String, Int> {
        val map = mutableMapOf<String, Int>()

        weeklyPlan.values.filterNotNull().forEach { recipe ->
            recipe.ingredients.forEach {
                map[it.name] = map.getOrDefault(it.name, 0) + 1
            }
        }

        return map
    }
}