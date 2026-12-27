package com.example.zentask

import android.app.Application
import androidx.room.Room
import com.example.zentask.data.local.ZentaskDatabase
import com.example.zentask.data.repository.TaskRepository
import com.example.zentask.data.repository.TaskRepositoryImpl

class ZentaskApplication : Application() {
    private val database by lazy {
        Room.databaseBuilder(
            this,
            ZentaskDatabase::class.java,
            ZentaskDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration(false)
        .build()
    }

    val repository: TaskRepository by lazy {
        TaskRepositoryImpl(database.taskDao())
    }
}
