package com.amazon.switchyard.logging.dagger.internal;

import com.amazon.switchyard.logging.javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private Provider<T> delegate;

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public T get() {
        Provider<T> provider = this.delegate;
        if (provider != null) {
            return provider.get();
        }
        throw new IllegalStateException();
    }

    public void setDelegatedProvider(Provider<T> provider) {
        if (provider == null) {
            throw new IllegalArgumentException();
        }
        if (this.delegate != null) {
            throw new IllegalStateException();
        }
        this.delegate = provider;
    }
}
