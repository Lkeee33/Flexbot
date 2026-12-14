package com.withpersona.sdk2.inquiry.device;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RealDeviceIdProvider_Factory implements Factory<RealDeviceIdProvider> {
    private final Provider<Context> contextProvider;

    private RealDeviceIdProvider_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static RealDeviceIdProvider_Factory create(Provider<Context> provider) {
        return new RealDeviceIdProvider_Factory(provider);
    }

    public static RealDeviceIdProvider newInstance(Context context) {
        return new RealDeviceIdProvider(context);
    }

    @Override // javax.inject.Provider
    public RealDeviceIdProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
