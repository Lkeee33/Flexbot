package aws.smithy.kotlin.runtime.util;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyAsyncValue.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LazyAsyncValueKt {
    public static final <T> LazyAsyncValue<T> asyncLazy(Function1<? super Continuation<? super T>, ? extends Object> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new LazyAsyncValueImpl(initializer);
    }
}
