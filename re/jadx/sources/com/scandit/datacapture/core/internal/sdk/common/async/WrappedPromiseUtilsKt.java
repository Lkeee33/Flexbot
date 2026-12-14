package com.scandit.datacapture.core.internal.sdk.common.async;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class WrappedPromiseUtilsKt {
    public static final void synchronizedHasNoValue(NativeWrappedPromise nativeWrappedPromise, Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(nativeWrappedPromise, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        synchronized (nativeWrappedPromise) {
            try {
                if (!nativeWrappedPromise.hasValue()) {
                    completion.invoke();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void synchronizedSetValueIfNoValue(NativeWrappedPromise nativeWrappedPromise, boolean z2) {
        Intrinsics.checkNotNullParameter(nativeWrappedPromise, "<this>");
        synchronizedHasNoValue(nativeWrappedPromise, new a(nativeWrappedPromise, z2));
    }
}
