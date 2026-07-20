package com.ailifeos.domain.usecase.note

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SaveNoteUseCaseTest {

    private val repository = mockk<NoteRepository>(relaxed = true)
    private val time = object : TimeProvider {
        override fun now(): Long = FIXED_NOW
    }
    private val useCase = SaveNoteUseCase(repository, time)

    @Test
    fun `fails when title and content are both blank`() = runTest {
        val result = useCase(
            SaveNoteUseCase.Params(
                id = null, userId = "u1", title = "  ", content = "", category = "", tags = emptyList(),
            ),
        )
        assertTrue(result.isFailure)
        coVerify(exactly = 0) { repository.upsert(any()) }
    }

    @Test
    fun `creates a new note with generated id and timestamps`() = runTest {
        coEvery { repository.getById(any()) } returns null
        val captured = slot<Note>()
        coEvery { repository.upsert(capture(captured)) } returns Unit

        val result = useCase(
            SaveNoteUseCase.Params(
                id = null, userId = "u1", title = "Idea", content = "Body",
                category = "Work", tags = listOf("a", "a", "b", ""),
            ),
        )

        assertTrue(result.isSuccess)
        val note = captured.captured
        assertEquals("Idea", note.title)
        assertEquals("Work", note.category)
        assertEquals(listOf("a", "b"), note.tags) // trimmed, de-duplicated, blanks removed
        assertEquals(FIXED_NOW, note.createdAt)
        assertEquals(FIXED_NOW, note.updatedAt)
        assertTrue(note.id.isNotBlank())
    }

    @Test
    fun `preserves original createdAt on update`() = runTest {
        val existing = Note(
            id = "n1", userId = "u1", title = "Old", content = "c", category = "General",
            tags = emptyList(), createdAt = 100L, updatedAt = 100L,
        )
        coEvery { repository.getById("n1") } returns existing
        val captured = slot<Note>()
        coEvery { repository.upsert(capture(captured)) } returns Unit

        useCase(
            SaveNoteUseCase.Params(
                id = "n1", userId = "u1", title = "New", content = "c",
                category = "General", tags = emptyList(),
            ),
        )

        assertEquals(100L, captured.captured.createdAt)
        assertEquals(FIXED_NOW, captured.captured.updatedAt)
    }

    private companion object {
        const val FIXED_NOW = 5_000L
    }
}
