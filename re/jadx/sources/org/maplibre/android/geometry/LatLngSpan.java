package org.maplibre.android.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LatLngSpan.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lorg/maplibre/android/geometry/LatLngSpan;", "Landroid/os/Parcelable;", "Companion", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LatLngSpan implements Parcelable {
    public double latitudeSpan;
    public double longitudeSpan;
    public static final Parcelable.Creator<LatLngSpan> CREATOR = new Parcelable.Creator<LatLngSpan>() { // from class: org.maplibre.android.geometry.LatLngSpan$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public final LatLngSpan createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LatLngSpan latLngSpan = new LatLngSpan();
            latLngSpan.latitudeSpan = parcel.readDouble();
            latLngSpan.longitudeSpan = parcel.readDouble();
            return latLngSpan;
        }

        @Override // android.os.Parcelable.Creator
        public final LatLngSpan[] newArray(int i2) {
            return new LatLngSpan[i2];
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLngSpan) {
            LatLngSpan latLngSpan = (LatLngSpan) obj;
            if (this.longitudeSpan == latLngSpan.longitudeSpan && this.latitudeSpan == latLngSpan.latitudeSpan) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitudeSpan);
        int i2 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitudeSpan);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeDouble(this.latitudeSpan);
        out.writeDouble(this.longitudeSpan);
    }
}
