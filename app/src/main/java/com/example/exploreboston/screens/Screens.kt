package com.example.exploreboston.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.exploreboston.data.DataRepository

@Composable
fun HomeScreen(onStartTourClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome to Boston!",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Explore the best sights the city has to offer.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )
        Button(onClick = onStartTourClick) {
            Text("Start Tour")
        }
    }
}

@Composable
fun CategoriesScreen(onCategoryClick: (String) -> Unit) {
    val categories = DataRepository.getCategories()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(categories) { category ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCategoryClick(category.type) },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(category.icon, contentDescription = category.name)
                    Spacer(Modifier.width(16.dp))
                    Text(category.name, style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@Composable
fun LocationListScreen(
    categoryType: String,
    onLocationClick: (Int) -> Unit
) {
    val locations = DataRepository.getLocationsForCategory(categoryType)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(locations) { location ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLocationClick(location.id) }
            ) {
                Text(
                    text = location.name,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun LocationDetailScreen(locationId: Int) {
    val location = DataRepository.getLocationById(locationId)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (location != null) {
            Text(location.name, style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(24.dp))
            Text(location.description, style = MaterialTheme.typography.bodyLarge)
        } else {
            Text("Location not found.")
        }
    }
}