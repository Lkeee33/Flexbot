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
public final class RealDeviceMetricsCollector_Factory implements Factory<RealDeviceMetricsCollector> {
    private final Provider<Context> contextProvider;
    private final Provider<PhoneCallMonitor> phoneCallMonitorProvider;

    private RealDeviceMetricsCollector_Factory(Provider<Context> provider, Provider<PhoneCallMonitor> provider2) {
        this.contextProvider = provider;
        this.phoneCallMonitorProvider = provider2;
    }

    public static RealDeviceMetricsCollector_Factory create(Provider<Context> provider, Provider<PhoneCallMonitor> provider2) {
        return new RealDeviceMetricsCollector_Factory(provider, provider2);
    }

    public static RealDeviceMetricsCollector newInstance(Context context, PhoneCallMonitor phoneCallMonitor) {
        return new RealDeviceMetricsCollector(context, phoneCallMonitor);
    }

    @Override // javax.inject.Provider
    public RealDeviceMetricsCollector get() {
        return newInstance(this.contextProvider.get(), this.phoneCallMonitorProvider.get());
    }
}
