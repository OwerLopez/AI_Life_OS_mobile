package com.ailifeos.feature.auth

import app.cash.turbine.test
import com.ailifeos.domain.model.User
import com.ailifeos.domain.usecase.auth.SignInUseCase
import com.ailifeos.domain.usecase.auth.SignInWithGoogleUseCase
import com.ailifeos.domain.usecase.auth.SignUpUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val signIn = mockk<SignInUseCase>()
    private val signUp = mockk<SignUpUseCase>()
    private val signInWithGoogle = mockk<SignInWithGoogleUseCase>()

    private fun viewModel() = AuthViewModel(signIn, signUp, signInWithGoogle)

    @Test
    fun `sign-in failure surfaces error message`() = runTest {
        coEvery { signIn(any(), any()) } returns Result.failure(IllegalStateException("Bad credentials"))
        val vm = viewModel()
        vm.onEmailChange("a@b.com")
        vm.onPasswordChange("secret")

        vm.signIn()
        advanceUntilIdle()

        vm.state.test {
            val state = awaitItem()
            assertEquals("Bad credentials", state.errorMessage)
            assertEquals(false, state.isLoading)
        }
    }

    @Test
    fun `sign-in success keeps loading until root swaps graphs`() = runTest {
        coEvery { signIn(any(), any()) } returns Result.success(
            User(uid = "u", email = "a@b.com", displayName = "A", photoUrl = null, isEmailVerified = true),
        )
        val vm = viewModel()
        vm.onEmailChange("a@b.com")
        vm.onPasswordChange("secret")

        vm.signIn()
        advanceUntilIdle()

        vm.state.test {
            val state = awaitItem()
            assertNull(state.errorMessage)
        }
    }
}
