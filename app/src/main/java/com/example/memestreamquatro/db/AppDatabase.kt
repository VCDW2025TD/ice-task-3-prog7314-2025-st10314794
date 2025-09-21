package com.example.memestreamquatro.db

import android.content.Context
import androidx.annotation.Nullable
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.memestreamquatro.db.daos.MemeDao
import com.example.memestreamquatro.db.data.MemePost

@Database(entities = [MemePost::class], version = 1, exportSchema = false)

abstract class AppDatabase : RoomDatabase() {

    abstract fun memeDao(): MemeDao

    companion object{
        @Volatile

        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context : Context): AppDatabase{

            return INSTANCE?: synchronized(
                this)
                {
                    val instance = Room
                        .databaseBuilder(
                            context.applicationContext,
                            AppDatabase::class.java,
                            "meme_db"
                        ).fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                    instance
                }
        }
    }
}