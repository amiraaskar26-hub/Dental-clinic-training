package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TopicDao {
    @Query("SELECT * FROM custom_topics ORDER BY id DESC")
    fun getAllCustomTopics(): Flow<List<CustomTopicEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomTopic(topic: CustomTopicEntity)

    @Query("DELETE FROM custom_topics WHERE uuid = :uuid")
    suspend fun deleteCustomTopicByUuid(uuid: String)
}
