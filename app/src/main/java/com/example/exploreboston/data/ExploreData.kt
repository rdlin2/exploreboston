package com.example.exploreboston.data

import androidx.compose.material.icons.*
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector

data class Location(
    val id: Int,
    val categoryType: String,
    val name: String,
    val description: String
)

data class Category(
    val type: String,
    val name: String,
    val icon: ImageVector
)


object DataRepository {

    private val categories = listOf(
        Category("museums", "Museums", Icons.Filled.Build),
        Category("parks", "Parks", Icons.Filled.Place),
        Category("restaurants", "Restaurants", Icons.Filled.Info)
    )

    private val locations = listOf(
        Location(1, "museums", "MIT Museum", "Explore science, technology, and art."),
        Location(2, "museums", "Isabella Stewart Gardner Museum", "A beautiful museum with a courtyard."),
        Location(3, "museums", "Museum of Fine Arts", "Home to a vast collection of art."),
        Location(4, "parks", "Boston Common", "The oldest city park in the United States."),
        Location(5, "parks", "Public Garden", "Famous for its Swan Boats."),
        Location(6, "restaurants", "Union Oyster House", "A historic restaurant and landmark."),
        Location(7, "restaurants", "Neptune Oyster", "A popular spot for seafood.")
    )

    fun getCategories(): List<Category> = categories

    fun getLocationsForCategory(categoryType: String): List<Location> {
        return locations.filter { it.categoryType == categoryType }
    }

    fun getLocationById(id: Int): Location? {
        return locations.find { it.id == id }
    }

    fun getCategoryName(categoryType: String): String {
        return categories.find { it.type == categoryType }?.name ?: "Locations"
    }
}