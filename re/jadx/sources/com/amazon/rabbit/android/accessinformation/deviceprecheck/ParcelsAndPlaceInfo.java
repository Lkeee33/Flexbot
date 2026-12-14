package com.amazon.rabbit.android.accessinformation.deviceprecheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicePreCheckHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/ParcelsAndPlaceInfo;", "", "contractIds", "", "", "", "unitPlaceId", "buildingPlaceId", "accessPointInfo", "Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "<init>", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;)V", "getContractIds", "()Ljava/util/Set;", "getUnitPlaceId", "()Ljava/lang/String;", "getBuildingPlaceId", "getAccessPointInfo", "()Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ParcelsAndPlaceInfo {
    private final AccessPointInfo accessPointInfo;
    private final String buildingPlaceId;
    private final Set<List<String>> contractIds;
    private final String unitPlaceId;

    public ParcelsAndPlaceInfo(Set<List<String>> contractIds, String str, String str2, AccessPointInfo accessPointInfo) {
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        this.contractIds = contractIds;
        this.unitPlaceId = str;
        this.buildingPlaceId = str2;
        this.accessPointInfo = accessPointInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParcelsAndPlaceInfo copy$default(ParcelsAndPlaceInfo parcelsAndPlaceInfo, Set set, String str, String str2, AccessPointInfo accessPointInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = parcelsAndPlaceInfo.contractIds;
        }
        if ((i2 & 2) != 0) {
            str = parcelsAndPlaceInfo.unitPlaceId;
        }
        if ((i2 & 4) != 0) {
            str2 = parcelsAndPlaceInfo.buildingPlaceId;
        }
        if ((i2 & 8) != 0) {
            accessPointInfo = parcelsAndPlaceInfo.accessPointInfo;
        }
        return parcelsAndPlaceInfo.copy(set, str, str2, accessPointInfo);
    }

    public final Set<List<String>> component1() {
        return this.contractIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    public final ParcelsAndPlaceInfo copy(Set<List<String>> contractIds, String unitPlaceId, String buildingPlaceId, AccessPointInfo accessPointInfo) {
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        return new ParcelsAndPlaceInfo(contractIds, unitPlaceId, buildingPlaceId, accessPointInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParcelsAndPlaceInfo)) {
            return false;
        }
        ParcelsAndPlaceInfo parcelsAndPlaceInfo = (ParcelsAndPlaceInfo) other;
        return Intrinsics.areEqual(this.contractIds, parcelsAndPlaceInfo.contractIds) && Intrinsics.areEqual(this.unitPlaceId, parcelsAndPlaceInfo.unitPlaceId) && Intrinsics.areEqual(this.buildingPlaceId, parcelsAndPlaceInfo.buildingPlaceId) && Intrinsics.areEqual(this.accessPointInfo, parcelsAndPlaceInfo.accessPointInfo);
    }

    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public final Set<List<String>> getContractIds() {
        return this.contractIds;
    }

    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public int hashCode() {
        int iHashCode = this.contractIds.hashCode() * 31;
        String str = this.unitPlaceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buildingPlaceId;
        return this.accessPointInfo.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "ParcelsAndPlaceInfo(contractIds=" + this.contractIds + ", unitPlaceId=" + this.unitPlaceId + ", buildingPlaceId=" + this.buildingPlaceId + ", accessPointInfo=" + this.accessPointInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
