package com.citibox.ble.data.datasources.device;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: CancellableContinuationExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0000\u001a%\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u0002H\u0000¢\u0006\u0002\u0010\u0006\u001a \u0010\u0007\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0000¨\u0006\n"}, d2 = {"safeCancel", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CancellableContinuation;", "safeResume", "value", "(Lkotlinx/coroutines/CancellableContinuation;Ljava/lang/Object;)V", "safeResumeWithException", "exception", "", "android-ble_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CancellableContinuationExtensionsKt {
    public static final <T> void safeCancel(CancellableContinuation<? super T> cancellableContinuation) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuation, null, 1, null);
        }
    }

    public static final <T> void safeResume(CancellableContinuation<? super T> cancellableContinuation, T t2) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m21538constructorimpl(t2));
        }
    }

    public static final <T> void safeResumeWithException(CancellableContinuation<? super T> cancellableContinuation, Throwable exception) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.Companion;
            Util$$ExternalSyntheticOutline0.m(cancellableContinuation, exception);
        }
    }
}
