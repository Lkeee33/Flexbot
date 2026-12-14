package com.amazon.rabbit.android.accessinformation.deviceprecheck;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicePreCheckHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JN\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "accessPointName", "accessPointType", "accessPointLatitude", "", "accessPointLongitude", "accessPointImageBase64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "getAccessPointName", "getAccessPointType", "getAccessPointLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAccessPointLongitude", "getAccessPointImageBase64", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointInfo {
    public static final int $stable = 0;
    private final String accessPointId;
    private final String accessPointImageBase64;
    private final Double accessPointLatitude;
    private final Double accessPointLongitude;
    private final String accessPointName;
    private final String accessPointType;

    public AccessPointInfo(String accessPointId, String accessPointName, String accessPointType, Double d2, Double d3, String accessPointImageBase64) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointImageBase64, "accessPointImageBase64");
        this.accessPointId = accessPointId;
        this.accessPointName = accessPointName;
        this.accessPointType = accessPointType;
        this.accessPointLatitude = d2;
        this.accessPointLongitude = d3;
        this.accessPointImageBase64 = accessPointImageBase64;
    }

    public static /* synthetic */ AccessPointInfo copy$default(AccessPointInfo accessPointInfo, String str, String str2, String str3, Double d2, Double d3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessPointInfo.accessPointId;
        }
        if ((i2 & 2) != 0) {
            str2 = accessPointInfo.accessPointName;
        }
        if ((i2 & 4) != 0) {
            str3 = accessPointInfo.accessPointType;
        }
        if ((i2 & 8) != 0) {
            d2 = accessPointInfo.accessPointLatitude;
        }
        if ((i2 & 16) != 0) {
            d3 = accessPointInfo.accessPointLongitude;
        }
        if ((i2 & 32) != 0) {
            str4 = accessPointInfo.accessPointImageBase64;
        }
        Double d4 = d3;
        String str5 = str4;
        return accessPointInfo.copy(str, str2, str3, d2, d4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessPointName() {
        return this.accessPointName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointType() {
        return this.accessPointType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getAccessPointLatitude() {
        return this.accessPointLatitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAccessPointLongitude() {
        return this.accessPointLongitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessPointImageBase64() {
        return this.accessPointImageBase64;
    }

    public final AccessPointInfo copy(String accessPointId, String accessPointName, String accessPointType, Double accessPointLatitude, Double accessPointLongitude, String accessPointImageBase64) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointImageBase64, "accessPointImageBase64");
        return new AccessPointInfo(accessPointId, accessPointName, accessPointType, accessPointLatitude, accessPointLongitude, accessPointImageBase64);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointInfo)) {
            return false;
        }
        AccessPointInfo accessPointInfo = (AccessPointInfo) other;
        return Intrinsics.areEqual(this.accessPointId, accessPointInfo.accessPointId) && Intrinsics.areEqual(this.accessPointName, accessPointInfo.accessPointName) && Intrinsics.areEqual(this.accessPointType, accessPointInfo.accessPointType) && Intrinsics.areEqual((Object) this.accessPointLatitude, (Object) accessPointInfo.accessPointLatitude) && Intrinsics.areEqual((Object) this.accessPointLongitude, (Object) accessPointInfo.accessPointLongitude) && Intrinsics.areEqual(this.accessPointImageBase64, accessPointInfo.accessPointImageBase64);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAccessPointImageBase64() {
        return this.accessPointImageBase64;
    }

    public final Double getAccessPointLatitude() {
        return this.accessPointLatitude;
    }

    public final Double getAccessPointLongitude() {
        return this.accessPointLongitude;
    }

    public final String getAccessPointName() {
        return this.accessPointName;
    }

    public final String getAccessPointType() {
        return this.accessPointType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.accessPointName), 31, this.accessPointType);
        Double d2 = this.accessPointLatitude;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.accessPointLongitude;
        return this.accessPointImageBase64.hashCode() + ((iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.accessPointId;
        String str2 = this.accessPointName;
        String str3 = this.accessPointType;
        Double d2 = this.accessPointLatitude;
        Double d3 = this.accessPointLongitude;
        String str4 = this.accessPointImageBase64;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessPointInfo(accessPointId=", str, ", accessPointName=", str2, ", accessPointType=");
        sbM.append(str3);
        sbM.append(", accessPointLatitude=");
        sbM.append(d2);
        sbM.append(", accessPointLongitude=");
        sbM.append(d3);
        sbM.append(", accessPointImageBase64=");
        sbM.append(str4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
