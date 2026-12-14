package com.amazon.rabbitjj.common.datamodel;

import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoLocation.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbitjj/common/datamodel/GeoLocation;", "", "latitude", "", "longitude", "altitude", "bearing", "accuracy", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getAltitude", "getBearing", "getAccuracy", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbitjj/common/datamodel/GeoLocation;", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeoLocation {
    private final Double accuracy;
    private final Double altitude;
    private final Double bearing;
    private final Double latitude;
    private final Double longitude;

    public GeoLocation(Double d2, Double d3, Double d4, Double d5, Double d6) {
        this.latitude = d2;
        this.longitude = d3;
        this.altitude = d4;
        this.bearing = d5;
        this.accuracy = d6;
    }

    public static /* synthetic */ GeoLocation copy$default(GeoLocation geoLocation, Double d2, Double d3, Double d4, Double d5, Double d6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = geoLocation.latitude;
        }
        if ((i2 & 2) != 0) {
            d3 = geoLocation.longitude;
        }
        if ((i2 & 4) != 0) {
            d4 = geoLocation.altitude;
        }
        if ((i2 & 8) != 0) {
            d5 = geoLocation.bearing;
        }
        if ((i2 & 16) != 0) {
            d6 = geoLocation.accuracy;
        }
        Double d7 = d6;
        Double d8 = d4;
        return geoLocation.copy(d2, d3, d8, d5, d7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAccuracy() {
        return this.accuracy;
    }

    public final GeoLocation copy(Double latitude, Double longitude, Double altitude, Double bearing, Double accuracy) {
        return new GeoLocation(latitude, longitude, altitude, bearing, accuracy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoLocation)) {
            return false;
        }
        GeoLocation geoLocation = (GeoLocation) other;
        return Intrinsics.areEqual((Object) this.latitude, (Object) geoLocation.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) geoLocation.longitude) && Intrinsics.areEqual((Object) this.altitude, (Object) geoLocation.altitude) && Intrinsics.areEqual((Object) this.bearing, (Object) geoLocation.bearing) && Intrinsics.areEqual((Object) this.accuracy, (Object) geoLocation.accuracy);
    }

    public final Double getAccuracy() {
        return this.accuracy;
    }

    public final Double getAltitude() {
        return this.altitude;
    }

    public final Double getBearing() {
        return this.bearing;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        Double d2 = this.latitude;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.longitude;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.altitude;
        int iHashCode3 = (iHashCode2 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.bearing;
        int iHashCode4 = (iHashCode3 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.accuracy;
        return iHashCode4 + (d6 != null ? d6.hashCode() : 0);
    }

    public String toString() {
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        Double d4 = this.altitude;
        Double d5 = this.bearing;
        Double d6 = this.accuracy;
        StringBuilder sb = new StringBuilder("GeoLocation(latitude=");
        sb.append(d2);
        sb.append(", longitude=");
        sb.append(d3);
        sb.append(", altitude=");
        Event$$ExternalSyntheticOutline0.m(sb, d4, ", bearing=", d5, ", accuracy=");
        sb.append(d6);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
