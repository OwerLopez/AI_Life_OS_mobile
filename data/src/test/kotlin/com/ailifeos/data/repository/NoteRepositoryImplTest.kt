package com.ailifeos.data.repository

import app.cash.turbine.test
import com.ailifeos.core.database.dao.NoteDao
import com.ailifeos.core.database.entity.NoteEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NoteRepositoryImplTest {

    private val dao = mockk<NoteDao>(relaxed = true)
    private val repository = NoteRepositoryImpl(dao, UnconfinedTestDispatcher())

    private fun entity(id: String) = NoteEntity(
        id = id, userId = "u1", title = "T$id", content = "c", category = "General",
        tags = listOf("x"), createdAt = 1L, updatedAt = 2L, isSynced = false,
    )

    @Test
    fun `observeNotes maps entities to domain models`() = runTest {
        every { dao.observeByUser("u1") } returns flowOf(listOf(entity("1"), entity("2")))

        repository.observeNotes("u1").test {
            val notes = awaitItem()
            assertEquals(2, notes.size)
            assertEquals("T1", notes.first().title)
            assertEquals(listOf("x"), notes.first().tags)
            awaitComplete()
        }
    }

    @Test
    fun `markSynced ignores empty id list`() = runTest {
        repository.markSynced(emptyList())
        coVerify(exactly = 0) { dao.markSynced(any()) }
    }

    @Test
    fun `getUnsynced maps results`() = runTest {
        coEvery { dao.getUnsynced("u1") } returns listOf(entity("1"))
        val result = repository.getUnsynced("u1")
        assertEquals(1, result.size)
        assertEquals("1", result.first().id)
    }
}
