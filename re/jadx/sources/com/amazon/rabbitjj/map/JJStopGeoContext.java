package com.amazon.rabbitjj.map;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: compiled from: MapboxSnapshotConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbitjj/map/JJStopGeoContext;", "", "distance", "", "vanLocation", "Lorg/maplibre/android/geometry/LatLng;", "geoCenter", "boundingBoxCenter", "<init>", "(DLorg/maplibre/android/geometry/LatLng;Lorg/maplibre/android/geometry/LatLng;Lorg/maplibre/android/geometry/LatLng;)V", "getDistance", "()D", "getVanLocation", "()Lorg/maplibre/android/geometry/LatLng;", "getGeoCenter", "getBoundingBoxCenter", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JJStopGeoContext {
    private final LatLng boundingBoxCenter;
    private final double distance;
    private final LatLng geoCenter;
    private final LatLng vanLocation;

    public JJStopGeoContext(double d2, LatLng vanLocation, LatLng geoCenter, LatLng boundingBoxCenter) {
        Intrinsics.checkNotNullParameter(vanLocation, "vanLocation");
        Intrinsics.checkNotNullParameter(geoCenter, "geoCenter");
        Intrinsics.checkNotNullParameter(boundingBoxCenter, "boundingBoxCenter");
        this.distance = d2;
        this.vanLocation = vanLocation;
        this.geoCenter = geoCenter;
        this.boundingBoxCenter = boundingBoxCenter;
    }

    public static /* synthetic */ JJStopGeoContext copy$default(JJStopGeoContext jJStopGeoContext, double d2, LatLng latLng, LatLng latLng2, LatLng latLng3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = jJStopGeoContext.distance;
        }
        double d3 = d2;
        if ((i2 & 2) != 0) {
            latLng = jJStopGeoContext.vanLocation;
        }
        LatLng latLng4 = latLng;
        if ((i2 & 4) != 0) {
            latLng2 = jJStopGeoContext.geoCenter;
        }
        LatLng latLng5 = latLng2;
        if ((i2 & 8) != 0) {
            latLng3 = jJStopGeoContext.boundingBoxCenter;
        }
        return jJStopGeoContext.copy(d3, latLng4, latLng5, latLng3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LatLng getVanLocation() {
        return this.vanLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatLng getGeoCenter() {
        return this.geoCenter;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LatLng getBoundingBoxCenter() {
        return this.boundingBoxCenter;
    }

    public final JJStopGeoContext copy(double distance, LatLng vanLocation, LatLng geoCenter, LatLng boundingBoxCenter) {
        Intrinsics.checkNotNullParameter(vanLocation, "vanLocation");
        Intrinsics.checkNotNullParameter(geoCenter, "geoCenter");
        Intrinsics.checkNotNullParameter(boundingBoxCenter, "boundingBoxCenter");
        return new JJStopGeoContext(distance, vanLocation, geoCenter, boundingBoxCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JJStopGeoContext)) {
            return false;
        }
        JJStopGeoContext jJStopGeoContext = (JJStopGeoContext) other;
        return Double.compare(this.distance, jJStopGeoContext.distance) == 0 && Intrinsics.areEqual(this.vanLocation, jJStopGeoContext.vanLocation) && Intrinsics.areEqual(this.geoCenter, jJStopGeoContext.geoCenter) && Intrinsics.areEqual(this.boundingBoxCenter, jJStopGeoContext.boundingBoxCenter);
    }

    public final LatLng getBoundingBoxCenter() {
        return this.boundingBoxCenter;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final LatLng getGeoCenter() {
        return this.geoCenter;
    }

    public final LatLng getVanLocation() {
        return this.vanLocation;
    }

    public int hashCode() {
        return this.boundingBoxCenter.hashCode() + ((this.geoCenter.hashCode() + ((this.vanLocation.hashCode() + (Double.hashCode(this.distance) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "JJStopGeoContext(distance=" + this.distance + ", vanLocation=" + this.vanLocation + ", geoCenter=" + this.geoCenter + ", boundingBoxCenter=" + this.boundingBoxCenter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
