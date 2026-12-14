package com.withpersona.sdk2.inquiry.device;

import android.content.Context;
import android.os.Build;
import android.os.Debug;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInfoProvider.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/RealDeviceInfoProvider;", "Lcom/withpersona/sdk2/inquiry/device/DeviceInfoProvider;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealDeviceInfoProvider implements DeviceInfoProvider {
    @Inject
    public RealDeviceInfoProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceInfoProvider
    public final void getManufacturer() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceInfoProvider
    public final void getModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceInfoProvider
    public final void getVersionRelease() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceInfoProvider
    public final boolean isDebuggerAttached() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }
}
