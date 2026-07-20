package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SignUpUseCaseTest {

    private val repository = mockk<AuthRepository>(relaxed = true)
    private val useCase = SignUpUseCase(repository)

    @Test
    fun `rejects blank name`() = runTest {
        val result = useCase(email = "a@b.com", password = "secret", displayName = "  ")
        assertTrue(result.isFailure)
        coVerify(exactly = 0) { repository.signUp(any(), any(), any()) }
    }

    @Test
    fun `rejects invalid email`() = runTest {
        val result = useCase(email = "not-an-email", password = "secret", displayName = "Ann")
        assertTrue(result.isFailure)
    }

    @Test
    fun `rejects short password`() = runTest {
        val result = useCase(email = "a@b.com", password = "123", displayName = "Ann")
        assertTrue(result.isFailure)
    }

    @Test
    fun `delegates to repository for valid input`() = runTest {
        val user = User(uid = "uid", email = "a@b.com", displayName = "Ann", photoUrl = null, isEmailVerified = false)
        coEvery { repository.signUp("a@b.com", "secret", "Ann") } returns Result.success(user)

        val result = useCase(email = "a@b.com", password = "secret", displayName = "Ann")

        assertTrue(result.isSuccess)
        coVerify { repository.signUp("a@b.com", "secret", "Ann") }
    }
}
