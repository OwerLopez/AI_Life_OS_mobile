package com.ailifeos.core.common.time

import javax.inject.Inject
import javax.inject.Singleton

/** Abstraction over the system clock so time-dependent logic stays unit-testable. */
interface TimeProvider {
    fun now(): Long
}

@Singleton
class SystemTimeProvider @Inject constructor() : TimeProvider {
    override fun now(): Long = System.currentTimeMillis()
}
