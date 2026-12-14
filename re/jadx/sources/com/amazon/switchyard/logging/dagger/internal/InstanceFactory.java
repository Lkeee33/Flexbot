package com.amazon.switchyard.logging.dagger.internal;

/* JADX INFO: loaded from: classes18.dex */
public final class InstanceFactory<T> implements Factory<T> {
    private final T instance;

    private InstanceFactory(T t2) {
        this.instance = t2;
    }

    public static <T> Factory<T> create(T t2) {
        t2.getClass();
        return new InstanceFactory(t2);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public T get() {
        return this.instance;
    }
}
