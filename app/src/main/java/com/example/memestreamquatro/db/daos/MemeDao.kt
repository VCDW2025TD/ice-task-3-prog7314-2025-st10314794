package com.example.memestreamquatro.db.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.memestreamquatro.db.data.MemePost


@Dao
interface MemeDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeme(meme: MemePost)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(memes: List<MemePost>)


    @Query("SELECT * FROM memePosts ORDER BY timestamp DESC")
    suspend fun getAllMemes(): List<MemePost>


    //TODO : Add update function


    @Update
    suspend fun updateMeme(meme: MemePost)

    @Delete
    suspend fun deleteMeme(meme: MemePost)
}