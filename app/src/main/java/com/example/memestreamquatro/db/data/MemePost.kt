package com.example.memestreamquatro.db.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "memePosts")
data class MemePost(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val imageUrl: String,
    val caption: String,
    val lat: Double?,
    val lng: Double?,
    val timestamp: String,
    val synced: Boolean = false
)
