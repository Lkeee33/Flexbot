package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class InitializedLazyImpl<T> implements Lazy<T>, Serializable {
    public final T value;

    public InitializedLazyImpl(T t2) {
        this.value = t2;
    }

    @Override // kotlin.Lazy
    public final T getValue() {
        return this.value;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
