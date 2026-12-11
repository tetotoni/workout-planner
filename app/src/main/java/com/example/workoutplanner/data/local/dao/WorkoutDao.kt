package com.example.workoutplanner.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import com.example.workoutplanner.util.Test.Workout

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workout")
    suspend fun getAll(): List<Workout>

    @Query("SELECT * FROM workout WHERE workout_name LIKE :name LIMIT 1")
    suspend fun findByName(name: String): Workout

    @Query("SELECT * FROM workout WHERE wid LIKE :id")
    suspend fun findByID(id: Int): Workout

    @Insert
    suspend fun insertAll(vararg workouts: Workout)

    @Delete
    suspend fun delete(workout: Workout)
}