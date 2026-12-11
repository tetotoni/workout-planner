package com.example.workoutplanner.util

import android.content.Context
import androidx.room3.ColumnInfo
import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Delete
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.PrimaryKey
import androidx.room3.Query
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver

class Test {
    fun test() {

        return Unit
    }

    @Database(entities = [Workout::class], version = 1)
    abstract class AppDatabase : RoomDatabase() {
        abstract fun workoutDao(): WorkoutDao
    }
    @Entity
    data class Workout(
        @PrimaryKey val wid: Int,
        @ColumnInfo(name = "workout_name") val workoutName: String
    )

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
}