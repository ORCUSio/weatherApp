package com.example.group2.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.group2.models.WeatherCondition
import com.example.group2.models.cloudy
import com.example.group2.models.rainy
import com.example.group2.models.sunny
import com.example.group2.ui.components.WeatherDetailItem
import com.example.group2.ui.theme.Group2Theme

data class DailyForecast(
    val day: String,
    val highTemp: Int,
    val lowTemp: Int,
    val humidity: Int,
    val windSpeed: Int,
    val precipitationChance: Int,
    val condition: WeatherCondition
)

val dummyDailyForecast = listOf(
    DailyForecast("Monday", 25, 15, 60, 10, 20, sunny),
    DailyForecast("Tuesday", 26, 16, 55, 12, 10, sunny),
    DailyForecast("Wednesday", 24, 14, 65, 8, 30, cloudy),
    DailyForecast("Thursday", 27, 17, 50, 15, 5, sunny),
    DailyForecast("Friday", 28, 18, 45, 18, 0, sunny),
    DailyForecast("Saturday", 26, 16, 60, 11, 15, rainy),
    DailyForecast("Sunday", 25, 15, 62, 9, 25, cloudy)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SevenDayForecastScreen() {
    var expandedCardIndex by remember { mutableStateOf(-1) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("7-Day Forecast") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(dummyDailyForecast) { index, forecast ->
                DailyForecastCard(
                    forecast = forecast,
                    isExpanded = expandedCardIndex == index,
                    onToggle = {
                        expandedCardIndex = if (expandedCardIndex == index) -1 else index
                    }
                )
            }
        }
    }
}

@Composable
fun DailyForecastCard(forecast: DailyForecast, isExpanded: Boolean, onToggle: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = forecast.day, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(forecast.condition.icon, contentDescription = null, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = "${forecast.highTemp}° / ${forecast.lowTemp}°", fontSize = 18.sp)
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Expand",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(animationSpec = tween(300)),
                exit = shrinkVertically(animationSpec = tween(300))
            ) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Divider()
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        WeatherDetailItem("Humidity", "${forecast.humidity}%")
                        WeatherDetailItem("Wind", "${forecast.windSpeed} km/h")
                        WeatherDetailItem("Precip.", "${forecast.precipitationChance}%")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SevenDayForecastScreenPreview() {
    Group2Theme {
        SevenDayForecastScreen()
    }
}
