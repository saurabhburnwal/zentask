package com.example.zentask.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.zentask.data.local.dao.TaskDao
import com.example.zentask.data.local.entity.TaskEntity

@Database(entities = [TaskEntity::class], version = 2, exportSchema = false)
abstract class ZentaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        const val DATABASE_NAME = "zentask_db"
    }
}
