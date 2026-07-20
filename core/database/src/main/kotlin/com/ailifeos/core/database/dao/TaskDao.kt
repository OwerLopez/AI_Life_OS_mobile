package com.ailifeos.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ailifeos.core.database.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks WHERE userId = :userId ORDER BY createdAt DESC")
    fun observeByUser(userId: String): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    fun observeById(id: String): Flow<TaskEntity?>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getById(id: String): TaskEntity?

    @Query(
        """
        SELECT * FROM tasks
        WHERE userId = :userId
          AND status = 'PENDING'
          AND deadline IS NOT NULL
          AND deadline BETWEEN :fromMillis AND :toMillis
        ORDER BY deadline ASC
        """,
    )
    suspend fun getUpcomingPending(userId: String, fromMillis: Long, toMillis: Long): List<TaskEntity>

    @Query("SELECT * FROM tasks WHERE userId = :userId AND isSynced = 0")
    suspend fun getUnsynced(userId: String): List<TaskEntity>

    @Query("UPDATE tasks SET isSynced = 1 WHERE id IN (:ids)")
    suspend fun markSynced(ids: List<String>)

    @Upsert
    suspend fun upsert(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteById(id: String)
}
