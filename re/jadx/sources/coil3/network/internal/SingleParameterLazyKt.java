package coil3.network.internal;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SingleParameterLazy.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SingleParameterLazyKt {
    public static final <P, T> SingleParameterLazy<P, T> singleParameterLazy(Function1<? super P, ? extends T> function1) {
        SingleParameterLazy<P, T> singleParameterLazy = new SingleParameterLazy<>();
        singleParameterLazy.initializer = function1;
        singleParameterLazy._value = UNINITIALIZED.INSTANCE;
        return singleParameterLazy;
    }
}
