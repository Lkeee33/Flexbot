package kotlin.reflect.jvm.internal;

import kotlin.reflect.KMutableProperty0;

/* JADX INFO: compiled from: LazyKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LazyKMutableProperty0<V, D extends KMutableProperty0<V>> extends LazyKProperty0<V, D> implements KMutableProperty0<V> {
    @Override // kotlin.reflect.KMutableProperty
    public final KMutableProperty0.Setter<V> getSetter() {
        return getDelegate().getSetter();
    }

    @Override // kotlin.reflect.KMutableProperty0
    public final void set(V v2) {
        throw null;
    }
}
