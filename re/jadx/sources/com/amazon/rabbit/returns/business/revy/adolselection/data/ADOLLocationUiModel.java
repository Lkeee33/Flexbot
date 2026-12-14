package com.amazon.rabbit.returns.business.revy.adolselection.data;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ADOLLocationUiModel.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\t\u00106\u001a\u00020\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¤\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00109J\u0014\u0010:\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020=HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0013\u0010)\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010\u0017¨\u0006?"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "", "id", "", "name", "type", "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationType;", "addressLine", "distanceText", "travelTimeText", "returnByText", "returnByEpochMillis", "", "mapLabel", "latitude", "", "longitude", "isActive", "", "instructions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationType;", "getAddressLine", "getDistanceText", "getTravelTimeText", "getReturnByText", "getReturnByEpochMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMapLabel", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "()Z", "getInstructions", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, "getNotes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/String;)Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ADOLLocationUiModel {
    private final String addressLine;
    private final String distanceText;
    private final String id;
    private final String instructions;
    private final boolean isActive;
    private final Double latitude;
    private final Double longitude;
    private final String mapLabel;
    private final String name;
    private final Long returnByEpochMillis;
    private final String returnByText;
    private final String travelTimeText;
    private final ADOLLocationType type;

    public ADOLLocationUiModel(String id, String name, ADOLLocationType aDOLLocationType, String str, String str2, String str3, String str4, Long l2, String str5, Double d2, Double d3, boolean z2, String str6) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.type = aDOLLocationType;
        this.addressLine = str;
        this.distanceText = str2;
        this.travelTimeText = str3;
        this.returnByText = str4;
        this.returnByEpochMillis = l2;
        this.mapLabel = str5;
        this.latitude = d2;
        this.longitude = d3;
        this.isActive = z2;
        this.instructions = str6;
    }

    public /* synthetic */ ADOLLocationUiModel(String str, String str2, ADOLLocationType aDOLLocationType, String str3, String str4, String str5, String str6, Long l2, String str7, Double d2, Double d3, boolean z2, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, aDOLLocationType, str3, str4, str5, str6, (i2 & 128) != 0 ? null : l2, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : d2, (i2 & 1024) != 0 ? null : d3, (i2 & 2048) != 0 ? true : z2, (i2 & 4096) != 0 ? null : str8);
    }

    public static /* synthetic */ ADOLLocationUiModel copy$default(ADOLLocationUiModel aDOLLocationUiModel, String str, String str2, ADOLLocationType aDOLLocationType, String str3, String str4, String str5, String str6, Long l2, String str7, Double d2, Double d3, boolean z2, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aDOLLocationUiModel.id;
        }
        return aDOLLocationUiModel.copy(str, (i2 & 2) != 0 ? aDOLLocationUiModel.name : str2, (i2 & 4) != 0 ? aDOLLocationUiModel.type : aDOLLocationType, (i2 & 8) != 0 ? aDOLLocationUiModel.addressLine : str3, (i2 & 16) != 0 ? aDOLLocationUiModel.distanceText : str4, (i2 & 32) != 0 ? aDOLLocationUiModel.travelTimeText : str5, (i2 & 64) != 0 ? aDOLLocationUiModel.returnByText : str6, (i2 & 128) != 0 ? aDOLLocationUiModel.returnByEpochMillis : l2, (i2 & 256) != 0 ? aDOLLocationUiModel.mapLabel : str7, (i2 & 512) != 0 ? aDOLLocationUiModel.latitude : d2, (i2 & 1024) != 0 ? aDOLLocationUiModel.longitude : d3, (i2 & 2048) != 0 ? aDOLLocationUiModel.isActive : z2, (i2 & 4096) != 0 ? aDOLLocationUiModel.instructions : str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ADOLLocationType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDistanceText() {
        return this.distanceText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTravelTimeText() {
        return this.travelTimeText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReturnByText() {
        return this.returnByText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getReturnByEpochMillis() {
        return this.returnByEpochMillis;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMapLabel() {
        return this.mapLabel;
    }

    public final ADOLLocationUiModel copy(String id, String name, ADOLLocationType type, String addressLine, String distanceText, String travelTimeText, String returnByText, Long returnByEpochMillis, String mapLabel, Double latitude, Double longitude, boolean isActive, String instructions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ADOLLocationUiModel(id, name, type, addressLine, distanceText, travelTimeText, returnByText, returnByEpochMillis, mapLabel, latitude, longitude, isActive, instructions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ADOLLocationUiModel)) {
            return false;
        }
        ADOLLocationUiModel aDOLLocationUiModel = (ADOLLocationUiModel) other;
        return Intrinsics.areEqual(this.id, aDOLLocationUiModel.id) && Intrinsics.areEqual(this.name, aDOLLocationUiModel.name) && this.type == aDOLLocationUiModel.type && Intrinsics.areEqual(this.addressLine, aDOLLocationUiModel.addressLine) && Intrinsics.areEqual(this.distanceText, aDOLLocationUiModel.distanceText) && Intrinsics.areEqual(this.travelTimeText, aDOLLocationUiModel.travelTimeText) && Intrinsics.areEqual(this.returnByText, aDOLLocationUiModel.returnByText) && Intrinsics.areEqual(this.returnByEpochMillis, aDOLLocationUiModel.returnByEpochMillis) && Intrinsics.areEqual(this.mapLabel, aDOLLocationUiModel.mapLabel) && Intrinsics.areEqual((Object) this.latitude, (Object) aDOLLocationUiModel.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) aDOLLocationUiModel.longitude) && this.isActive == aDOLLocationUiModel.isActive && Intrinsics.areEqual(this.instructions, aDOLLocationUiModel.instructions);
    }

    public final String getAddressLine() {
        return this.addressLine;
    }

    public final String getDistanceText() {
        return this.distanceText;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getMapLabel() {
        return this.mapLabel;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotes() {
        String str = this.instructions;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final Long getReturnByEpochMillis() {
        return this.returnByEpochMillis;
    }

    public final String getReturnByText() {
        return this.returnByText;
    }

    public final String getTravelTimeText() {
        return this.travelTimeText;
    }

    public final ADOLLocationType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name);
        ADOLLocationType aDOLLocationType = this.type;
        int iHashCode = (iM + (aDOLLocationType == null ? 0 : aDOLLocationType.hashCode())) * 31;
        String str = this.addressLine;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.distanceText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.travelTimeText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.returnByText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.returnByEpochMillis;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.mapLabel;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode8 + (d3 == null ? 0 : d3.hashCode())) * 31, 31, this.isActive);
        String str6 = this.instructions;
        return iM2 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        ADOLLocationType aDOLLocationType = this.type;
        String str3 = this.addressLine;
        String str4 = this.distanceText;
        String str5 = this.travelTimeText;
        String str6 = this.returnByText;
        Long l2 = this.returnByEpochMillis;
        String str7 = this.mapLabel;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        boolean z2 = this.isActive;
        String str8 = this.instructions;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ADOLLocationUiModel(id=", str, ", name=", str2, ", type=");
        sbM.append(aDOLLocationType);
        sbM.append(", addressLine=");
        sbM.append(str3);
        sbM.append(", distanceText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", travelTimeText=", str5, ", returnByText=");
        sbM.append(str6);
        sbM.append(", returnByEpochMillis=");
        sbM.append(l2);
        sbM.append(", mapLabel=");
        sbM.append(str7);
        sbM.append(", latitude=");
        sbM.append(d2);
        sbM.append(", longitude=");
        sbM.append(d3);
        sbM.append(", isActive=");
        sbM.append(z2);
        sbM.append(", instructions=");
        return G$$ExternalSyntheticOutline0.m(sbM, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
