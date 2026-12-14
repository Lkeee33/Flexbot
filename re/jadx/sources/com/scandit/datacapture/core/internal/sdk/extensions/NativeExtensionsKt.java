package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.common.async.Callback;
import com.scandit.datacapture.core.internal.sdk.common.async.NativeBoolCallable;
import com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedFuture;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class NativeExtensionsKt {
    public static final Unit andThen(NativeWrappedFuture nativeWrappedFuture, final Callback<? super Boolean> callback) {
        Intrinsics.checkNotNullParameter(nativeWrappedFuture, "<this>");
        if (callback == null) {
            return null;
        }
        nativeWrappedFuture.then(new NativeBoolCallable() { // from class: com.scandit.datacapture.core.internal.sdk.extensions.NativeExtensionsKt$asNative$1
            @Override // com.scandit.datacapture.core.internal.sdk.common.async.NativeBoolCallable
            public final void run(boolean z2) {
                callback.run(Boolean.valueOf(z2));
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit andThen(NativeWrappedFuture nativeWrappedFuture, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(nativeWrappedFuture, "<this>");
        if (runnable == null) {
            return null;
        }
        nativeWrappedFuture.then(new NativeBoolCallable() { // from class: com.scandit.datacapture.core.internal.sdk.extensions.NativeExtensionsKt$asNative$2
            @Override // com.scandit.datacapture.core.internal.sdk.common.async.NativeBoolCallable
            public final void run(boolean z2) {
                runnable.run();
            }
        });
        return Unit.INSTANCE;
    }
}
