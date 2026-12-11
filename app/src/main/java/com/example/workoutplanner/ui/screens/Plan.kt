package com.example.workoutplanner.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp

@Composable
fun Plan(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        FlowColumn {
            WorkoutTemplate("workout-name1")
            WorkoutTemplate("workout-name2")
            WorkoutTemplate("workout-name3")
        }
    }
}

@Composable
fun WorkoutTemplate(name: String = "test", modifier: Modifier = Modifier) {
    Button(
        shape = RectangleShape,
        onClick = {},
        modifier = modifier
            .fillMaxWidth()
            .padding(4.dp)
        ) {
        Text(
            text = name,
            modifier = modifier.padding(24.dp),
            style = MaterialTheme.typography.titleLarge
        )
    }
}