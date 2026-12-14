package com.amazon.rabbit.android.data.device.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OMWDevice.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\f\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/device/model/OMWDevice;", "", "deviceTypeId", "", "deviceId", ExecutionEventDaoConstants.COLUMN_DEVICE_SERIAL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceTypeId", "()Ljava/lang/String;", "getDeviceId", "getDeviceSerialNumber", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OMWDevice {
    public static final int $stable = 0;
    private final String deviceId;
    private final String deviceSerialNumber;
    private final String deviceTypeId;

    public OMWDevice(String deviceTypeId, String deviceId, String deviceSerialNumber) {
        Intrinsics.checkNotNullParameter(deviceTypeId, "deviceTypeId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceSerialNumber, "deviceSerialNumber");
        this.deviceTypeId = deviceTypeId;
        this.deviceId = deviceId;
        this.deviceSerialNumber = deviceSerialNumber;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceSerialNumber() {
        return this.deviceSerialNumber;
    }

    public final String getDeviceTypeId() {
        return this.deviceTypeId;
    }

    public String toString() {
        String str = this.deviceTypeId;
        String str2 = this.deviceId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("OMWDevice(deviceTypeId=", str, ", deviceId=", str2, ", deviceSerialNumber="), this.deviceSerialNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
