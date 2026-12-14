package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: storage.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface MemoizedFunctionToNullable<P, R> extends Function1<P, R> {
    @Override // kotlin.jvm.functions.Function1
    /* synthetic */ Object invoke(Object obj);

    boolean isComputed(P p2);
}
