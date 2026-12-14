package com.citibox.ble.data.datasources.device

import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellableContinuation

internal fun <T> CancellableContinuation<T>.safeResumeWithException(exception: Throwable) {
    if (isActive) resumeWithException(exception)
}

internal fun <T> CancellableContinuation<T>.safeResume(value: T) {
    if (isActive) resume(value)
}

internal fun <T> CancellableContinuation<T>.safeCancel() {
    if (isActive) cancel()
}

