package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class Lazy<T> implements Provider<T> {
    private static final Object UNINITIALIZED = new Object();
    public volatile Object instance = UNINITIALIZED;
    public volatile Provider<T> provider;

    public Lazy(Provider<T> provider) {
        this.provider = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public final T get() {
        T t2;
        T t3 = (T) this.instance;
        Object obj = UNINITIALIZED;
        if (t3 != obj) {
            return t3;
        }
        synchronized (this) {
            try {
                t2 = (T) this.instance;
                if (t2 == obj) {
                    t2 = this.provider.get();
                    this.instance = t2;
                    this.provider = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t2;
    }
}
