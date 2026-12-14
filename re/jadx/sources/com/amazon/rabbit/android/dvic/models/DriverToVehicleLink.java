package com.amazon.rabbit.android.dvic.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.d2v.SmileLightInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverToVehicleLink.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/DriverToVehicleLink;", "", "linkId", "", "linkStartAt", "vehicleInformation", "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "vin", "smileLightInfo", "Lcom/amazon/rabbit/android/data/d2v/SmileLightInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/lang/String;Lcom/amazon/rabbit/android/data/d2v/SmileLightInfo;)V", "getLinkId", "()Ljava/lang/String;", "getLinkStartAt", "getVehicleInformation", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getVin", "getSmileLightInfo", "()Lcom/amazon/rabbit/android/data/d2v/SmileLightInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverToVehicleLink {
    public static final int $stable = SmileLightInfo.$stable;
    private final String linkId;
    private final String linkStartAt;
    private final SmileLightInfo smileLightInfo;
    private final VehicleData vehicleInformation;
    private final String vin;

    public DriverToVehicleLink(String str, String str2, VehicleData vehicleData, String str3, SmileLightInfo smileLightInfo) {
        this.linkId = str;
        this.linkStartAt = str2;
        this.vehicleInformation = vehicleData;
        this.vin = str3;
        this.smileLightInfo = smileLightInfo;
    }

    public static /* synthetic */ DriverToVehicleLink copy$default(DriverToVehicleLink driverToVehicleLink, String str, String str2, VehicleData vehicleData, String str3, SmileLightInfo smileLightInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = driverToVehicleLink.linkId;
        }
        if ((i2 & 2) != 0) {
            str2 = driverToVehicleLink.linkStartAt;
        }
        if ((i2 & 4) != 0) {
            vehicleData = driverToVehicleLink.vehicleInformation;
        }
        if ((i2 & 8) != 0) {
            str3 = driverToVehicleLink.vin;
        }
        if ((i2 & 16) != 0) {
            smileLightInfo = driverToVehicleLink.smileLightInfo;
        }
        SmileLightInfo smileLightInfo2 = smileLightInfo;
        VehicleData vehicleData2 = vehicleData;
        return driverToVehicleLink.copy(str, str2, vehicleData2, str3, smileLightInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkStartAt() {
        return this.linkStartAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VehicleData getVehicleInformation() {
        return this.vehicleInformation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SmileLightInfo getSmileLightInfo() {
        return this.smileLightInfo;
    }

    public final DriverToVehicleLink copy(String linkId, String linkStartAt, VehicleData vehicleInformation, String vin, SmileLightInfo smileLightInfo) {
        return new DriverToVehicleLink(linkId, linkStartAt, vehicleInformation, vin, smileLightInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverToVehicleLink)) {
            return false;
        }
        DriverToVehicleLink driverToVehicleLink = (DriverToVehicleLink) other;
        return Intrinsics.areEqual(this.linkId, driverToVehicleLink.linkId) && Intrinsics.areEqual(this.linkStartAt, driverToVehicleLink.linkStartAt) && Intrinsics.areEqual(this.vehicleInformation, driverToVehicleLink.vehicleInformation) && Intrinsics.areEqual(this.vin, driverToVehicleLink.vin) && Intrinsics.areEqual(this.smileLightInfo, driverToVehicleLink.smileLightInfo);
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final String getLinkStartAt() {
        return this.linkStartAt;
    }

    public final SmileLightInfo getSmileLightInfo() {
        return this.smileLightInfo;
    }

    public final VehicleData getVehicleInformation() {
        return this.vehicleInformation;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        String str = this.linkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkStartAt;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        VehicleData vehicleData = this.vehicleInformation;
        int iHashCode3 = (iHashCode2 + (vehicleData == null ? 0 : vehicleData.hashCode())) * 31;
        String str3 = this.vin;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SmileLightInfo smileLightInfo = this.smileLightInfo;
        return iHashCode4 + (smileLightInfo != null ? smileLightInfo.hashCode() : 0);
    }

    public String toString() {
        String str = this.linkId;
        String str2 = this.linkStartAt;
        VehicleData vehicleData = this.vehicleInformation;
        String str3 = this.vin;
        SmileLightInfo smileLightInfo = this.smileLightInfo;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DriverToVehicleLink(linkId=", str, ", linkStartAt=", str2, ", vehicleInformation=");
        sbM.append(vehicleData);
        sbM.append(", vin=");
        sbM.append(str3);
        sbM.append(", smileLightInfo=");
        sbM.append(smileLightInfo);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
