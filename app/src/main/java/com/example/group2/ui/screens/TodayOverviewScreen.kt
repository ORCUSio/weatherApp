package com.example.group2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.group2.ui.theme.*
import com.example.group2.ui.components.WeatherDetailItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodayOverviewScreen() {
    val sunnyGradient = Brush.verticalGradient(
        colors = listOf(Color.Yellow, Color.White)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(sunnyGradient)
    ) {
        Scaffold(
            topBar = { WeatherAppBar() },
            containerColor = Color.Transparent
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TopSection()
                Spacer(modifier = Modifier.height(32.dp))
                HourlyForecastCarousel()
                Spacer(modifier = Modifier.height(32.dp))
                WeatherDetailsCard()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherAppBar() {
    TopAppBar(
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("New York", fontSize = 20.sp)
                Text("Nov 05, 2025", fontSize = 14.sp, color = Color.Gray)
            }
        },
        navigationIcon = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.LocationOn, contentDescription = "Location")
            }
        },
        actions = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent
        )
    )
}

@Composable
fun TopSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "23°",
            fontSize = 80.sp,
            fontWeight = FontWeight.Bold
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.WbSunny, contentDescription = "Sunny", modifier = Modifier.size(40.dp))
            Text(
                text = "Mostly Sunny",
                fontSize = 24.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Text(
            text = "New York | Last updated: 10:00 AM",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

data class HourlyForecast(val time: String, val temp: Int)
val dummyHourlyForecast = listOf(
    HourlyForecast("11:00", 24),
    HourlyForecast("12:00", 25),
    HourlyForecast("13:00", 26),
    HourlyForecast("14:00", 26),
    HourlyForecast("15:00", 25),
    HourlyForecast("16:00", 24),
)

@Composable
fun HourlyForecastCarousel() {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(dummyHourlyForecast) { forecast ->
            HourlyForecastCard(forecast)
        }
    }
}

@Composable
fun HourlyForecastCard(forecast: HourlyForecast) {
    Card(
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = forecast.time, fontWeight = FontWeight.Medium)
            Icon(Icons.Default.WbSunny, contentDescription = null, modifier = Modifier.size(32.dp).padding(vertical = 8.dp))
            Text(text = "${forecast.temp}°", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun WeatherDetailsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                WeatherDetailItem("Feels like", "25°")
                WeatherDetailItem("Humidity", "60%")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                WeatherDetailItem("Wind speed", "10 km/h")
                WeatherDetailItem("UV index", "5")
            }
             Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                WeatherDetailItem("Sunrise", "6:30 AM")
                WeatherDetailItem("Sunset", "5:45 PM")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TodayOverviewScreenPreview() {
    Group2Theme {
        TodayOverviewScreen()
    }
}
