package com.ailifeos.core.common.result

import kotlin.coroutines.cancellation.CancellationException

/**
 * A minimal, framework-agnostic result wrapper used to model operations that can
 * fail (network calls, sync, AI requests) without leaking exceptions across
 * architectural boundaries.
 */
sealed interface AppResult<out T> {

    data class Success<out T>(val data: T) : AppResult<T>

    data class Error(val throwable: Throwable, val message: String? = throwable.message) :
        AppResult<Nothing>

    val isSuccess: Boolean get() = this is Success

    fun getOrNull(): T? = (this as? Success)?.data
}

inline fun <T, R> AppResult<T>.map(transform: (T) -> R): AppResult<R> = when (this) {
    is AppResult.Success -> AppResult.Success(transform(data))
    is AppResult.Error -> this
}

inline fun <T> AppResult<T>.onSuccess(action: (T) -> Unit): AppResult<T> {
    if (this is AppResult.Success) action(data)
    return this
}

inline fun <T> AppResult<T>.onError(action: (Throwable) -> Unit): AppResult<T> {
    if (this is AppResult.Error) action(throwable)
    return this
}

/**
 * Runs [block] and captures any thrown exception into an [AppResult.Error],
 * so callers never have to wrap suspend calls in try/catch by hand.
 */
inline fun <T> runCatchingResult(block: () -> T): AppResult<T> = try {
    AppResult.Success(block())
} catch (e: CancellationException) {
    throw e
} catch (e: Throwable) {
    AppResult.Error(e)
}
