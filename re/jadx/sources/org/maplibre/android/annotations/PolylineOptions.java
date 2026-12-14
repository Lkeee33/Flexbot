package org.maplibre.android.annotations;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class PolylineOptions implements Parcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new Parcelable.Creator<PolylineOptions>() { // from class: org.maplibre.android.annotations.PolylineOptions.1
        @Override // android.os.Parcelable.Creator
        public final PolylineOptions createFromParcel(@NonNull Parcel parcel) {
            PolylineOptions polylineOptions = new PolylineOptions();
            polylineOptions.polyline = new Polyline();
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, LatLng.class.getClassLoader());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                polylineOptions.polyline.addPoint((LatLng) it.next());
            }
            polylineOptions.polyline.setAlpha(parcel.readFloat());
            polylineOptions.polyline.setColor(parcel.readInt());
            polylineOptions.polyline.setWidth(parcel.readFloat());
            return polylineOptions;
        }

        @Override // android.os.Parcelable.Creator
        public final PolylineOptions[] newArray(int i2) {
            return new PolylineOptions[i2];
        }
    };
    public Polyline polyline = new Polyline();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        Polyline polyline = this.polyline;
        if (this == obj) {
            return true;
        }
        if (obj == null || PolylineOptions.class != obj.getClass()) {
            return false;
        }
        Polyline polyline2 = ((PolylineOptions) obj).polyline;
        if (Float.compare(polyline2.getAlpha(), polyline.getAlpha()) != 0 || polyline.getColor() != polyline2.getColor() || Float.compare(polyline2.getWidth(), polyline.getWidth()) != 0) {
            return false;
        }
        polyline.getPoints();
        return polyline.getPoints().equals(polyline2.getPoints());
    }

    public final int hashCode() {
        Polyline polyline = this.polyline;
        int color = (polyline.getColor() + (((polyline.getAlpha() != 0.0f ? Float.floatToIntBits(polyline.getAlpha()) : 0) + 31) * 31)) * 31;
        int iFloatToIntBits = polyline.getWidth() != 0.0f ? Float.floatToIntBits(polyline.getWidth()) : 0;
        polyline.getPoints();
        return polyline.getPoints().hashCode() + ((color + iFloatToIntBits) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Polyline polyline = this.polyline;
        parcel.writeList(polyline.getPoints());
        parcel.writeFloat(polyline.getAlpha());
        parcel.writeInt(polyline.getColor());
        parcel.writeFloat(polyline.getWidth());
    }
}
