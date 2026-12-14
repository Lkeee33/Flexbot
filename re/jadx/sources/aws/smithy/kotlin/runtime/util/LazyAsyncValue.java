package aws.smithy.kotlin.runtime.util;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LazyAsyncValue.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface LazyAsyncValue<T> {
    Object get(Continuation<? super T> continuation);
}
