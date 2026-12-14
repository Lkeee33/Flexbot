package com.scandit.datacapture.core.extensions;

import com.scandit.datacapture.core.common.async.Callback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class LambdaExtensionsKt {
    public static final <T> Callback<T> Callback(final Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new Callback<T>() { // from class: com.scandit.datacapture.core.extensions.LambdaExtensionsKt.Callback.1
            @Override // com.scandit.datacapture.core.common.async.Callback
            public final void run(T t2) {
                action.invoke(t2);
            }
        };
    }
}
