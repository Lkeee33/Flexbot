package com.withpersona.sdk2.inquiry.ui;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UiModule_ProvideMoshiJsonAdapterFactory implements Factory<Set<Object>> {

    public static final class InstanceHolder {
        static final UiModule_ProvideMoshiJsonAdapterFactory INSTANCE = new UiModule_ProvideMoshiJsonAdapterFactory();

        private InstanceHolder() {
        }
    }

    public static UiModule_ProvideMoshiJsonAdapterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Object> provideMoshiJsonAdapter() {
        return (Set) Preconditions.checkNotNullFromProvides(UiModule.provideMoshiJsonAdapter());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideMoshiJsonAdapter();
    }
}
