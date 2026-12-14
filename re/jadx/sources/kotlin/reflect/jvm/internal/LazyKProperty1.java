package kotlin.reflect.jvm.internal;

import kotlin.reflect.KProperty1;

/* JADX INFO: compiled from: LazyKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public class LazyKProperty1<T, V, D extends KProperty1<T, ? extends V>> extends LazyKProperty<V, D> implements KProperty1<T, V> {
    @Override // kotlin.reflect.KProperty1
    public final V get(T t2) {
        return (V) getDelegate().get(t2);
    }

    @Override // kotlin.reflect.KProperty1
    public final Object getDelegate(T t2) {
        return getDelegate().getDelegate(t2);
    }

    @Override // kotlin.reflect.KProperty
    public final KProperty1.Getter<T, V> getGetter() {
        return getDelegate().getGetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public final V invoke(T t2) {
        return (V) getDelegate().invoke(t2);
    }
}
