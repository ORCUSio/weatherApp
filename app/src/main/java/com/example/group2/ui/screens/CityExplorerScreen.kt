package com.example.group2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.group2.models.WeatherCondition
import com.example.group2.models.cloudy
import com.example.group2.models.rainy
import com.example.group2.models.sunny
import com.example.group2.ui.theme.Group2Theme

data class City(val name: String, val currentTemp: Int, val condition: WeatherCondition)

val recentCities = listOf(
    City("New York", 23, sunny),
    City("London", 18, cloudy),
    City("Tokyo", 26, rainy)
)

val suggestedCities = listOf(
    City("Paris", 20, sunny),
    City("Sydney", 28, sunny),
    City("Cairo", 32, sunny)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityExplorerScreen() {
    var searchQuery by remember { mutableStateOf("") }

    Scaffold { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }
            item {
                SectionTitle("Recent Cities")
            }
            items(recentCities) { city ->
                CityWeatherCard(city)
            }
            item {
                SectionTitle("Suggested Cities")
            }
            items(suggestedCities) { city ->
                CityWeatherCard(city)
            }
        }
    }
}

@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Search for a city") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun CityWeatherCard(city: City) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = city.name, style = MaterialTheme.typography.titleLarge)
                Text(text = city.condition.name, style = MaterialTheme.typography.bodyMedium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "${city.currentTemp}°", style = MaterialTheme.typography.displaySmall)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(city.condition.icon, contentDescription = null, modifier = Modifier.size(40.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CityExplorerScreenPreview() {
    Group2Theme {
        CityExplorerScreen()
    }
}
