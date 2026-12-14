package com.amazon.lastmile.deviceProfile;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DeviceProfile.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/lastmile/deviceProfile/DeviceProfile;", "", "deviceTypeID", "", "deviceID", "deviceMake", "deviceModel", "deviceOs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceTypeID", "()Ljava/lang/String;", "getDeviceID", "getDeviceMake", "getDeviceModel", "getDeviceOs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "device-profile-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceProfile {
    private final String deviceID;
    private final String deviceMake;
    private final String deviceModel;
    private final String deviceOs;
    private final String deviceTypeID;

    public DeviceProfile(String deviceTypeID, String deviceID, String str, String str2, String deviceOs) {
        Intrinsics.checkNotNullParameter(deviceTypeID, "deviceTypeID");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceOs, "deviceOs");
        this.deviceTypeID = deviceTypeID;
        this.deviceID = deviceID;
        this.deviceMake = str;
        this.deviceModel = str2;
        this.deviceOs = deviceOs;
        if (StringsKt__StringsKt.trim((CharSequence) deviceTypeID).toString().length() <= 0) {
            throw new IllegalArgumentException("Device Type Id cannot be null or empty");
        }
        if (StringsKt__StringsKt.trim((CharSequence) deviceID).toString().length() <= 0) {
            throw new IllegalArgumentException("Device Id cannot be null of empty");
        }
        if (StringsKt__StringsKt.trim((CharSequence) deviceOs).toString().length() <= 0) {
            throw new IllegalArgumentException("Device OS cannot be null or empty");
        }
        if (str != null && StringsKt__StringsKt.trim((CharSequence) str).toString().length() <= 0) {
            throw new IllegalArgumentException("Device make cannot be empty");
        }
        if (str2 != null && StringsKt__StringsKt.trim((CharSequence) str2).toString().length() <= 0) {
            throw new IllegalArgumentException("Device model cannot be empty");
        }
    }

    public /* synthetic */ DeviceProfile(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, str5);
    }

    public static /* synthetic */ DeviceProfile copy$default(DeviceProfile deviceProfile, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceProfile.deviceTypeID;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceProfile.deviceID;
        }
        if ((i2 & 4) != 0) {
            str3 = deviceProfile.deviceMake;
        }
        if ((i2 & 8) != 0) {
            str4 = deviceProfile.deviceModel;
        }
        if ((i2 & 16) != 0) {
            str5 = deviceProfile.deviceOs;
        }
        String str6 = str5;
        String str7 = str3;
        return deviceProfile.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceTypeID() {
        return this.deviceTypeID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceMake() {
        return this.deviceMake;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceOs() {
        return this.deviceOs;
    }

    public final DeviceProfile copy(String deviceTypeID, String deviceID, String deviceMake, String deviceModel, String deviceOs) {
        Intrinsics.checkNotNullParameter(deviceTypeID, "deviceTypeID");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceOs, "deviceOs");
        return new DeviceProfile(deviceTypeID, deviceID, deviceMake, deviceModel, deviceOs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceProfile)) {
            return false;
        }
        DeviceProfile deviceProfile = (DeviceProfile) other;
        return Intrinsics.areEqual(this.deviceTypeID, deviceProfile.deviceTypeID) && Intrinsics.areEqual(this.deviceID, deviceProfile.deviceID) && Intrinsics.areEqual(this.deviceMake, deviceProfile.deviceMake) && Intrinsics.areEqual(this.deviceModel, deviceProfile.deviceModel) && Intrinsics.areEqual(this.deviceOs, deviceProfile.deviceOs);
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final String getDeviceMake() {
        return this.deviceMake;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getDeviceOs() {
        return this.deviceOs;
    }

    public final String getDeviceTypeID() {
        return this.deviceTypeID;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.deviceTypeID.hashCode() * 31, 31, this.deviceID);
        String str = this.deviceMake;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceModel;
        return this.deviceOs.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.deviceTypeID;
        String str2 = this.deviceID;
        String str3 = this.deviceMake;
        String str4 = this.deviceModel;
        String str5 = this.deviceOs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DeviceProfile(deviceTypeID=", str, ", deviceID=", str2, ", deviceMake=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deviceModel=", str4, ", deviceOs=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
