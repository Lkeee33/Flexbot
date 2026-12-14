package kotlin.properties;

import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReadOnlyProperty<T, V> {
    V getValue(T t2, KProperty<?> kProperty);
}
