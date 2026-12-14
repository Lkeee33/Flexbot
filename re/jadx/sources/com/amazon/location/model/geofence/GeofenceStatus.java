package com.amazon.location.model.geofence;

import com.amazon.location.annotations.internal.GeospatialInternalAPI;
import com.amazon.location.interfaces.geofence.GeofenceState;
import com.amazon.location.model.Distance;
import com.amazon.location.model.geofence.region.GeometricRegionGeofenceStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J<\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatus;", "", "distanceToBoundary", "Lcom/amazon/location/model/Distance;", "distanceToGeocode", "geofenceStatusDescriptor", "Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;", "horizontalAccuracy", "", "<init>", "(Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;Ljava/lang/Float;)V", "getDistanceToBoundary", "()Lcom/amazon/location/model/Distance;", "getDistanceToGeocode", "getGeofenceStatusDescriptor", "()Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;", "getHorizontalAccuracy", "()Ljava/lang/Float;", "Ljava/lang/Float;", "isInside", "", "()Z", "isOutside", "isAmbiguous", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/Distance;Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;Ljava/lang/Float;)Lcom/amazon/location/model/geofence/GeofenceStatus;", "equals", "other", "hashCode", "", "toString", "", "Companion", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Distance distanceToBoundary;
    private final Distance distanceToGeocode;
    private final GeofenceStatusDescriptor geofenceStatusDescriptor;
    private final Float horizontalAccuracy;

    /* JADX INFO: compiled from: GeofenceStatus.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatus$Companion;", "", "<init>", "()V", "fromGeofenceState", "Lcom/amazon/location/model/geofence/GeofenceStatus;", "geofenceState", "Lcom/amazon/location/interfaces/geofence/GeofenceState;", "from", "geometricStatus", "Lcom/amazon/location/model/geofence/region/GeometricRegionGeofenceStatus;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @GeospatialInternalAPI
        public final GeofenceStatus from(GeometricRegionGeofenceStatus geometricStatus) {
            Intrinsics.checkNotNullParameter(geometricStatus, "geometricStatus");
            Distance distanceToBoundary = geometricStatus.getDistanceToBoundary();
            Distance distanceToGeocode = geometricStatus.getDistanceToGeocode();
            GeofenceStatusDescriptor statusDescriptor = geometricStatus.getStatusDescriptor();
            Distance horizontalAccuracy = geometricStatus.getLocation().getHorizontalAccuracy();
            return new GeofenceStatus(distanceToBoundary, distanceToGeocode, statusDescriptor, horizontalAccuracy != null ? Float.valueOf((float) horizontalAccuracy.getDistanceInMeters()) : null);
        }

        public final GeofenceStatus fromGeofenceState(GeofenceState geofenceState) {
            Intrinsics.checkNotNullParameter(geofenceState, "geofenceState");
            Distance distanceToBoundary = geofenceState.getDistanceToBoundary();
            Distance distanceToGeocode = geofenceState.getDistanceToGeocode();
            GeofenceStatusDescriptor geofenceStatusDescriptor = geofenceState.getGeofenceStatusDescriptor();
            if (geofenceStatusDescriptor == null) {
                geofenceStatusDescriptor = GeofenceStatusDescriptor.OUTSIDE;
            }
            return new GeofenceStatus(distanceToBoundary, distanceToGeocode, geofenceStatusDescriptor, geofenceState.getLocationAccuracy());
        }
    }

    public GeofenceStatus(Distance distance, Distance distance2, GeofenceStatusDescriptor geofenceStatusDescriptor, Float f2) {
        Intrinsics.checkNotNullParameter(geofenceStatusDescriptor, "geofenceStatusDescriptor");
        this.distanceToBoundary = distance;
        this.distanceToGeocode = distance2;
        this.geofenceStatusDescriptor = geofenceStatusDescriptor;
        this.horizontalAccuracy = f2;
    }

    public static /* synthetic */ GeofenceStatus copy$default(GeofenceStatus geofenceStatus, Distance distance, Distance distance2, GeofenceStatusDescriptor geofenceStatusDescriptor, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            distance = geofenceStatus.distanceToBoundary;
        }
        if ((i2 & 2) != 0) {
            distance2 = geofenceStatus.distanceToGeocode;
        }
        if ((i2 & 4) != 0) {
            geofenceStatusDescriptor = geofenceStatus.geofenceStatusDescriptor;
        }
        if ((i2 & 8) != 0) {
            f2 = geofenceStatus.horizontalAccuracy;
        }
        return geofenceStatus.copy(distance, distance2, geofenceStatusDescriptor, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Distance getDistanceToBoundary() {
        return this.distanceToBoundary;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Distance getDistanceToGeocode() {
        return this.distanceToGeocode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeofenceStatusDescriptor getGeofenceStatusDescriptor() {
        return this.geofenceStatusDescriptor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public final GeofenceStatus copy(Distance distanceToBoundary, Distance distanceToGeocode, GeofenceStatusDescriptor geofenceStatusDescriptor, Float horizontalAccuracy) {
        Intrinsics.checkNotNullParameter(geofenceStatusDescriptor, "geofenceStatusDescriptor");
        return new GeofenceStatus(distanceToBoundary, distanceToGeocode, geofenceStatusDescriptor, horizontalAccuracy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceStatus)) {
            return false;
        }
        GeofenceStatus geofenceStatus = (GeofenceStatus) other;
        return Intrinsics.areEqual(this.distanceToBoundary, geofenceStatus.distanceToBoundary) && Intrinsics.areEqual(this.distanceToGeocode, geofenceStatus.distanceToGeocode) && this.geofenceStatusDescriptor == geofenceStatus.geofenceStatusDescriptor && Intrinsics.areEqual((Object) this.horizontalAccuracy, (Object) geofenceStatus.horizontalAccuracy);
    }

    public final Distance getDistanceToBoundary() {
        return this.distanceToBoundary;
    }

    public final Distance getDistanceToGeocode() {
        return this.distanceToGeocode;
    }

    public final GeofenceStatusDescriptor getGeofenceStatusDescriptor() {
        return this.geofenceStatusDescriptor;
    }

    public final Float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public int hashCode() {
        Distance distance = this.distanceToBoundary;
        int iHashCode = (distance == null ? 0 : distance.hashCode()) * 31;
        Distance distance2 = this.distanceToGeocode;
        int iHashCode2 = (this.geofenceStatusDescriptor.hashCode() + ((iHashCode + (distance2 == null ? 0 : distance2.hashCode())) * 31)) * 31;
        Float f2 = this.horizontalAccuracy;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final boolean isAmbiguous() {
        return this.geofenceStatusDescriptor == GeofenceStatusDescriptor.AMBIGUOUS;
    }

    public final boolean isInside() {
        return this.geofenceStatusDescriptor == GeofenceStatusDescriptor.INSIDE;
    }

    public final boolean isOutside() {
        return this.geofenceStatusDescriptor != GeofenceStatusDescriptor.INSIDE;
    }

    public String toString() {
        return "GeofenceStatus(distanceToBoundary=" + this.distanceToBoundary + ", distanceToGeocode=" + this.distanceToGeocode + ", geofenceStatusDescriptor=" + this.geofenceStatusDescriptor + ", horizontalAccuracy=" + this.horizontalAccuracy + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
