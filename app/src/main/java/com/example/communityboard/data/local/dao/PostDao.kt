package com.example.communityboard.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.communityboard.data.local.model.PostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(postEntity: PostEntity)

    @Query("SELECT * FROM posts")
    fun getAllPosts() : Flow<List<PostEntity>>

    @Query("DELETE FROM posts WHERE id = :id" )
    suspend fun deletePost(id: Int)
    @Query("SELECT * FROM posts WHERE id = :id")
    suspend fun getPostById(id: Int) : PostEntity

    @Query("SELECT COUNT(*) FROM posts WHERE id = :id")
    suspend fun isPostSaved(id: Int): Int
}