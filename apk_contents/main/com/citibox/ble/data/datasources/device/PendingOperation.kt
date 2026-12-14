package com.citibox.ble.data.datasources.device

import java.util.concurrent.atomic.AtomicReference
import kotlinx.coroutines.CancellableContinuation

internal class PendingOperation<T> {

    private val ref = AtomicReference<CancellableContinuation<T>?>(null)

    fun set(continuation: CancellableContinuation<T>) {
        ref.set(continuation)
    }

    fun get(): CancellableContinuation<T>? = ref.get()

    fun consume(): CancellableContinuation<T>? = ref.getAndSet(null)

    fun clearIfMatch(continuation: CancellableContinuation<T>) {
        ref.compareAndSet(continuation, null)
    }

    fun cancelAndClear() {
        ref.getAndSet(null)?.safeCancel()
    }
}
