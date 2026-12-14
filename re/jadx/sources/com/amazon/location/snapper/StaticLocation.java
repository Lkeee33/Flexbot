package com.amazon.location.snapper;

import com.amazon.geo.client.navigation.Coordinate;
import com.amazon.geo.client.navigation.ECStaticLocation;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StaticLocation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J0\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/amazon/location/snapper/StaticLocation;", "", "targetPoint", "Lcom/amazon/location/model/geofence/LatLng;", "direction", "", "pointOnRoad", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Ljava/lang/Double;Lcom/amazon/location/model/geofence/LatLng;)V", "ecStaticLocation", "Lcom/amazon/geo/client/navigation/ECStaticLocation;", "(Lcom/amazon/geo/client/navigation/ECStaticLocation;)V", "getTargetPoint", "()Lcom/amazon/location/model/geofence/LatLng;", "getDirection", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPointOnRoad", "toECStaticLocation", "component1", "component2", "component3", "copy", "(Lcom/amazon/location/model/geofence/LatLng;Ljava/lang/Double;Lcom/amazon/location/model/geofence/LatLng;)Lcom/amazon/location/snapper/StaticLocation;", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StaticLocation {
    private final Double direction;
    private final LatLng pointOnRoad;
    private final LatLng targetPoint;

    public StaticLocation(ECStaticLocation ecStaticLocation) {
        Intrinsics.checkNotNullParameter(ecStaticLocation, "ecStaticLocation");
        LatLng latLng = new LatLng(ecStaticLocation.getTargetPoint().getLatitude(), ecStaticLocation.getTargetPoint().getLongitude());
        Double direction = ecStaticLocation.getDirection();
        Coordinate pointOnRoad = ecStaticLocation.getPointOnRoad();
        this(latLng, direction, pointOnRoad != null ? new LatLng(pointOnRoad.getLatitude(), pointOnRoad.getLongitude()) : null);
    }

    public StaticLocation(LatLng targetPoint, Double d2, LatLng latLng) {
        Intrinsics.checkNotNullParameter(targetPoint, "targetPoint");
        this.targetPoint = targetPoint;
        this.direction = d2;
        this.pointOnRoad = latLng;
    }

    public /* synthetic */ StaticLocation(LatLng latLng, Double d2, LatLng latLng2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(latLng, (i2 & 2) != 0 ? null : d2, (i2 & 4) != 0 ? null : latLng2);
    }

    public static /* synthetic */ StaticLocation copy$default(StaticLocation staticLocation, LatLng latLng, Double d2, LatLng latLng2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = staticLocation.targetPoint;
        }
        if ((i2 & 2) != 0) {
            d2 = staticLocation.direction;
        }
        if ((i2 & 4) != 0) {
            latLng2 = staticLocation.pointOnRoad;
        }
        return staticLocation.copy(latLng, d2, latLng2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getTargetPoint() {
        return this.targetPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatLng getPointOnRoad() {
        return this.pointOnRoad;
    }

    public final StaticLocation copy(LatLng targetPoint, Double direction, LatLng pointOnRoad) {
        Intrinsics.checkNotNullParameter(targetPoint, "targetPoint");
        return new StaticLocation(targetPoint, direction, pointOnRoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticLocation)) {
            return false;
        }
        StaticLocation staticLocation = (StaticLocation) other;
        return Intrinsics.areEqual(this.targetPoint, staticLocation.targetPoint) && Intrinsics.areEqual((Object) this.direction, (Object) staticLocation.direction) && Intrinsics.areEqual(this.pointOnRoad, staticLocation.pointOnRoad);
    }

    public final Double getDirection() {
        return this.direction;
    }

    public final LatLng getPointOnRoad() {
        return this.pointOnRoad;
    }

    public final LatLng getTargetPoint() {
        return this.targetPoint;
    }

    public int hashCode() {
        int iHashCode = this.targetPoint.hashCode() * 31;
        Double d2 = this.direction;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        LatLng latLng = this.pointOnRoad;
        return iHashCode2 + (latLng != null ? latLng.hashCode() : 0);
    }

    public final ECStaticLocation toECStaticLocation() {
        Coordinate coordinate = new Coordinate(this.targetPoint.getLongitude(), this.targetPoint.getLatitude());
        Double d2 = this.direction;
        LatLng latLng = this.pointOnRoad;
        return new ECStaticLocation(coordinate, d2, latLng != null ? new Coordinate(latLng.getLongitude(), latLng.getLatitude()) : null);
    }

    public String toString() {
        return "StaticLocation(targetPoint=" + this.targetPoint + ", direction=" + this.direction + ", pointOnRoad=" + this.pointOnRoad + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
