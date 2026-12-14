package kotlin.properties;

import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReadWriteProperty<T, V> extends ReadOnlyProperty<T, V> {
    void setValue(T t2, KProperty<?> kProperty, V v2);
}
