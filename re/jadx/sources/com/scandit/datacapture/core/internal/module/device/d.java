package com.scandit.datacapture.core.internal.module.device;

import android.os.BatteryManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends NativeDeviceInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5895a;

    public d(c batteryStatusProvider) {
        Intrinsics.checkNotNullParameter(batteryStatusProvider, "batteryStatusProvider");
        this.f5895a = batteryStatusProvider;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.NativeDeviceInterface
    public final NativeBatteryData getBatteryData() {
        return new NativeBatteryData(((BatteryManager) this.f5895a.f5894b.getValue()).getIntProperty(4));
    }
}
