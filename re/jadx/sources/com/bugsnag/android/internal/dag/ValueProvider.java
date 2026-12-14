package com.bugsnag.android.internal.dag;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Provider.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ValueProvider<T> implements Provider<T> {
    public final T value;

    public ValueProvider(T t2) {
        this.value = t2;
    }

    public static ValueProvider copy$default(ValueProvider valueProvider, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = valueProvider.value;
        }
        valueProvider.getClass();
        return new ValueProvider(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ValueProvider) && Intrinsics.areEqual(this.value, ((ValueProvider) obj).value);
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public final T get() {
        return this.value;
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public final T getOrNull() {
        return this.value;
    }

    public final int hashCode() {
        T t2 = this.value;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public final boolean isComplete() {
        return true;
    }

    public final String toString() {
        return MinervaWrapper$$ExternalSyntheticLambda4.m(new StringBuilder("ValueProvider(value="), this.value, ')');
    }
}
