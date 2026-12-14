package com.amazon.rabbit.android.accessinformation.deviceprecheck;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicePreCheckHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointAndPlaceInfo;", "", "accessPointInfo", "Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "unitPlaceId", "", "buildingPlaceId", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointInfo", "()Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "getUnitPlaceId", "()Ljava/lang/String;", "getBuildingPlaceId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class AccessPointAndPlaceInfo {
    private final AccessPointInfo accessPointInfo;
    private final String buildingPlaceId;
    private final String unitPlaceId;

    public AccessPointAndPlaceInfo(AccessPointInfo accessPointInfo, String str, String str2) {
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        this.accessPointInfo = accessPointInfo;
        this.unitPlaceId = str;
        this.buildingPlaceId = str2;
    }

    public static /* synthetic */ AccessPointAndPlaceInfo copy$default(AccessPointAndPlaceInfo accessPointAndPlaceInfo, AccessPointInfo accessPointInfo, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessPointInfo = accessPointAndPlaceInfo.accessPointInfo;
        }
        if ((i2 & 2) != 0) {
            str = accessPointAndPlaceInfo.unitPlaceId;
        }
        if ((i2 & 4) != 0) {
            str2 = accessPointAndPlaceInfo.buildingPlaceId;
        }
        return accessPointAndPlaceInfo.copy(accessPointInfo, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public final AccessPointAndPlaceInfo copy(AccessPointInfo accessPointInfo, String unitPlaceId, String buildingPlaceId) {
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        return new AccessPointAndPlaceInfo(accessPointInfo, unitPlaceId, buildingPlaceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointAndPlaceInfo)) {
            return false;
        }
        AccessPointAndPlaceInfo accessPointAndPlaceInfo = (AccessPointAndPlaceInfo) other;
        return Intrinsics.areEqual(this.accessPointInfo, accessPointAndPlaceInfo.accessPointInfo) && Intrinsics.areEqual(this.unitPlaceId, accessPointAndPlaceInfo.unitPlaceId) && Intrinsics.areEqual(this.buildingPlaceId, accessPointAndPlaceInfo.buildingPlaceId);
    }

    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public int hashCode() {
        int iHashCode = this.accessPointInfo.hashCode() * 31;
        String str = this.unitPlaceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buildingPlaceId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        AccessPointInfo accessPointInfo = this.accessPointInfo;
        String str = this.unitPlaceId;
        String str2 = this.buildingPlaceId;
        StringBuilder sb = new StringBuilder("AccessPointAndPlaceInfo(accessPointInfo=");
        sb.append(accessPointInfo);
        sb.append(", unitPlaceId=");
        sb.append(str);
        sb.append(", buildingPlaceId=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
