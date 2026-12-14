package org.maplibre.android.geometry;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.geojson.Point;
import org.maplibre.geojson.constants.GeoJsonConstants;
import org.maplibre.turf.TurfMeasurement;

/* JADX INFO: compiled from: LatLng.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007R,\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00048\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\b\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lorg/maplibre/android/geometry/LatLng;", "Landroid/os/Parcelable;", "<init>", "()V", "", "latitude", "longitude", "(DD)V", "D", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "Companion", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LatLng implements Parcelable {
    public final double altitude;

    @Keep
    private double latitude;

    @Keep
    private double longitude;
    public static final Parcelable.Creator<LatLng> CREATOR = new Parcelable.Creator<LatLng>() { // from class: org.maplibre.android.geometry.LatLng$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public final LatLng createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final LatLng[] newArray(int i2) {
            return new LatLng[i2];
        }
    };

    public LatLng() {
        setLatitude(0.0d);
        setLongitude(0.0d);
    }

    @Keep
    public LatLng(double d2, double d3) {
        setLatitude(d2);
        setLongitude(d3);
    }

    public LatLng(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        double altitude = location.getAltitude();
        setLatitude(latitude);
        setLongitude(longitude);
        this.altitude = altitude;
    }

    public LatLng(Parcel in) {
        Intrinsics.checkNotNullParameter(in, "in");
        setLatitude(in.readDouble());
        setLongitude(in.readDouble());
        this.altitude = in.readDouble();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final double distanceTo(LatLng other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return TurfMeasurement.distance(Point.fromLngLat(this.longitude, this.latitude), Point.fromLngLat(other.longitude, other.latitude), "metres");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(LatLng.class, obj.getClass())) {
            LatLng latLng = (LatLng) obj;
            if (Double.compare(latLng.altitude, this.altitude) == 0 && Double.compare(latLng.latitude, this.latitude) == 0 && Double.compare(latLng.longitude, this.longitude) == 0) {
                return true;
            }
        }
        return false;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        int i2 = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.altitude);
        return (i2 * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public final void setLatitude(@FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("latitude must not be NaN");
        }
        if (Math.abs(d2) > 90.0d) {
            throw new IllegalArgumentException("latitude must be between -90 and 90");
        }
        this.latitude = d2;
    }

    public final void setLongitude(@FloatRange(from = -1.7976931348623157E308d, to = DoubleCompanionObject.MAX_VALUE) double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("longitude must not be NaN");
        }
        if (Double.isInfinite(d2)) {
            throw new IllegalArgumentException("longitude must not be infinite");
        }
        this.longitude = d2;
    }

    public final String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "LatLng [latitude=", ", longitude=");
        sbM.append(d3);
        return Geocode$$ExternalSyntheticOutline0.m(this.altitude, ", altitude=", "]", sbM);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeDouble(this.latitude);
        out.writeDouble(this.longitude);
        out.writeDouble(this.altitude);
    }
}
