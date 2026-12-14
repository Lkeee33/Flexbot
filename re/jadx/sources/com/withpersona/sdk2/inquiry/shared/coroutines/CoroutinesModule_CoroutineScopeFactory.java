package com.withpersona.sdk2.inquiry.shared.coroutines;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class CoroutinesModule_CoroutineScopeFactory implements Factory<CoroutineScope> {
    public final Provider<CoroutineScopeFactory> coroutineScopeFactoryProvider;
    public final CoroutinesModule module;

    public CoroutinesModule_CoroutineScopeFactory(CoroutinesModule coroutinesModule, Provider<CoroutineScopeFactory> provider) {
        this.module = coroutinesModule;
        this.coroutineScopeFactoryProvider = provider;
    }

    public static CoroutineScope coroutineScope(CoroutinesModule coroutinesModule, CoroutineScopeFactory coroutineScopeFactory) {
        return (CoroutineScope) Preconditions.checkNotNullFromProvides(coroutinesModule.coroutineScope(coroutineScopeFactory));
    }

    public static CoroutinesModule_CoroutineScopeFactory create(CoroutinesModule coroutinesModule, Provider<CoroutineScopeFactory> provider) {
        return new CoroutinesModule_CoroutineScopeFactory(coroutinesModule, provider);
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return coroutineScope(this.module, this.coroutineScopeFactoryProvider.get());
    }
}
