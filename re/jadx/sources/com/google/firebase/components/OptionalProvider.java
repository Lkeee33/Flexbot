package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.google.firebase.inject.Deferred$DeferredHandler;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class OptionalProvider<T> implements Provider<T> {
    public volatile Provider<T> delegate;

    @GuardedBy("this")
    public Deferred$DeferredHandler<T> handler;
    private static final Deferred$DeferredHandler<Object> NOOP_HANDLER = new BackStackRecord$$ExternalSyntheticOutline0();
    private static final Provider<Object> EMPTY_PROVIDER = new OptionalProvider$$ExternalSyntheticLambda1();

    public OptionalProvider(Deferred$DeferredHandler<T> deferred$DeferredHandler, Provider<T> provider) {
        this.handler = deferred$DeferredHandler;
        this.delegate = provider;
    }

    public static <T> OptionalProvider<T> empty() {
        return new OptionalProvider<>(NOOP_HANDLER, EMPTY_PROVIDER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Provider provider) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$1() {
        return null;
    }

    private static void lambda$whenAvailable$2(Deferred$DeferredHandler deferred$DeferredHandler, Deferred$DeferredHandler deferred$DeferredHandler2, Provider provider) {
        ((BackStackRecord$$ExternalSyntheticOutline0) deferred$DeferredHandler).getClass();
        lambda$static$0(provider);
        ((BackStackRecord$$ExternalSyntheticOutline0) deferred$DeferredHandler2).getClass();
        lambda$static$0(provider);
    }

    public static <T> OptionalProvider<T> of(Provider<T> provider) {
        return new OptionalProvider<>(null, provider);
    }

    @Override // com.google.firebase.inject.Provider
    public final T get() {
        return this.delegate.get();
    }

    public final void set(Provider<T> provider) {
        Deferred$DeferredHandler<T> deferred$DeferredHandler;
        if (this.delegate != EMPTY_PROVIDER) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            deferred$DeferredHandler = this.handler;
            this.handler = null;
            this.delegate = provider;
        }
        ((BackStackRecord$$ExternalSyntheticOutline0) deferred$DeferredHandler).getClass();
        lambda$static$0(provider);
    }
}
