package com.amazon.rabbit.android.accessinformation.data;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickAccessUnlockActionStateModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jp\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "accessPointName", "unitNumber", "stopId", "accessPointLatitude", "", "accessPointLongitude", "businessHoursStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "getBuildingId", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointName", "getUnitNumber", "getStopId", "getAccessPointLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAccessPointLongitude", "getBusinessHoursStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OneClickAccessUnlockActionStateModel {
    public static final int $stable = 0;
    private final String accessPointId;
    private final Double accessPointLatitude;
    private final Double accessPointLongitude;
    private final String accessPointName;
    private final AccessPointType accessPointType;
    private final String buildingId;
    private final String businessHoursStatus;
    private final String stopId;
    private final String unitNumber;

    public OneClickAccessUnlockActionStateModel(String accessPointId, String buildingId, AccessPointType accessPointType, String accessPointName, String str, String stopId, Double d2, Double d3, String str2) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(buildingId, "buildingId");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.accessPointId = accessPointId;
        this.buildingId = buildingId;
        this.accessPointType = accessPointType;
        this.accessPointName = accessPointName;
        this.unitNumber = str;
        this.stopId = stopId;
        this.accessPointLatitude = d2;
        this.accessPointLongitude = d3;
        this.businessHoursStatus = str2;
    }

    public /* synthetic */ OneClickAccessUnlockActionStateModel(String str, String str2, AccessPointType accessPointType, String str3, String str4, String str5, Double d2, Double d3, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, accessPointType, str3, (i2 & 16) != 0 ? null : str4, str5, d2, d3, (i2 & 256) != 0 ? null : str6);
    }

    public static /* synthetic */ OneClickAccessUnlockActionStateModel copy$default(OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, String str, String str2, AccessPointType accessPointType, String str3, String str4, String str5, Double d2, Double d3, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oneClickAccessUnlockActionStateModel.accessPointId;
        }
        if ((i2 & 2) != 0) {
            str2 = oneClickAccessUnlockActionStateModel.buildingId;
        }
        if ((i2 & 4) != 0) {
            accessPointType = oneClickAccessUnlockActionStateModel.accessPointType;
        }
        if ((i2 & 8) != 0) {
            str3 = oneClickAccessUnlockActionStateModel.accessPointName;
        }
        if ((i2 & 16) != 0) {
            str4 = oneClickAccessUnlockActionStateModel.unitNumber;
        }
        if ((i2 & 32) != 0) {
            str5 = oneClickAccessUnlockActionStateModel.stopId;
        }
        if ((i2 & 64) != 0) {
            d2 = oneClickAccessUnlockActionStateModel.accessPointLatitude;
        }
        if ((i2 & 128) != 0) {
            d3 = oneClickAccessUnlockActionStateModel.accessPointLongitude;
        }
        if ((i2 & 256) != 0) {
            str6 = oneClickAccessUnlockActionStateModel.businessHoursStatus;
        }
        Double d4 = d3;
        String str7 = str6;
        String str8 = str5;
        Double d5 = d2;
        String str9 = str4;
        AccessPointType accessPointType2 = accessPointType;
        return oneClickAccessUnlockActionStateModel.copy(str, str2, accessPointType2, str3, str9, str8, d5, d4, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildingId() {
        return this.buildingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AccessPointType getAccessPointType() {
        return this.accessPointType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessPointName() {
        return this.accessPointName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnitNumber() {
        return this.unitNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getAccessPointLatitude() {
        return this.accessPointLatitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getAccessPointLongitude() {
        return this.accessPointLongitude;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBusinessHoursStatus() {
        return this.businessHoursStatus;
    }

    public final OneClickAccessUnlockActionStateModel copy(String accessPointId, String buildingId, AccessPointType accessPointType, String accessPointName, String unitNumber, String stopId, Double accessPointLatitude, Double accessPointLongitude, String businessHoursStatus) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(buildingId, "buildingId");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new OneClickAccessUnlockActionStateModel(accessPointId, buildingId, accessPointType, accessPointName, unitNumber, stopId, accessPointLatitude, accessPointLongitude, businessHoursStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickAccessUnlockActionStateModel)) {
            return false;
        }
        OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel = (OneClickAccessUnlockActionStateModel) other;
        return Intrinsics.areEqual(this.accessPointId, oneClickAccessUnlockActionStateModel.accessPointId) && Intrinsics.areEqual(this.buildingId, oneClickAccessUnlockActionStateModel.buildingId) && this.accessPointType == oneClickAccessUnlockActionStateModel.accessPointType && Intrinsics.areEqual(this.accessPointName, oneClickAccessUnlockActionStateModel.accessPointName) && Intrinsics.areEqual(this.unitNumber, oneClickAccessUnlockActionStateModel.unitNumber) && Intrinsics.areEqual(this.stopId, oneClickAccessUnlockActionStateModel.stopId) && Intrinsics.areEqual((Object) this.accessPointLatitude, (Object) oneClickAccessUnlockActionStateModel.accessPointLatitude) && Intrinsics.areEqual((Object) this.accessPointLongitude, (Object) oneClickAccessUnlockActionStateModel.accessPointLongitude) && Intrinsics.areEqual(this.businessHoursStatus, oneClickAccessUnlockActionStateModel.businessHoursStatus);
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

    public final String getBuildingId() {
        return this.buildingId;
    }

    public final String getBusinessHoursStatus() {
        return this.businessHoursStatus;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getUnitNumber() {
        return this.unitNumber;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.accessPointType.hashCode() + c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.buildingId)) * 31, 31, this.accessPointName);
        String str = this.unitNumber;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.stopId);
        Double d2 = this.accessPointLatitude;
        int iHashCode = (iM2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.accessPointLongitude;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str2 = this.businessHoursStatus;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.accessPointId;
        String str2 = this.buildingId;
        AccessPointType accessPointType = this.accessPointType;
        String str3 = this.accessPointName;
        String str4 = this.unitNumber;
        String str5 = this.stopId;
        Double d2 = this.accessPointLatitude;
        Double d3 = this.accessPointLongitude;
        String str6 = this.businessHoursStatus;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("OneClickAccessUnlockActionStateModel(accessPointId=", str, ", buildingId=", str2, ", accessPointType=");
        sbM.append(accessPointType);
        sbM.append(", accessPointName=");
        sbM.append(str3);
        sbM.append(", unitNumber=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", stopId=", str5, ", accessPointLatitude=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", accessPointLongitude=", d3, ", businessHoursStatus=");
        return G$$ExternalSyntheticOutline0.m(sbM, str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
