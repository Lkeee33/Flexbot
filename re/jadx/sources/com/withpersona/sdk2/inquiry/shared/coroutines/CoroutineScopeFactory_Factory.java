package com.withpersona.sdk2.inquiry.shared.coroutines;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.shared.coroutines.DefaultDispatcher"})
public final class CoroutineScopeFactory_Factory implements Factory<CoroutineScopeFactory> {
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;

    private CoroutineScopeFactory_Factory(Provider<CoroutineDispatcher> provider) {
        this.defaultDispatcherProvider = provider;
    }

    public static CoroutineScopeFactory_Factory create(Provider<CoroutineDispatcher> provider) {
        return new CoroutineScopeFactory_Factory(provider);
    }

    public static CoroutineScopeFactory newInstance(CoroutineDispatcher coroutineDispatcher) {
        return new CoroutineScopeFactory(coroutineDispatcher);
    }

    @Override // javax.inject.Provider
    public CoroutineScopeFactory get() {
        return newInstance(this.defaultDispatcherProvider.get());
    }
}
