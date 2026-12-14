package com.amazon.geospatial.necto;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoRequestData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/necto/NectoRequestAddress;", "", "addressID", "", "placeID", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, ShipperContainerMessagePayload.SERVICE_AREA_ID, "transporterId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressID", "()Ljava/lang/String;", "getPlaceID", "getStationCode", "getServiceAreaId", "getTransporterId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoRequestAddress {
    private final String addressID;
    private final String placeID;
    private final String serviceAreaId;
    private final String stationCode;
    private final String transporterId;

    public NectoRequestAddress(String str, String str2, String str3, String str4, String str5) {
        this.addressID = str;
        this.placeID = str2;
        this.stationCode = str3;
        this.serviceAreaId = str4;
        this.transporterId = str5;
    }

    public /* synthetic */ NectoRequestAddress(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ NectoRequestAddress copy$default(NectoRequestAddress nectoRequestAddress, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nectoRequestAddress.addressID;
        }
        if ((i2 & 2) != 0) {
            str2 = nectoRequestAddress.placeID;
        }
        if ((i2 & 4) != 0) {
            str3 = nectoRequestAddress.stationCode;
        }
        if ((i2 & 8) != 0) {
            str4 = nectoRequestAddress.serviceAreaId;
        }
        if ((i2 & 16) != 0) {
            str5 = nectoRequestAddress.transporterId;
        }
        String str6 = str5;
        String str7 = str3;
        return nectoRequestAddress.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressID() {
        return this.addressID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceID() {
        return this.placeID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final NectoRequestAddress copy(String addressID, String placeID, String stationCode, String serviceAreaId, String transporterId) {
        return new NectoRequestAddress(addressID, placeID, stationCode, serviceAreaId, transporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoRequestAddress)) {
            return false;
        }
        NectoRequestAddress nectoRequestAddress = (NectoRequestAddress) other;
        return Intrinsics.areEqual(this.addressID, nectoRequestAddress.addressID) && Intrinsics.areEqual(this.placeID, nectoRequestAddress.placeID) && Intrinsics.areEqual(this.stationCode, nectoRequestAddress.stationCode) && Intrinsics.areEqual(this.serviceAreaId, nectoRequestAddress.serviceAreaId) && Intrinsics.areEqual(this.transporterId, nectoRequestAddress.transporterId);
    }

    public final String getAddressID() {
        return this.addressID;
    }

    public final String getPlaceID() {
        return this.placeID;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        String str = this.addressID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stationCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serviceAreaId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.transporterId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.addressID;
        String str2 = this.placeID;
        String str3 = this.stationCode;
        String str4 = this.serviceAreaId;
        String str5 = this.transporterId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NectoRequestAddress(addressID=", str, ", placeID=", str2, ", stationCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", serviceAreaId=", str4, ", transporterId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
