package com.amazon.rabbitjj.polaris.datamodel;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceModels.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbitjj/polaris/datamodel/Device;", "", "id", "", "label", "services", "Lcom/amazon/rabbitjj/polaris/datamodel/DeviceServices;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbitjj/polaris/datamodel/DeviceServices;)V", "getId", "()Ljava/lang/String;", "getLabel", "getServices", "()Lcom/amazon/rabbitjj/polaris/datamodel/DeviceServices;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Device {
    private final String id;
    private final String label;
    private final DeviceServices services;

    public Device(String id, String str, DeviceServices deviceServices) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.label = str;
        this.services = deviceServices;
    }

    public static /* synthetic */ Device copy$default(Device device, String str, String str2, DeviceServices deviceServices, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = device.id;
        }
        if ((i2 & 2) != 0) {
            str2 = device.label;
        }
        if ((i2 & 4) != 0) {
            deviceServices = device.services;
        }
        return device.copy(str, str2, deviceServices);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeviceServices getServices() {
        return this.services;
    }

    public final Device copy(String id, String label, DeviceServices services) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Device(id, label, services);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Device)) {
            return false;
        }
        Device device = (Device) other;
        return Intrinsics.areEqual(this.id, device.id) && Intrinsics.areEqual(this.label, device.label) && Intrinsics.areEqual(this.services, device.services);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final DeviceServices getServices() {
        return this.services;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DeviceServices deviceServices = this.services;
        return iHashCode2 + (deviceServices != null ? deviceServices.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.label;
        DeviceServices deviceServices = this.services;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Device(id=", str, ", label=", str2, ", services=");
        sbM.append(deviceServices);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
