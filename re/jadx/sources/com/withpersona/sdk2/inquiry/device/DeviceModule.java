package com.withpersona.sdk2.inquiry.device;

import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¨\u0006\u0016"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/DeviceModule;", "", "<init>", "()V", "appSetIdHelper", "Lcom/withpersona/sdk2/inquiry/device/DeviceVendorIDProvider;", "appSetIDHelper", "Lcom/withpersona/sdk2/inquiry/device/RealDeviceVendorIDProvider;", "deviceInfoProvider", "Lcom/withpersona/sdk2/inquiry/device/DeviceInfoProvider;", "Lcom/withpersona/sdk2/inquiry/device/RealDeviceInfoProvider;", "deviceIdProvider", "Lcom/withpersona/sdk2/inquiry/device/DeviceIdProvider;", "Lcom/withpersona/sdk2/inquiry/device/RealDeviceIdProvider;", "deviceMetricsCollector", "Lcom/withpersona/sdk2/inquiry/device/DeviceMetricsCollector;", "collector", "Lcom/withpersona/sdk2/inquiry/device/RealDeviceMetricsCollector;", "phoneCallMonitor", "Lcom/withpersona/sdk2/inquiry/device/PhoneCallMonitor;", "monitor", "Lcom/withpersona/sdk2/inquiry/device/RealPhoneCallMonitor;", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class DeviceModule {
    @Provides
    @Singleton
    public final DeviceVendorIDProvider appSetIdHelper(RealDeviceVendorIDProvider appSetIDHelper) {
        Intrinsics.checkNotNullParameter(appSetIDHelper, "appSetIDHelper");
        return appSetIDHelper;
    }

    @Provides
    @Singleton
    public final DeviceIdProvider deviceIdProvider(RealDeviceIdProvider deviceIdProvider) {
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        return deviceIdProvider;
    }

    @Provides
    @Singleton
    public final DeviceInfoProvider deviceInfoProvider(RealDeviceInfoProvider deviceInfoProvider) {
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        return deviceInfoProvider;
    }

    @Provides
    @Singleton
    public final DeviceMetricsCollector deviceMetricsCollector(RealDeviceMetricsCollector collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        return collector;
    }

    @Provides
    @Singleton
    public final PhoneCallMonitor phoneCallMonitor(RealPhoneCallMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        return monitor;
    }
}
