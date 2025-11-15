package com.example.dogbreedsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.example.dogbreedsapp.ui.screen.DogScreen
import com.example.dogbreedsapp.ui.theme.DogImageAppWeek7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DogImageAppWeek7Theme {
                Surface {
                    DogScreen() // Directly show DogScreen instead of NavGraph
                }
            }
        }
    }
}
