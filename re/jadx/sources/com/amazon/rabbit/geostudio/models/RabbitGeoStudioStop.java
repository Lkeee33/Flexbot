package com.amazon.rabbit.geostudio.models;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitGeoStudioStopSelection.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003Jj\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStop;", "", "stopId", "", "stopNumber", "", "addressId", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "displayAddress", "latitude", "", "longitude", "status", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStopStatus;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStopStatus;)V", "getStopId", "()Ljava/lang/String;", "getStopNumber", "()I", "getAddressId", "getPlaceId", "getDisplayAddress", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getStatus", "()Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStopStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStopStatus;)Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStop;", "equals", "", "other", "hashCode", "toString", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitGeoStudioStop {
    private final String addressId;
    private final String displayAddress;
    private final Double latitude;
    private final Double longitude;
    private final String placeId;
    private final RabbitGeoStudioStopStatus status;
    private final String stopId;
    private final int stopNumber;

    public RabbitGeoStudioStop(String stopId, int i2, String str, String str2, String str3, Double d2, Double d3, RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.stopNumber = i2;
        this.addressId = str;
        this.placeId = str2;
        this.displayAddress = str3;
        this.latitude = d2;
        this.longitude = d3;
        this.status = rabbitGeoStudioStopStatus;
    }

    public /* synthetic */ RabbitGeoStudioStop(String str, int i2, String str2, String str3, String str4, Double d2, Double d3, RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : d2, (i3 & 64) != 0 ? null : d3, (i3 & 128) != 0 ? null : rabbitGeoStudioStopStatus);
    }

    public static /* synthetic */ RabbitGeoStudioStop copy$default(RabbitGeoStudioStop rabbitGeoStudioStop, String str, int i2, String str2, String str3, String str4, Double d2, Double d3, RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rabbitGeoStudioStop.stopId;
        }
        if ((i3 & 2) != 0) {
            i2 = rabbitGeoStudioStop.stopNumber;
        }
        if ((i3 & 4) != 0) {
            str2 = rabbitGeoStudioStop.addressId;
        }
        if ((i3 & 8) != 0) {
            str3 = rabbitGeoStudioStop.placeId;
        }
        if ((i3 & 16) != 0) {
            str4 = rabbitGeoStudioStop.displayAddress;
        }
        if ((i3 & 32) != 0) {
            d2 = rabbitGeoStudioStop.latitude;
        }
        if ((i3 & 64) != 0) {
            d3 = rabbitGeoStudioStop.longitude;
        }
        if ((i3 & 128) != 0) {
            rabbitGeoStudioStopStatus = rabbitGeoStudioStop.status;
        }
        Double d4 = d3;
        RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus2 = rabbitGeoStudioStopStatus;
        String str5 = str4;
        Double d5 = d2;
        return rabbitGeoStudioStop.copy(str, i2, str2, str3, str5, d5, d4, rabbitGeoStudioStopStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStopNumber() {
        return this.stopNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayAddress() {
        return this.displayAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RabbitGeoStudioStopStatus getStatus() {
        return this.status;
    }

    public final RabbitGeoStudioStop copy(String stopId, int stopNumber, String addressId, String placeId, String displayAddress, Double latitude, Double longitude, RabbitGeoStudioStopStatus status) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new RabbitGeoStudioStop(stopId, stopNumber, addressId, placeId, displayAddress, latitude, longitude, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitGeoStudioStop)) {
            return false;
        }
        RabbitGeoStudioStop rabbitGeoStudioStop = (RabbitGeoStudioStop) other;
        return Intrinsics.areEqual(this.stopId, rabbitGeoStudioStop.stopId) && this.stopNumber == rabbitGeoStudioStop.stopNumber && Intrinsics.areEqual(this.addressId, rabbitGeoStudioStop.addressId) && Intrinsics.areEqual(this.placeId, rabbitGeoStudioStop.placeId) && Intrinsics.areEqual(this.displayAddress, rabbitGeoStudioStop.displayAddress) && Intrinsics.areEqual((Object) this.latitude, (Object) rabbitGeoStudioStop.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) rabbitGeoStudioStop.longitude) && this.status == rabbitGeoStudioStop.status;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getDisplayAddress() {
        return this.displayAddress;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final RabbitGeoStudioStopStatus getStatus() {
        return this.status;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final int getStopNumber() {
        return this.stopNumber;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.stopNumber, this.stopId.hashCode() * 31, 31);
        String str = this.addressId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayAddress;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus = this.status;
        return iHashCode5 + (rabbitGeoStudioStopStatus != null ? rabbitGeoStudioStopStatus.hashCode() : 0);
    }

    public String toString() {
        String str = this.stopId;
        int i2 = this.stopNumber;
        String str2 = this.addressId;
        String str3 = this.placeId;
        String str4 = this.displayAddress;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        RabbitGeoStudioStopStatus rabbitGeoStudioStopStatus = this.status;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "RabbitGeoStudioStop(stopId=", str, ", stopNumber=", ", addressId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", placeId=", str3, ", displayAddress=");
        sbM.append(str4);
        sbM.append(", latitude=");
        sbM.append(d2);
        sbM.append(", longitude=");
        sbM.append(d3);
        sbM.append(", status=");
        sbM.append(rabbitGeoStudioStopStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
