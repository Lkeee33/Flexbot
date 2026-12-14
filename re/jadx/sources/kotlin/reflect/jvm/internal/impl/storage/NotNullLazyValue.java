package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: storage.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface NotNullLazyValue<T> extends Function0<T> {
    @Override // kotlin.jvm.functions.Function0
    /* synthetic */ Object invoke();

    boolean isComputed();
}
