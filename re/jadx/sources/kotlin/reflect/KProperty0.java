package kotlin.reflect;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface KProperty0<V> extends KProperty<V>, Function0<V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface Getter<V> extends KProperty.Getter<V>, Function0<V> {
    }

    V get();

    Object getDelegate();

    @Override // kotlin.reflect.KProperty
    Getter<V> getGetter();
}
