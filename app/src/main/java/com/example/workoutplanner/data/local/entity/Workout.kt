package com.example.workoutplanner.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Workout(
    @PrimaryKey val wid: Int,
    @ColumnInfo(name = "workout_name") val workoutName: String
)