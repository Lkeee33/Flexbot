package com.withpersona.sdk2.inquiry.device;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class DeviceModule_DeviceInfoProviderFactory implements Factory<DeviceInfoProvider> {
    public final Provider<RealDeviceInfoProvider> deviceInfoProvider;
    public final DeviceModule module;

    public DeviceModule_DeviceInfoProviderFactory(DeviceModule deviceModule, Provider<RealDeviceInfoProvider> provider) {
        this.module = deviceModule;
        this.deviceInfoProvider = provider;
    }

    public static DeviceModule_DeviceInfoProviderFactory create(DeviceModule deviceModule, Provider<RealDeviceInfoProvider> provider) {
        return new DeviceModule_DeviceInfoProviderFactory(deviceModule, provider);
    }

    public static DeviceInfoProvider deviceInfoProvider(DeviceModule deviceModule, RealDeviceInfoProvider realDeviceInfoProvider) {
        return (DeviceInfoProvider) Preconditions.checkNotNullFromProvides(deviceModule.deviceInfoProvider(realDeviceInfoProvider));
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return deviceInfoProvider(this.module, this.deviceInfoProvider.get());
    }
}
