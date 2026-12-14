package kotlin.reflect.jvm.internal;

import kotlin.reflect.KMutableProperty1;

/* JADX INFO: compiled from: LazyKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LazyKMutableProperty1<T, V, D extends KMutableProperty1<T, V>> extends LazyKProperty1<T, V, D> implements KMutableProperty1<T, V> {
    @Override // kotlin.reflect.KMutableProperty
    public final KMutableProperty1.Setter<T, V> getSetter() {
        return getDelegate().getSetter();
    }

    @Override // kotlin.reflect.KMutableProperty1
    public final void set(T t2, V v2) {
        getDelegate().set(t2, v2);
    }
}
