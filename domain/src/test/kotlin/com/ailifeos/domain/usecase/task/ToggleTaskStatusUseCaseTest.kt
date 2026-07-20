package com.ailifeos.domain.usecase.task

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.model.TaskPriority
import com.ailifeos.domain.model.TaskStatus
import com.ailifeos.domain.repository.TaskRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ToggleTaskStatusUseCaseTest {

    private val repository = mockk<TaskRepository>(relaxed = true)
    private val time = object : TimeProvider { override fun now(): Long = 999L }
    private val useCase = ToggleTaskStatusUseCase(repository, time)

    private fun task(status: TaskStatus) = Task(
        id = "t1", userId = "u1", title = "T", description = "",
        priority = TaskPriority.MEDIUM, status = status, deadline = null,
        createdAt = 1L, updatedAt = 1L,
    )

    @Test
    fun `pending becomes completed`() = runTest {
        coEvery { repository.getById("t1") } returns task(TaskStatus.PENDING)
        val captured = slot<Task>()
        coEvery { repository.upsert(capture(captured)) } returns Unit

        useCase("t1")

        assertEquals(TaskStatus.COMPLETED, captured.captured.status)
        assertEquals(999L, captured.captured.updatedAt)
    }

    @Test
    fun `completed becomes pending`() = runTest {
        coEvery { repository.getById("t1") } returns task(TaskStatus.COMPLETED)
        val captured = slot<Task>()
        coEvery { repository.upsert(capture(captured)) } returns Unit

        useCase("t1")

        assertEquals(TaskStatus.PENDING, captured.captured.status)
    }

    @Test
    fun `does nothing when task is missing`() = runTest {
        coEvery { repository.getById("t1") } returns null
        useCase("t1")
        coVerify(exactly = 0) { repository.upsert(any()) }
    }
}
