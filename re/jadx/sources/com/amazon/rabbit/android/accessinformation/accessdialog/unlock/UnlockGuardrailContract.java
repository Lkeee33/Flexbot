package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnlockGuardrailContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J|\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailContract;", "", "accessPointLatitude", "", "accessPointLongitude", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, HandleDeliveryExceptionTask.KEY_BUILDING_ID, "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "accessPointName", "autoUnlock", "", "stopId", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;ZLjava/lang/String;)V", "getAccessPointLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAccessPointLongitude", "getTrIds", "()Ljava/util/List;", "getPlaceId", "()Ljava/lang/String;", "getAccessPointId", "getBuildingId", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointName", "getAutoUnlock", "()Z", "getStopId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;ZLjava/lang/String;)Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/UnlockGuardrailContract;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockGuardrailContract {
    public static final int $stable = 8;
    private final String accessPointId;
    private final Double accessPointLatitude;
    private final Double accessPointLongitude;
    private final String accessPointName;
    private final AccessPointType accessPointType;
    private final boolean autoUnlock;
    private final String buildingId;
    private final String placeId;
    private final String stopId;
    private final List<String> trIds;

    public UnlockGuardrailContract(Double d2, Double d3, List<String> trIds, String placeId, String accessPointId, String buildingId, AccessPointType accessPointType, String accessPointName, boolean z2, String stopId) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(buildingId, "buildingId");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.accessPointLatitude = d2;
        this.accessPointLongitude = d3;
        this.trIds = trIds;
        this.placeId = placeId;
        this.accessPointId = accessPointId;
        this.buildingId = buildingId;
        this.accessPointType = accessPointType;
        this.accessPointName = accessPointName;
        this.autoUnlock = z2;
        this.stopId = stopId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnlockGuardrailContract copy$default(UnlockGuardrailContract unlockGuardrailContract, Double d2, Double d3, List list, String str, String str2, String str3, AccessPointType accessPointType, String str4, boolean z2, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = unlockGuardrailContract.accessPointLatitude;
        }
        if ((i2 & 2) != 0) {
            d3 = unlockGuardrailContract.accessPointLongitude;
        }
        if ((i2 & 4) != 0) {
            list = unlockGuardrailContract.trIds;
        }
        if ((i2 & 8) != 0) {
            str = unlockGuardrailContract.placeId;
        }
        if ((i2 & 16) != 0) {
            str2 = unlockGuardrailContract.accessPointId;
        }
        if ((i2 & 32) != 0) {
            str3 = unlockGuardrailContract.buildingId;
        }
        if ((i2 & 64) != 0) {
            accessPointType = unlockGuardrailContract.accessPointType;
        }
        if ((i2 & 128) != 0) {
            str4 = unlockGuardrailContract.accessPointName;
        }
        if ((i2 & 256) != 0) {
            z2 = unlockGuardrailContract.autoUnlock;
        }
        if ((i2 & 512) != 0) {
            str5 = unlockGuardrailContract.stopId;
        }
        boolean z3 = z2;
        String str6 = str5;
        AccessPointType accessPointType2 = accessPointType;
        String str7 = str4;
        String str8 = str2;
        String str9 = str3;
        return unlockGuardrailContract.copy(d2, d3, list, str, str8, str9, accessPointType2, str7, z3, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAccessPointLatitude() {
        return this.accessPointLatitude;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getAccessPointLongitude() {
        return this.accessPointLongitude;
    }

    public final List<String> component3() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBuildingId() {
        return this.buildingId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AccessPointType getAccessPointType() {
        return this.accessPointType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccessPointName() {
        return this.accessPointName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAutoUnlock() {
        return this.autoUnlock;
    }

    public final UnlockGuardrailContract copy(Double accessPointLatitude, Double accessPointLongitude, List<String> trIds, String placeId, String accessPointId, String buildingId, AccessPointType accessPointType, String accessPointName, boolean autoUnlock, String stopId) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(buildingId, "buildingId");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new UnlockGuardrailContract(accessPointLatitude, accessPointLongitude, trIds, placeId, accessPointId, buildingId, accessPointType, accessPointName, autoUnlock, stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockGuardrailContract)) {
            return false;
        }
        UnlockGuardrailContract unlockGuardrailContract = (UnlockGuardrailContract) other;
        return Intrinsics.areEqual((Object) this.accessPointLatitude, (Object) unlockGuardrailContract.accessPointLatitude) && Intrinsics.areEqual((Object) this.accessPointLongitude, (Object) unlockGuardrailContract.accessPointLongitude) && Intrinsics.areEqual(this.trIds, unlockGuardrailContract.trIds) && Intrinsics.areEqual(this.placeId, unlockGuardrailContract.placeId) && Intrinsics.areEqual(this.accessPointId, unlockGuardrailContract.accessPointId) && Intrinsics.areEqual(this.buildingId, unlockGuardrailContract.buildingId) && this.accessPointType == unlockGuardrailContract.accessPointType && Intrinsics.areEqual(this.accessPointName, unlockGuardrailContract.accessPointName) && this.autoUnlock == unlockGuardrailContract.autoUnlock && Intrinsics.areEqual(this.stopId, unlockGuardrailContract.stopId);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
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

    public final AccessPointType getAccessPointType() {
        return this.accessPointType;
    }

    public final boolean getAutoUnlock() {
        return this.autoUnlock;
    }

    public final String getBuildingId() {
        return this.buildingId;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        Double d2 = this.accessPointLatitude;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.accessPointLongitude;
        return this.stopId.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.accessPointType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31, 31, this.trIds), 31, this.placeId), 31, this.accessPointId), 31, this.buildingId)) * 31, 31, this.accessPointName), 31, this.autoUnlock);
    }

    public String toString() {
        Double d2 = this.accessPointLatitude;
        Double d3 = this.accessPointLongitude;
        List<String> list = this.trIds;
        String str = this.placeId;
        String str2 = this.accessPointId;
        String str3 = this.buildingId;
        AccessPointType accessPointType = this.accessPointType;
        String str4 = this.accessPointName;
        boolean z2 = this.autoUnlock;
        String str5 = this.stopId;
        StringBuilder sb = new StringBuilder("UnlockGuardrailContract(accessPointLatitude=");
        sb.append(d2);
        sb.append(", accessPointLongitude=");
        sb.append(d3);
        sb.append(", trIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", placeId=", str, ", accessPointId=", sb, list);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", buildingId=", str3, ", accessPointType=");
        sb.append(accessPointType);
        sb.append(", accessPointName=");
        sb.append(str4);
        sb.append(", autoUnlock=");
        return L$$ExternalSyntheticOutline0.m(", stopId=", str5, CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
