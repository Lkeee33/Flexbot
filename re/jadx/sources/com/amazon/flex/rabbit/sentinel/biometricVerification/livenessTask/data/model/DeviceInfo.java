package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInfo.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/DeviceInfo;", "", "appInstanceId", "", "appPlatform", "appVersion", "deviceId", DeviceInformationInspector.OS_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppInstanceId", "()Ljava/lang/String;", "getAppPlatform", "getAppVersion", "getDeviceId", "getOsVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceInfo {
    public static final int $stable = 0;
    private final String appInstanceId;
    private final String appPlatform;
    private final String appVersion;
    private final String deviceId;
    private final String osVersion;

    public DeviceInfo(String appInstanceId, String appPlatform, String appVersion, String deviceId, String osVersion) {
        Intrinsics.checkNotNullParameter(appInstanceId, "appInstanceId");
        Intrinsics.checkNotNullParameter(appPlatform, "appPlatform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        this.appInstanceId = appInstanceId;
        this.appPlatform = appPlatform;
        this.appVersion = appVersion;
        this.deviceId = deviceId;
        this.osVersion = osVersion;
        if (appInstanceId.length() <= 0) {
            throw new IllegalArgumentException("appInstanceId must not be empty");
        }
        if (deviceId.length() <= 0) {
            throw new IllegalArgumentException("deviceId must not be empty");
        }
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceInfo.appInstanceId;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceInfo.appPlatform;
        }
        if ((i2 & 4) != 0) {
            str3 = deviceInfo.appVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = deviceInfo.deviceId;
        }
        if ((i2 & 16) != 0) {
            str5 = deviceInfo.osVersion;
        }
        String str6 = str5;
        String str7 = str3;
        return deviceInfo.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppPlatform() {
        return this.appPlatform;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    public final DeviceInfo copy(String appInstanceId, String appPlatform, String appVersion, String deviceId, String osVersion) {
        Intrinsics.checkNotNullParameter(appInstanceId, "appInstanceId");
        Intrinsics.checkNotNullParameter(appPlatform, "appPlatform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        return new DeviceInfo(appInstanceId, appPlatform, appVersion, deviceId, osVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.areEqual(this.appInstanceId, deviceInfo.appInstanceId) && Intrinsics.areEqual(this.appPlatform, deviceInfo.appPlatform) && Intrinsics.areEqual(this.appVersion, deviceInfo.appVersion) && Intrinsics.areEqual(this.deviceId, deviceInfo.deviceId) && Intrinsics.areEqual(this.osVersion, deviceInfo.osVersion);
    }

    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    public final String getAppPlatform() {
        return this.appPlatform;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public int hashCode() {
        return this.osVersion.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.appInstanceId.hashCode() * 31, 31, this.appPlatform), 31, this.appVersion), 31, this.deviceId);
    }

    public String toString() {
        String str = this.appInstanceId;
        String str2 = this.appPlatform;
        String str3 = this.appVersion;
        String str4 = this.deviceId;
        String str5 = this.osVersion;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DeviceInfo(appInstanceId=", str, ", appPlatform=", str2, ", appVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deviceId=", str4, ", osVersion=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
