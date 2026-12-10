package com.example.practice6to9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                PracticeApp()
            }
        }
    }
}

@Composable
private fun PracticeApp() {
    var selectedTask by rememberSaveable { mutableStateOf(6) }
    val screenState = rememberSaveableStateHolder()

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.safeDrawingPadding()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (task in 6..8) {
                    TextButton(onClick = { selectedTask = task }) {
                        Text(
                            text = "Задание $task",
                            fontWeight = if (task == selectedTask) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }

            screenState.SaveableStateProvider(selectedTask) {
                when (selectedTask) {
                    6 -> Task6Screen()
                    7 -> Task7Screen()
                    8 -> WaterTracker()
                }
            }
        }
    }
}
