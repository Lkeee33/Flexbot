package com.amazon.rabbit.android.accessinformation.deviceprecheck;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicePreCheckHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/DevicePreCheckAccessPointInfo;", "", "contractIds", "", "", "", "accessPointInfo", "Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "unitPlaceId", "buildingPlaceId", "<init>", "(Ljava/util/Set;Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;Ljava/lang/String;Ljava/lang/String;)V", "getContractIds", "()Ljava/util/Set;", "getAccessPointInfo", "()Lcom/amazon/rabbit/android/accessinformation/deviceprecheck/AccessPointInfo;", "getUnitPlaceId", "()Ljava/lang/String;", "getBuildingPlaceId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DevicePreCheckAccessPointInfo {
    public static final int $stable = 8;
    private final AccessPointInfo accessPointInfo;
    private final String buildingPlaceId;
    private final Set<List<String>> contractIds;
    private final String unitPlaceId;

    /* JADX WARN: Multi-variable type inference failed */
    public DevicePreCheckAccessPointInfo(Set<? extends List<String>> contractIds, AccessPointInfo accessPointInfo, String str, String str2) {
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        this.contractIds = contractIds;
        this.accessPointInfo = accessPointInfo;
        this.unitPlaceId = str;
        this.buildingPlaceId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DevicePreCheckAccessPointInfo copy$default(DevicePreCheckAccessPointInfo devicePreCheckAccessPointInfo, Set set, AccessPointInfo accessPointInfo, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = devicePreCheckAccessPointInfo.contractIds;
        }
        if ((i2 & 2) != 0) {
            accessPointInfo = devicePreCheckAccessPointInfo.accessPointInfo;
        }
        if ((i2 & 4) != 0) {
            str = devicePreCheckAccessPointInfo.unitPlaceId;
        }
        if ((i2 & 8) != 0) {
            str2 = devicePreCheckAccessPointInfo.buildingPlaceId;
        }
        return devicePreCheckAccessPointInfo.copy(set, accessPointInfo, str, str2);
    }

    public final Set<List<String>> component1() {
        return this.contractIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public final DevicePreCheckAccessPointInfo copy(Set<? extends List<String>> contractIds, AccessPointInfo accessPointInfo, String unitPlaceId, String buildingPlaceId) {
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        return new DevicePreCheckAccessPointInfo(contractIds, accessPointInfo, unitPlaceId, buildingPlaceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicePreCheckAccessPointInfo)) {
            return false;
        }
        DevicePreCheckAccessPointInfo devicePreCheckAccessPointInfo = (DevicePreCheckAccessPointInfo) other;
        return Intrinsics.areEqual(this.contractIds, devicePreCheckAccessPointInfo.contractIds) && Intrinsics.areEqual(this.accessPointInfo, devicePreCheckAccessPointInfo.accessPointInfo) && Intrinsics.areEqual(this.unitPlaceId, devicePreCheckAccessPointInfo.unitPlaceId) && Intrinsics.areEqual(this.buildingPlaceId, devicePreCheckAccessPointInfo.buildingPlaceId);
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
        int iHashCode = (this.accessPointInfo.hashCode() + (this.contractIds.hashCode() * 31)) * 31;
        String str = this.unitPlaceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buildingPlaceId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Set<List<String>> set = this.contractIds;
        AccessPointInfo accessPointInfo = this.accessPointInfo;
        String str = this.unitPlaceId;
        String str2 = this.buildingPlaceId;
        StringBuilder sb = new StringBuilder("DevicePreCheckAccessPointInfo(contractIds=");
        sb.append(set);
        sb.append(", accessPointInfo=");
        sb.append(accessPointInfo);
        sb.append(", unitPlaceId=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", buildingPlaceId=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
