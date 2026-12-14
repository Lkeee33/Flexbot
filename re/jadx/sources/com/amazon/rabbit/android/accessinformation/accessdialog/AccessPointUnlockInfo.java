package com.amazon.rabbit.android.accessinformation.accessdialog;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.api.model.AccessPointInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ^\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessPointUnlockInfo;", "", "accessPointInfo", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", "shouldEnableUnlockButton", "", "isLoaderVisible", "stopId", "", "substopsIds", "", "distanceBadge", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceBadge;", "distanceToDriver", "", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;ZZLjava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceBadge;Ljava/lang/Float;)V", "getAccessPointInfo", "()Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", "getShouldEnableUnlockButton", "()Z", "getStopId", "()Ljava/lang/String;", "getSubstopsIds", "()Ljava/util/List;", "getDistanceBadge", "()Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceBadge;", "setDistanceBadge", "(Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceBadge;)V", "getDistanceToDriver", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;ZZLjava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceBadge;Ljava/lang/Float;)Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessPointUnlockInfo;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointUnlockInfo {
    public static final int $stable = 8;
    private final AccessPointInfo accessPointInfo;
    private DistanceBadge distanceBadge;
    private final Float distanceToDriver;
    private final boolean isLoaderVisible;
    private final boolean shouldEnableUnlockButton;
    private final String stopId;
    private final List<String> substopsIds;

    public AccessPointUnlockInfo(AccessPointInfo accessPointInfo, boolean z2, boolean z3, String stopId, List<String> substopsIds, DistanceBadge distanceBadge, Float f2) {
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopsIds, "substopsIds");
        this.accessPointInfo = accessPointInfo;
        this.shouldEnableUnlockButton = z2;
        this.isLoaderVisible = z3;
        this.stopId = stopId;
        this.substopsIds = substopsIds;
        this.distanceBadge = distanceBadge;
        this.distanceToDriver = f2;
    }

    public /* synthetic */ AccessPointUnlockInfo(AccessPointInfo accessPointInfo, boolean z2, boolean z3, String str, List list, DistanceBadge distanceBadge, Float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(accessPointInfo, z2, z3, str, list, (i2 & 32) != 0 ? null : distanceBadge, (i2 & 64) != 0 ? null : f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessPointUnlockInfo copy$default(AccessPointUnlockInfo accessPointUnlockInfo, AccessPointInfo accessPointInfo, boolean z2, boolean z3, String str, List list, DistanceBadge distanceBadge, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessPointInfo = accessPointUnlockInfo.accessPointInfo;
        }
        if ((i2 & 2) != 0) {
            z2 = accessPointUnlockInfo.shouldEnableUnlockButton;
        }
        if ((i2 & 4) != 0) {
            z3 = accessPointUnlockInfo.isLoaderVisible;
        }
        if ((i2 & 8) != 0) {
            str = accessPointUnlockInfo.stopId;
        }
        if ((i2 & 16) != 0) {
            list = accessPointUnlockInfo.substopsIds;
        }
        if ((i2 & 32) != 0) {
            distanceBadge = accessPointUnlockInfo.distanceBadge;
        }
        if ((i2 & 64) != 0) {
            f2 = accessPointUnlockInfo.distanceToDriver;
        }
        DistanceBadge distanceBadge2 = distanceBadge;
        Float f3 = f2;
        List list2 = list;
        boolean z4 = z3;
        return accessPointUnlockInfo.copy(accessPointInfo, z2, z4, str, list2, distanceBadge2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldEnableUnlockButton() {
        return this.shouldEnableUnlockButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoaderVisible() {
        return this.isLoaderVisible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component5() {
        return this.substopsIds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DistanceBadge getDistanceBadge() {
        return this.distanceBadge;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getDistanceToDriver() {
        return this.distanceToDriver;
    }

    public final AccessPointUnlockInfo copy(AccessPointInfo accessPointInfo, boolean shouldEnableUnlockButton, boolean isLoaderVisible, String stopId, List<String> substopsIds, DistanceBadge distanceBadge, Float distanceToDriver) {
        Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopsIds, "substopsIds");
        return new AccessPointUnlockInfo(accessPointInfo, shouldEnableUnlockButton, isLoaderVisible, stopId, substopsIds, distanceBadge, distanceToDriver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointUnlockInfo)) {
            return false;
        }
        AccessPointUnlockInfo accessPointUnlockInfo = (AccessPointUnlockInfo) other;
        return Intrinsics.areEqual(this.accessPointInfo, accessPointUnlockInfo.accessPointInfo) && this.shouldEnableUnlockButton == accessPointUnlockInfo.shouldEnableUnlockButton && this.isLoaderVisible == accessPointUnlockInfo.isLoaderVisible && Intrinsics.areEqual(this.stopId, accessPointUnlockInfo.stopId) && Intrinsics.areEqual(this.substopsIds, accessPointUnlockInfo.substopsIds) && Intrinsics.areEqual(this.distanceBadge, accessPointUnlockInfo.distanceBadge) && Intrinsics.areEqual((Object) this.distanceToDriver, (Object) accessPointUnlockInfo.distanceToDriver);
    }

    public final AccessPointInfo getAccessPointInfo() {
        return this.accessPointInfo;
    }

    public final DistanceBadge getDistanceBadge() {
        return this.distanceBadge;
    }

    public final Float getDistanceToDriver() {
        return this.distanceToDriver;
    }

    public final boolean getShouldEnableUnlockButton() {
        return this.shouldEnableUnlockButton;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSubstopsIds() {
        return this.substopsIds;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.accessPointInfo.hashCode() * 31, 31, this.shouldEnableUnlockButton), 31, this.isLoaderVisible), 31, this.stopId), 31, this.substopsIds);
        DistanceBadge distanceBadge = this.distanceBadge;
        int iHashCode = (iM + (distanceBadge == null ? 0 : distanceBadge.hashCode())) * 31;
        Float f2 = this.distanceToDriver;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final boolean isLoaderVisible() {
        return this.isLoaderVisible;
    }

    public final void setDistanceBadge(DistanceBadge distanceBadge) {
        this.distanceBadge = distanceBadge;
    }

    public String toString() {
        AccessPointInfo accessPointInfo = this.accessPointInfo;
        boolean z2 = this.shouldEnableUnlockButton;
        boolean z3 = this.isLoaderVisible;
        String str = this.stopId;
        List<String> list = this.substopsIds;
        DistanceBadge distanceBadge = this.distanceBadge;
        Float f2 = this.distanceToDriver;
        StringBuilder sb = new StringBuilder("AccessPointUnlockInfo(accessPointInfo=");
        sb.append(accessPointInfo);
        sb.append(", shouldEnableUnlockButton=");
        sb.append(z2);
        sb.append(", isLoaderVisible=");
        CanvasKt$$ExternalSyntheticOutline0.m(", stopId=", str, ", substopsIds=", sb, z3);
        sb.append(list);
        sb.append(", distanceBadge=");
        sb.append(distanceBadge);
        sb.append(", distanceToDriver=");
        sb.append(f2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
