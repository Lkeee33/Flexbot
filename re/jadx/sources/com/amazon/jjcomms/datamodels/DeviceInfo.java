package com.amazon.jjcomms.datamodels;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Devices.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceInfo;", "", "name", "", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "macAddress", "<init>", "(Ljava/lang/String;Lcom/amazon/jjcomms/datamodels/DeviceType;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getType", "()Lcom/amazon/jjcomms/datamodels/DeviceType;", "getMacAddress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceInfo {
    private final String macAddress;
    private final String name;
    private final DeviceType type;

    public DeviceInfo(String name, DeviceType type, String macAddress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.name = name;
        this.type = type;
        this.macAddress = macAddress;
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, DeviceType deviceType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceInfo.name;
        }
        if ((i2 & 2) != 0) {
            deviceType = deviceInfo.type;
        }
        if ((i2 & 4) != 0) {
            str2 = deviceInfo.macAddress;
        }
        return deviceInfo.copy(str, deviceType, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    public final DeviceInfo copy(String name, DeviceType type, String macAddress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        return new DeviceInfo(name, type, macAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.areEqual(this.name, deviceInfo.name) && Intrinsics.areEqual(this.type, deviceInfo.type) && Intrinsics.areEqual(this.macAddress, deviceInfo.macAddress);
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final String getName() {
        return this.name;
    }

    public final DeviceType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.macAddress.hashCode() + ((this.type.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.name;
        DeviceType deviceType = this.type;
        String str2 = this.macAddress;
        StringBuilder sb = new StringBuilder("DeviceInfo(name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(deviceType);
        sb.append(", macAddress=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
