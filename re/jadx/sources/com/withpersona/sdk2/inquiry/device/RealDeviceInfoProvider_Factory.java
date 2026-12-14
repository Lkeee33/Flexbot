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
public final class RealDeviceInfoProvider_Factory implements Factory<RealDeviceInfoProvider> {
    private final Provider<Context> contextProvider;

    private RealDeviceInfoProvider_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static RealDeviceInfoProvider_Factory create(Provider<Context> provider) {
        return new RealDeviceInfoProvider_Factory(provider);
    }

    public static RealDeviceInfoProvider newInstance(Context context) {
        return new RealDeviceInfoProvider(context);
    }

    @Override // javax.inject.Provider
    public RealDeviceInfoProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
