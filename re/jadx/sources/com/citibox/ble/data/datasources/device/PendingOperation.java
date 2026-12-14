package com.citibox.ble.data.datasources.device;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: PendingOperation.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/citibox/ble/data/datasources/device/PendingOperation;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "", "set", "(Lkotlinx/coroutines/CancellableContinuation;)V", "get", "()Lkotlinx/coroutines/CancellableContinuation;", "consume", "clearIfMatch", "cancelAndClear", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PendingOperation<T> {
    public final AtomicReference<CancellableContinuation<T>> ref = new AtomicReference<>(null);

    public final void cancelAndClear() {
        CancellableContinuation<T> andSet = this.ref.getAndSet(null);
        if (andSet != null) {
            CancellableContinuationExtensionsKt.safeCancel(andSet);
        }
    }

    public final void clearIfMatch(CancellableContinuation<? super T> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.ref.compareAndSet(continuation, null);
    }

    public final CancellableContinuation<T> consume() {
        return this.ref.getAndSet(null);
    }

    public final CancellableContinuation<T> get() {
        return this.ref.get();
    }

    public final void set(CancellableContinuation<? super T> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.ref.set(continuation);
    }
}
