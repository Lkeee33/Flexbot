package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class UiStepSavedStateHelper_Factory implements Factory<UiStepSavedStateHelper> {
    private final Provider<Context> applicationContextProvider;
    private final Provider<CoroutineScope> coroutineScopeProvider;

    private UiStepSavedStateHelper_Factory(Provider<Context> provider, Provider<CoroutineScope> provider2) {
        this.applicationContextProvider = provider;
        this.coroutineScopeProvider = provider2;
    }

    public static UiStepSavedStateHelper_Factory create(Provider<Context> provider, Provider<CoroutineScope> provider2) {
        return new UiStepSavedStateHelper_Factory(provider, provider2);
    }

    public static UiStepSavedStateHelper newInstance(Context context, CoroutineScope coroutineScope) {
        return new UiStepSavedStateHelper(context, coroutineScope);
    }

    @Override // javax.inject.Provider
    public UiStepSavedStateHelper get() {
        return newInstance(this.applicationContextProvider.get(), this.coroutineScopeProvider.get());
    }
}
