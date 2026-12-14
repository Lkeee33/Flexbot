package kotlin.reflect;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface KProperty2<D, E, V> extends KProperty<V>, Function2<D, E, V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface Getter<D, E, V> extends KProperty.Getter<V>, Function2<D, E, V> {
    }

    V get(D d2, E e2);

    @Override // kotlin.reflect.KProperty
    Getter<D, E, V> getGetter();
}
