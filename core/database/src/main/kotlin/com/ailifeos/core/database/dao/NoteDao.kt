package com.ailifeos.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ailifeos.core.database.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes WHERE userId = :userId ORDER BY updatedAt DESC")
    fun observeByUser(userId: String): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun observeById(id: String): Flow<NoteEntity?>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getById(id: String): NoteEntity?

    @Query(
        """
        SELECT * FROM notes
        WHERE userId = :userId
          AND (title LIKE '%' || :query || '%'
               OR content LIKE '%' || :query || '%'
               OR category LIKE '%' || :query || '%'
               OR tags LIKE '%' || :query || '%')
        ORDER BY updatedAt DESC
        """,
    )
    fun search(userId: String, query: String): Flow<List<NoteEntity>>

    @Query("SELECT COUNT(*) FROM notes WHERE userId = :userId")
    suspend fun countByUser(userId: String): Int

    @Query("SELECT * FROM notes WHERE userId = :userId AND isSynced = 0")
    suspend fun getUnsynced(userId: String): List<NoteEntity>

    @Query("UPDATE notes SET isSynced = 1 WHERE id IN (:ids)")
    suspend fun markSynced(ids: List<String>)

    @Upsert
    suspend fun upsert(note: NoteEntity)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteById(id: String)
}
