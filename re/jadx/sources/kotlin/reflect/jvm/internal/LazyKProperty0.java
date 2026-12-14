package kotlin.reflect.jvm.internal;

import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: LazyKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public class LazyKProperty0<V, D extends KProperty0<? extends V>> extends LazyKProperty<V, D> implements KProperty0<V> {
    @Override // kotlin.reflect.KProperty0
    public final Object getDelegate() {
        return getDelegate().getDelegate();
    }

    @Override // kotlin.reflect.KProperty
    public final KProperty0.Getter<V> getGetter() {
        return getDelegate().getGetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public final V invoke() {
        return (V) getDelegate().invoke();
    }
}
