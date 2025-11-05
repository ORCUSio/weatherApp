package com.example.group2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.group2.ui.navigation.WeatherNavigation
import com.example.group2.ui.theme.Group2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Group2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WeatherNavigation()
                }
            }
        }
    }
}
