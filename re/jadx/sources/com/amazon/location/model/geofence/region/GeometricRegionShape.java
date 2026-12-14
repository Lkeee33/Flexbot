package com.amazon.location.model.geofence.region;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.location.model.Distance;
import com.amazon.location.model.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.location.model.geofence.MultiPolygon;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.honeywell.aidc.BarcodeReader;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.locationtech.jts.geom.Geometry;

/* JADX INFO: compiled from: GeometricRegionShape.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00122\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "Landroid/os/Parcelable;", "<init>", "()V", "toString", "", "getGeofenceStatus", "Lcom/amazon/location/model/geofence/region/GeometricRegionGeofenceStatus;", "location", "Lcom/amazon/location/model/Location;", "contains", "", "coordinate", "Lcom/amazon/location/model/geofence/LatLng;", "getBoundingBox", "", "Circle", Geometry.TYPENAME_POLYGON, "Companion", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Circle;", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Polygon;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GeometricRegionShape implements Parcelable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final double DEGREES_TO_RADIANS = 0.017453292519943295d;
    private static final double EARTH_RADIUS = 6378137.0d;
    private static final double RADIANS_TO_DEGREES = 57.29577951308232d;
    private static final double THREE_HALVES = 1.5d;

    /* JADX INFO: compiled from: GeometricRegionShape.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Circle;", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Lcom/amazon/location/model/geofence/LatLng;", "radius", "Lcom/amazon/location/model/Distance;", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/Distance;)V", "getCenter", "()Lcom/amazon/location/model/geofence/LatLng;", "getRadius", "()Lcom/amazon/location/model/Distance;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Circle extends GeometricRegionShape {
        public static final Parcelable.Creator<Circle> CREATOR = new Creator();
        private final LatLng center;
        private final Distance radius;

        /* JADX INFO: compiled from: GeometricRegionShape.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Circle> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Circle createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Circle(LatLng.CREATOR.createFromParcel(parcel), Distance.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Circle[] newArray(int i2) {
                return new Circle[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Circle(LatLng center, Distance radius) {
            super(null);
            Intrinsics.checkNotNullParameter(center, "center");
            Intrinsics.checkNotNullParameter(radius, "radius");
            this.center = center;
            this.radius = radius;
        }

        public static /* synthetic */ Circle copy$default(Circle circle, LatLng latLng, Distance distance, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = circle.center;
            }
            if ((i2 & 2) != 0) {
                distance = circle.radius;
            }
            return circle.copy(latLng, distance);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getCenter() {
            return this.center;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Distance getRadius() {
            return this.radius;
        }

        public final Circle copy(LatLng center, Distance radius) {
            Intrinsics.checkNotNullParameter(center, "center");
            Intrinsics.checkNotNullParameter(radius, "radius");
            return new Circle(center, radius);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Circle)) {
                return false;
            }
            Circle circle = (Circle) other;
            return Intrinsics.areEqual(this.center, circle.center) && Intrinsics.areEqual(this.radius, circle.radius);
        }

        public final LatLng getCenter() {
            return this.center;
        }

        public final Distance getRadius() {
            return this.radius;
        }

        public int hashCode() {
            return this.radius.hashCode() + (this.center.hashCode() * 31);
        }

        @Override // com.amazon.location.model.geofence.region.GeometricRegionShape
        public String toString() {
            return "Circle(center=" + this.center + ", radius=" + this.radius + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.center.writeToParcel(dest, flags);
            this.radius.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: GeometricRegionShape.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Companion;", "", "<init>", "()V", "EARTH_RADIUS", "", "DEGREES_TO_RADIANS", "RADIANS_TO_DEGREES", "THREE_HALVES", "getCompassPoint", "Lcom/amazon/location/model/geofence/LatLng;", "angularDist", "centerLatRadians", "centerLongRadians", "bearing", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LatLng getCompassPoint(double angularDist, double centerLatRadians, double centerLongRadians, double bearing) {
            double dAsin = Math.asin((Math.cos(bearing) * Math.sin(angularDist) * Math.cos(centerLatRadians)) + (Math.cos(angularDist) * Math.sin(centerLatRadians)));
            return new LatLng(dAsin * GeometricRegionShape.RADIANS_TO_DEGREES, (Math.atan2(Math.cos(centerLatRadians) * Math.sin(angularDist) * Math.sin(bearing), Math.cos(angularDist) - (Math.sin(dAsin) * Math.sin(centerLatRadians))) + centerLongRadians) * GeometricRegionShape.RADIANS_TO_DEGREES);
        }
    }

    /* JADX INFO: compiled from: GeometricRegionShape.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Polygon;", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "geocode", "Lcom/amazon/location/model/geofence/LatLng;", "multiPolygon", "Lcom/amazon/location/model/geofence/MultiPolygon;", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/MultiPolygon;)V", "getGeocode", "()Lcom/amazon/location/model/geofence/LatLng;", "getMultiPolygon", "()Lcom/amazon/location/model/geofence/MultiPolygon;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Polygon extends GeometricRegionShape {
        public static final Parcelable.Creator<Polygon> CREATOR = new Creator();
        private final LatLng geocode;
        private final MultiPolygon multiPolygon;

        /* JADX INFO: compiled from: GeometricRegionShape.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Polygon> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Polygon createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Polygon(LatLng.CREATOR.createFromParcel(parcel), MultiPolygon.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Polygon[] newArray(int i2) {
                return new Polygon[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Polygon(LatLng geocode, MultiPolygon multiPolygon) {
            super(null);
            Intrinsics.checkNotNullParameter(geocode, "geocode");
            Intrinsics.checkNotNullParameter(multiPolygon, "multiPolygon");
            this.geocode = geocode;
            this.multiPolygon = multiPolygon;
        }

        public static /* synthetic */ Polygon copy$default(Polygon polygon, LatLng latLng, MultiPolygon multiPolygon, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = polygon.geocode;
            }
            if ((i2 & 2) != 0) {
                multiPolygon = polygon.multiPolygon;
            }
            return polygon.copy(latLng, multiPolygon);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getGeocode() {
            return this.geocode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MultiPolygon getMultiPolygon() {
            return this.multiPolygon;
        }

        public final Polygon copy(LatLng geocode, MultiPolygon multiPolygon) {
            Intrinsics.checkNotNullParameter(geocode, "geocode");
            Intrinsics.checkNotNullParameter(multiPolygon, "multiPolygon");
            return new Polygon(geocode, multiPolygon);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Polygon)) {
                return false;
            }
            Polygon polygon = (Polygon) other;
            return Intrinsics.areEqual(this.geocode, polygon.geocode) && Intrinsics.areEqual(this.multiPolygon, polygon.multiPolygon);
        }

        public final LatLng getGeocode() {
            return this.geocode;
        }

        public final MultiPolygon getMultiPolygon() {
            return this.multiPolygon;
        }

        public int hashCode() {
            return this.multiPolygon.hashCode() + (this.geocode.hashCode() * 31);
        }

        @Override // com.amazon.location.model.geofence.region.GeometricRegionShape
        public String toString() {
            return "Polygon(geocode=" + this.geocode + ", multiPolygon=" + this.multiPolygon + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.geocode.writeToParcel(dest, flags);
            this.multiPolygon.writeToParcel(dest, flags);
        }
    }

    private GeometricRegionShape() {
    }

    public /* synthetic */ GeometricRegionShape(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean contains(LatLng coordinate) {
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        if (this instanceof Circle) {
            Circle circle = (Circle) this;
            return circle.getCenter().distanceTo(coordinate).getDistanceInMeters() <= circle.getRadius().getDistanceInMeters();
        }
        if (this instanceof Polygon) {
            return ((Polygon) this).getMultiPolygon().isInside(coordinate);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<LatLng> getBoundingBox() {
        if (!(this instanceof Circle)) {
            if (this instanceof Polygon) {
                return ((Polygon) this).getMultiPolygon().getBoundingBox();
            }
            throw new NoWhenBranchMatchedException();
        }
        Circle circle = (Circle) this;
        double distanceInMeters = circle.getRadius().getDistanceInMeters() / EARTH_RADIUS;
        double latitude = circle.getCenter().getLatitude() * DEGREES_TO_RADIANS;
        double longitude = circle.getCenter().getLongitude() * DEGREES_TO_RADIANS;
        Companion companion = INSTANCE;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new LatLng[]{companion.getCompassPoint(distanceInMeters, latitude, longitude, 0.0d), companion.getCompassPoint(distanceInMeters, latitude, longitude, 1.5707963267948966d), companion.getCompassPoint(distanceInMeters, latitude, longitude, 3.141592653589793d), companion.getCompassPoint(distanceInMeters, latitude, longitude, 4.71238898038469d)});
    }

    public final GeometricRegionGeofenceStatus getGeofenceStatus(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return GeometricRegionGeofenceStatus.INSTANCE.create(this, location);
    }

    public String toString() {
        if (this instanceof Circle) {
            return "CIRCLE";
        }
        if (this instanceof Polygon) {
            return "POLYGON";
        }
        throw new NoWhenBranchMatchedException();
    }
}
