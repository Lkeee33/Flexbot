package com.amazon.rabbit.android.accessinformation.api.model;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointInfos.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0096\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 ¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", "", "acuId", "", "accessPointName", "accessPointImageStringData", "deliveryInstructions", "hasAccessOneClickExit", "", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "accessTrList", "", "place", "Lcom/amazon/rabbit/android/accessinformation/api/model/Place;", "loaderVisible", "latitude", "", "longitude", "unitNumbers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/api/model/Place;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getAcuId", "()Ljava/lang/String;", "getAccessPointName", "getAccessPointImageStringData", "getDeliveryInstructions", "getHasAccessOneClickExit", "()Z", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessTrList", "()Ljava/util/List;", "getPlace", "()Lcom/amazon/rabbit/android/accessinformation/api/model/Place;", "getLoaderVisible", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getUnitNumbers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/api/model/Place;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointInfo {
    private final String accessPointImageStringData;
    private final String accessPointName;
    private final AccessPointType accessPointType;
    private final List<String> accessTrList;
    private final String acuId;
    private final String deliveryInstructions;
    private final boolean hasAccessOneClickExit;
    private final Double latitude;
    private final boolean loaderVisible;
    private final Double longitude;
    private final Place place;
    private final List<String> unitNumbers;

    public AccessPointInfo(String acuId, String accessPointName, String accessPointImageStringData, String deliveryInstructions, boolean z2, AccessPointType accessPointType, List<String> accessTrList, Place place, boolean z3, Double d2, Double d3, List<String> unitNumbers) {
        Intrinsics.checkNotNullParameter(acuId, "acuId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(accessPointImageStringData, "accessPointImageStringData");
        Intrinsics.checkNotNullParameter(deliveryInstructions, "deliveryInstructions");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessTrList, "accessTrList");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(unitNumbers, "unitNumbers");
        this.acuId = acuId;
        this.accessPointName = accessPointName;
        this.accessPointImageStringData = accessPointImageStringData;
        this.deliveryInstructions = deliveryInstructions;
        this.hasAccessOneClickExit = z2;
        this.accessPointType = accessPointType;
        this.accessTrList = accessTrList;
        this.place = place;
        this.loaderVisible = z3;
        this.latitude = d2;
        this.longitude = d3;
        this.unitNumbers = unitNumbers;
    }

    public /* synthetic */ AccessPointInfo(String str, String str2, String str3, String str4, boolean z2, AccessPointType accessPointType, List list, Place place, boolean z3, Double d2, Double d3, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? false : z2, accessPointType, list, place, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? null : d2, (i2 & 1024) != 0 ? null : d3, (i2 & 2048) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessPointInfo copy$default(AccessPointInfo accessPointInfo, String str, String str2, String str3, String str4, boolean z2, AccessPointType accessPointType, List list, Place place, boolean z3, Double d2, Double d3, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessPointInfo.acuId;
        }
        if ((i2 & 2) != 0) {
            str2 = accessPointInfo.accessPointName;
        }
        if ((i2 & 4) != 0) {
            str3 = accessPointInfo.accessPointImageStringData;
        }
        if ((i2 & 8) != 0) {
            str4 = accessPointInfo.deliveryInstructions;
        }
        if ((i2 & 16) != 0) {
            z2 = accessPointInfo.hasAccessOneClickExit;
        }
        if ((i2 & 32) != 0) {
            accessPointType = accessPointInfo.accessPointType;
        }
        if ((i2 & 64) != 0) {
            list = accessPointInfo.accessTrList;
        }
        if ((i2 & 128) != 0) {
            place = accessPointInfo.place;
        }
        if ((i2 & 256) != 0) {
            z3 = accessPointInfo.loaderVisible;
        }
        if ((i2 & 512) != 0) {
            d2 = accessPointInfo.latitude;
        }
        if ((i2 & 1024) != 0) {
            d3 = accessPointInfo.longitude;
        }
        if ((i2 & 2048) != 0) {
            list2 = accessPointInfo.unitNumbers;
        }
        Double d4 = d3;
        List list3 = list2;
        boolean z4 = z3;
        Double d5 = d2;
        List list4 = list;
        Place place2 = place;
        boolean z5 = z2;
        AccessPointType accessPointType2 = accessPointType;
        return accessPointInfo.copy(str, str2, str3, str4, z5, accessPointType2, list4, place2, z4, d5, d4, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAcuId() {
        return this.acuId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final List<String> component12() {
        return this.unitNumbers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessPointName() {
        return this.accessPointName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointImageStringData() {
        return this.accessPointImageStringData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeliveryInstructions() {
        return this.deliveryInstructions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasAccessOneClickExit() {
        return this.hasAccessOneClickExit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AccessPointType getAccessPointType() {
        return this.accessPointType;
    }

    public final List<String> component7() {
        return this.accessTrList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Place getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getLoaderVisible() {
        return this.loaderVisible;
    }

    public final AccessPointInfo copy(String acuId, String accessPointName, String accessPointImageStringData, String deliveryInstructions, boolean hasAccessOneClickExit, AccessPointType accessPointType, List<String> accessTrList, Place place, boolean loaderVisible, Double latitude, Double longitude, List<String> unitNumbers) {
        Intrinsics.checkNotNullParameter(acuId, "acuId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(accessPointImageStringData, "accessPointImageStringData");
        Intrinsics.checkNotNullParameter(deliveryInstructions, "deliveryInstructions");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(accessTrList, "accessTrList");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(unitNumbers, "unitNumbers");
        return new AccessPointInfo(acuId, accessPointName, accessPointImageStringData, deliveryInstructions, hasAccessOneClickExit, accessPointType, accessTrList, place, loaderVisible, latitude, longitude, unitNumbers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointInfo)) {
            return false;
        }
        AccessPointInfo accessPointInfo = (AccessPointInfo) other;
        return Intrinsics.areEqual(this.acuId, accessPointInfo.acuId) && Intrinsics.areEqual(this.accessPointName, accessPointInfo.accessPointName) && Intrinsics.areEqual(this.accessPointImageStringData, accessPointInfo.accessPointImageStringData) && Intrinsics.areEqual(this.deliveryInstructions, accessPointInfo.deliveryInstructions) && this.hasAccessOneClickExit == accessPointInfo.hasAccessOneClickExit && this.accessPointType == accessPointInfo.accessPointType && Intrinsics.areEqual(this.accessTrList, accessPointInfo.accessTrList) && Intrinsics.areEqual(this.place, accessPointInfo.place) && this.loaderVisible == accessPointInfo.loaderVisible && Intrinsics.areEqual((Object) this.latitude, (Object) accessPointInfo.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) accessPointInfo.longitude) && Intrinsics.areEqual(this.unitNumbers, accessPointInfo.unitNumbers);
    }

    public final String getAccessPointImageStringData() {
        return this.accessPointImageStringData;
    }

    public final String getAccessPointName() {
        return this.accessPointName;
    }

    public final AccessPointType getAccessPointType() {
        return this.accessPointType;
    }

    public final List<String> getAccessTrList() {
        return this.accessTrList;
    }

    public final String getAcuId() {
        return this.acuId;
    }

    public final String getDeliveryInstructions() {
        return this.deliveryInstructions;
    }

    public final boolean getHasAccessOneClickExit() {
        return this.hasAccessOneClickExit;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final boolean getLoaderVisible() {
        return this.loaderVisible;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final Place getPlace() {
        return this.place;
    }

    public final List<String> getUnitNumbers() {
        return this.unitNumbers;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.place.hashCode() + B$$ExternalSyntheticOutline0.m((this.accessPointType.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.acuId.hashCode() * 31, 31, this.accessPointName), 31, this.accessPointImageStringData), 31, this.deliveryInstructions), 31, this.hasAccessOneClickExit)) * 31, 31, this.accessTrList)) * 31, 31, this.loaderVisible);
        Double d2 = this.latitude;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        return this.unitNumbers.hashCode() + ((iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.acuId;
        String str2 = this.accessPointName;
        String str3 = this.accessPointImageStringData;
        String str4 = this.deliveryInstructions;
        boolean z2 = this.hasAccessOneClickExit;
        AccessPointType accessPointType = this.accessPointType;
        List<String> list = this.accessTrList;
        Place place = this.place;
        boolean z3 = this.loaderVisible;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        List<String> list2 = this.unitNumbers;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessPointInfo(acuId=", str, ", accessPointName=", str2, ", accessPointImageStringData=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deliveryInstructions=", str4, ", hasAccessOneClickExit=");
        sbM.append(z2);
        sbM.append(", accessPointType=");
        sbM.append(accessPointType);
        sbM.append(", accessTrList=");
        sbM.append(list);
        sbM.append(", place=");
        sbM.append(place);
        sbM.append(", loaderVisible=");
        sbM.append(z3);
        sbM.append(", latitude=");
        sbM.append(d2);
        sbM.append(", longitude=");
        sbM.append(d3);
        sbM.append(", unitNumbers=");
        sbM.append(list2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
