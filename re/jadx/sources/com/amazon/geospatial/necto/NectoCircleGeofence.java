package com.amazon.geospatial.necto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/necto/NectoCircleGeofence;", "", "radius", "", "longitude", "latitude", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getRadius", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getLatitude", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/geospatial/necto/NectoCircleGeofence;", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoCircleGeofence {
    private final Double latitude;
    private final Double longitude;
    private final Double radius;

    public NectoCircleGeofence(Double d2, Double d3, Double d4) {
        this.radius = d2;
        this.longitude = d3;
        this.latitude = d4;
    }

    public static /* synthetic */ NectoCircleGeofence copy$default(NectoCircleGeofence nectoCircleGeofence, Double d2, Double d3, Double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = nectoCircleGeofence.radius;
        }
        if ((i2 & 2) != 0) {
            d3 = nectoCircleGeofence.longitude;
        }
        if ((i2 & 4) != 0) {
            d4 = nectoCircleGeofence.latitude;
        }
        return nectoCircleGeofence.copy(d2, d3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    public final NectoCircleGeofence copy(Double radius, Double longitude, Double latitude) {
        return new NectoCircleGeofence(radius, longitude, latitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoCircleGeofence)) {
            return false;
        }
        NectoCircleGeofence nectoCircleGeofence = (NectoCircleGeofence) other;
        return Intrinsics.areEqual((Object) this.radius, (Object) nectoCircleGeofence.radius) && Intrinsics.areEqual((Object) this.longitude, (Object) nectoCircleGeofence.longitude) && Intrinsics.areEqual((Object) this.latitude, (Object) nectoCircleGeofence.latitude);
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final Double getRadius() {
        return this.radius;
    }

    public int hashCode() {
        Double d2 = this.radius;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.longitude;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.latitude;
        return iHashCode2 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        return "NectoCircleGeofence(radius=" + this.radius + ", longitude=" + this.longitude + ", latitude=" + this.latitude + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
