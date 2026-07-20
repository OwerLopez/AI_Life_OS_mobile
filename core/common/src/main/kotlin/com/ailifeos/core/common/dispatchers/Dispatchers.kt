package com.ailifeos.core.common.dispatchers

import javax.inject.Qualifier

/** Marks the injected [kotlinx.coroutines.CoroutineDispatcher] as the IO dispatcher. */
@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class IoDispatcher

/** Marks the injected dispatcher as the Default (CPU-bound) dispatcher. */
@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class DefaultDispatcher

/** Application-level [kotlinx.coroutines.CoroutineScope] that survives screens. */
@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class ApplicationScope
