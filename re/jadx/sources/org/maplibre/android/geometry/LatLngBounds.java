package org.maplibre.android.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.honeywell.aidc.BarcodeReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.exceptions.InvalidLatLngBoundsException;
import org.maplibre.android.utils.ExtensionsKt;
import org.maplibre.geojson.constants.GeoJsonConstants;

/* JADX INFO: compiled from: LatLngBounds.kt */
/* JADX INFO: loaded from: classes21.dex */
@Keep
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002FGB)\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\u0003J\b\u0010%\u001a\u00020&H\u0016J\u0011\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0(¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\nJ\u0013\u0010,\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0002J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020\u0003H\u0002J\u0010\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u0003H\u0002J\u0011\u00103\u001a\u00020#2\u0006\u0010+\u001a\u00020\nH\u0086\u0002J\u0011\u00103\u001a\u00020#2\u0006\u0010-\u001a\u00020\u0000H\u0086\u0002J\u000e\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0000J&\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0003J(\u0010:\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0003H\u0002J\u0010\u0010;\u001a\u0004\u0018\u00010\u00002\u0006\u0010<\u001a\u00020\u0000J&\u0010;\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0003J*\u0010=\u001a\u0004\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0003H\u0002J\b\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020?H\u0016J\u0018\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020?H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR\u0011\u0010\u0017\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\fR\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u0006H"}, d2 = {"Lorg/maplibre/android/geometry/LatLngBounds;", "Landroid/os/Parcelable;", "latitudeNorth", "", "longitudeEast", "latitudeSouth", "longitudeWest", "<init>", "(DDDD)V", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Lorg/maplibre/android/geometry/LatLng;", "getCenter", "()Lorg/maplibre/android/geometry/LatLng;", "getLatNorth", "getLatSouth", "getLonEast", "getLonWest", "southWest", "getSouthWest", "northEast", "getNorthEast", "southEast", "getSouthEast", "northWest", "getNorthWest", "span", "Lorg/maplibre/android/geometry/LatLngSpan;", "getSpan", "()Lorg/maplibre/android/geometry/LatLngSpan;", "latitudeSpan", "getLatitudeSpan", "()D", "longitudeSpan", "getLongitudeSpan", "isEmptySpan", "", "()Z", "toString", "", "toLatLngs", "", "()[Lorg/maplibre/android/geometry/LatLng;", "include", "latLng", "equals", "other", "", "containsLatitude", "latitude", "containsLongitude", "longitude", "contains", "union", "bounds", "northLat", "eastLon", "southLat", "westLon", "unionNoParamCheck", "intersect", "box", "intersectNoParamCheck", "hashCode", "", "describeContents", "writeToParcel", "", "out", "Landroid/os/Parcel;", "flags", "Builder", "Companion", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LatLngBounds implements Parcelable {

    @Keep
    public final double latitudeNorth;

    @Keep
    public final double latitudeSouth;

    @Keep
    public final double longitudeEast;

    @Keep
    public final double longitudeWest;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new Parcelable.Creator<LatLngBounds>() { // from class: org.maplibre.android.geometry.LatLngBounds$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public final LatLngBounds createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return LatLngBounds.Companion.access$readFromParcel(LatLngBounds.INSTANCE, parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final LatLngBounds[] newArray(int i2) {
            return new LatLngBounds[i2];
        }
    };

    /* JADX INFO: compiled from: LatLngBounds.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/maplibre/android/geometry/LatLngBounds$Builder;", "", "<init>", "()V", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public final ArrayList latLngList = new ArrayList();

        public final LatLngBounds build() {
            ArrayList<LatLng> latLngs = this.latLngList;
            if (latLngs.size() < 2) {
                throw new InvalidLatLngBoundsException(Transition$$ExternalSyntheticLambda2.m(latLngs.size(), "Cannot create a LatLngBounds from ", " items"));
            }
            LatLngBounds.INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(latLngs, "latLngs");
            double dMin = Double.MAX_VALUE;
            double dMin2 = 90.0d;
            double dMax = -90.0d;
            double dMax2 = -1.7976931348623157E308d;
            for (LatLng latLng : latLngs) {
                double latitude = latLng.getLatitude();
                double longitude = latLng.getLongitude();
                dMin2 = Math.min(dMin2, latitude);
                dMin = Math.min(dMin, longitude);
                dMax = Math.max(dMax, latitude);
                dMax2 = Math.max(dMax2, longitude);
            }
            return new LatLngBounds(dMax, dMax2, dMin2, dMin);
        }

        public final void include(LatLng latLng) {
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            this.latLngList.add(latLng);
        }

        public final void includes(List latLngs) {
            Intrinsics.checkNotNullParameter(latLngs, "latLngs");
            this.latLngList.addAll(latLngs);
        }
    }

    /* JADX INFO: compiled from: LatLngBounds.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lorg/maplibre/android/geometry/LatLngBounds$Companion;", "", "<init>", "()V", "Landroid/os/Parcelable$Creator;", "Lorg/maplibre/android/geometry/LatLngBounds;", "CREATOR", "Landroid/os/Parcelable$Creator;", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final /* synthetic */ void access$checkParams(Companion companion, double d2, double d3, double d4, double d5) {
            companion.getClass();
            checkParams(d2, d3, d4, d5);
        }

        public static final LatLngBounds access$readFromParcel(Companion companion, Parcel parcel) {
            companion.getClass();
            return new LatLngBounds(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
        }

        public static void checkParams(@FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d2, double d3, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d4, double d5) {
            DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
            if (ExtensionsKt.isNaN(doubleCompanionObject, d2) || ExtensionsKt.isNaN(doubleCompanionObject, d4)) {
                throw new IllegalArgumentException("latitude must not be NaN");
            }
            if (ExtensionsKt.isNaN(doubleCompanionObject, d3) || ExtensionsKt.isNaN(doubleCompanionObject, d5)) {
                throw new IllegalArgumentException("longitude must not be NaN");
            }
            if (ExtensionsKt.isInfinite(doubleCompanionObject, d3) || ExtensionsKt.isInfinite(doubleCompanionObject, d5)) {
                throw new IllegalArgumentException("longitude must not be infinite");
            }
            if (d2 > 90.0d || d2 < -90.0d || d4 > 90.0d || d4 < -90.0d) {
                throw new IllegalArgumentException("latitude must be between -90 and 90");
            }
            if (d2 < d4) {
                throw new IllegalArgumentException("latNorth cannot be less than latSouth");
            }
            if (d3 < d5) {
                throw new IllegalArgumentException("lonEast cannot be less than lonWest");
            }
        }

        @JvmStatic
        public static LatLngBounds from(@FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d2, double d3, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d4, double d5) {
            checkParams(d2, d3, d4, d5);
            return new LatLngBounds(d2, d3, d4, d5);
        }

        public static double lat_(int i2, int i3) {
            double dPow = 3.141592653589793d - ((((double) i3) * 6.283185307179586d) / Math.pow(2.0d, i2));
            return Math.toDegrees(Math.atan((Math.exp(dPow) - Math.exp(-dPow)) * 0.5d));
        }
    }

    @Keep
    public LatLngBounds(double d2, double d3, double d4, double d5) {
        this.latitudeNorth = d2;
        this.longitudeEast = d3;
        this.latitudeSouth = d4;
        this.longitudeWest = d5;
    }

    private final boolean containsLatitude(double latitude) {
        return latitude <= this.latitudeNorth && latitude >= this.latitudeSouth;
    }

    private final boolean containsLongitude(double longitude) {
        return longitude <= this.longitudeEast && longitude >= this.longitudeWest;
    }

    @JvmStatic
    public static final LatLngBounds from(@FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d2, double d3, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d4, double d5) {
        INSTANCE.getClass();
        return Companion.from(d2, d3, d4, d5);
    }

    @JvmStatic
    public static final LatLngBounds from(int i2, int i3, int i4) {
        INSTANCE.getClass();
        double d2 = i2;
        return new LatLngBounds(Companion.lat_(i2, i4), ((((double) (i3 + 1)) / Math.pow(2.0d, d2)) * 360.0d) - 180.0d, Companion.lat_(i2, i4 + 1), ((((double) i3) / Math.pow(2.0d, d2)) * 360.0d) - 180.0d);
    }

    private final LatLngBounds intersectNoParamCheck(double northLat, double eastLon, double southLat, double westLon) {
        double dMax = Math.max(this.longitudeWest, westLon);
        double dMin = Math.min(this.longitudeEast, eastLon);
        if (dMin < dMax) {
            return null;
        }
        double dMax2 = Math.max(this.latitudeSouth, southLat);
        double dMin2 = Math.min(this.latitudeNorth, northLat);
        if (dMin2 >= dMax2) {
            return new LatLngBounds(dMin2, dMin, dMax2, dMax);
        }
        return null;
    }

    private final LatLngBounds unionNoParamCheck(double northLat, double eastLon, double southLat, double westLon) {
        double d2 = this.latitudeNorth;
        if (d2 >= northLat) {
            northLat = d2;
        }
        double d3 = this.longitudeEast;
        if (d3 >= eastLon) {
            eastLon = d3;
        }
        double d4 = this.latitudeSouth;
        if (d4 <= southLat) {
            southLat = d4;
        }
        double d5 = this.longitudeWest;
        if (d5 <= westLon) {
            westLon = d5;
        }
        return new LatLngBounds(northLat, eastLon, southLat, westLon);
    }

    @JvmStatic
    public static final LatLngBounds world() {
        INSTANCE.getClass();
        return Companion.from(90.0d, 180.0d, -90.0d, -180.0d);
    }

    public final boolean contains(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        return containsLatitude(latLng.getLatitude()) && containsLongitude(latLng.getLongitude());
    }

    public final boolean contains(LatLngBounds other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return contains(other.getNorthEast()) && contains(other.getSouthWest());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof LatLngBounds) {
            LatLngBounds latLngBounds = (LatLngBounds) other;
            if (this.latitudeNorth == latLngBounds.latitudeNorth && this.latitudeSouth == latLngBounds.latitudeSouth && this.longitudeEast == latLngBounds.longitudeEast && this.longitudeWest == latLngBounds.longitudeWest) {
                return true;
            }
        }
        return false;
    }

    public final LatLng getCenter() {
        return new LatLng((this.latitudeNorth + this.latitudeSouth) / 2.0d, (this.longitudeEast + this.longitudeWest) / 2.0d);
    }

    /* JADX INFO: renamed from: getLatNorth, reason: from getter */
    public final double getLatitudeNorth() {
        return this.latitudeNorth;
    }

    /* JADX INFO: renamed from: getLatSouth, reason: from getter */
    public final double getLatitudeSouth() {
        return this.latitudeSouth;
    }

    public final double getLatitudeSpan() {
        return Math.abs(this.latitudeNorth - this.latitudeSouth);
    }

    /* JADX INFO: renamed from: getLonEast, reason: from getter */
    public final double getLongitudeEast() {
        return this.longitudeEast;
    }

    /* JADX INFO: renamed from: getLonWest, reason: from getter */
    public final double getLongitudeWest() {
        return this.longitudeWest;
    }

    public final double getLongitudeSpan() {
        return Math.abs(this.longitudeEast - this.longitudeWest);
    }

    public final LatLng getNorthEast() {
        return new LatLng(this.latitudeNorth, this.longitudeEast);
    }

    public final LatLng getNorthWest() {
        return new LatLng(this.latitudeNorth, this.longitudeWest);
    }

    public final LatLng getSouthEast() {
        return new LatLng(this.latitudeSouth, this.longitudeEast);
    }

    public final LatLng getSouthWest() {
        return new LatLng(this.latitudeSouth, this.longitudeWest);
    }

    public final LatLngSpan getSpan() {
        double latitudeSpan = getLatitudeSpan();
        double longitudeSpan = getLongitudeSpan();
        LatLngSpan latLngSpan = new LatLngSpan();
        latLngSpan.latitudeSpan = latitudeSpan;
        latLngSpan.longitudeSpan = longitudeSpan;
        return latLngSpan;
    }

    public int hashCode() {
        double d2 = 90;
        double d3 = ((this.latitudeSouth + d2) * ((double) 1000)) + this.latitudeNorth + d2;
        double d4 = 180;
        return (int) (((this.longitudeWest + d4) * ((double) 1000000000)) + ((this.longitudeEast + d4) * ((double) 1000000)) + d3);
    }

    public final LatLngBounds include(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Builder builder = new Builder();
        builder.include(getNorthEast());
        builder.include(getSouthWest());
        builder.include(latLng);
        return builder.build();
    }

    public final LatLngBounds intersect(double northLat, double eastLon, double southLat, double westLon) {
        Companion.access$checkParams(INSTANCE, northLat, eastLon, southLat, westLon);
        LatLngBounds latLngBoundsIntersectNoParamCheck = intersectNoParamCheck(northLat, eastLon, southLat, westLon);
        Intrinsics.checkNotNull(latLngBoundsIntersectNoParamCheck);
        return latLngBoundsIntersectNoParamCheck;
    }

    public final LatLngBounds intersect(LatLngBounds box) {
        Intrinsics.checkNotNullParameter(box, "box");
        return intersectNoParamCheck(box.latitudeNorth, box.longitudeEast, box.latitudeSouth, box.longitudeWest);
    }

    public final boolean isEmptySpan() {
        return getLongitudeSpan() == 0.0d || getLatitudeSpan() == 0.0d;
    }

    public final LatLng[] toLatLngs() {
        return new LatLng[]{getNorthEast(), getSouthWest()};
    }

    public String toString() {
        double d2 = this.latitudeNorth;
        double d3 = this.longitudeEast;
        double d4 = this.latitudeSouth;
        double d5 = this.longitudeWest;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "N:", "; E:");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, "; S:", "; W:", sbM);
        sbM.append(d5);
        return sbM.toString();
    }

    public final LatLngBounds union(double northLat, double eastLon, double southLat, double westLon) {
        Companion.access$checkParams(INSTANCE, northLat, eastLon, southLat, westLon);
        return unionNoParamCheck(northLat, eastLon, southLat, westLon);
    }

    public final LatLngBounds union(LatLngBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return unionNoParamCheck(bounds.latitudeNorth, bounds.longitudeEast, bounds.latitudeSouth, bounds.longitudeWest);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeDouble(this.latitudeNorth);
        out.writeDouble(this.longitudeEast);
        out.writeDouble(this.latitudeSouth);
        out.writeDouble(this.longitudeWest);
    }
}
