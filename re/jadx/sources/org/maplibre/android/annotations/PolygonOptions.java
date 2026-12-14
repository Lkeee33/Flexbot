package org.maplibre.android.annotations;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class PolygonOptions implements Parcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new Parcelable.Creator<PolygonOptions>() { // from class: org.maplibre.android.annotations.PolygonOptions.1
        @Override // android.os.Parcelable.Creator
        public final PolygonOptions createFromParcel(@NonNull Parcel parcel) {
            PolygonOptions polygonOptions = new PolygonOptions();
            polygonOptions.polygon = new Polygon();
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, LatLng.class.getClassLoader());
            polygonOptions.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, LatLng.class.getClassLoader());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                polygonOptions.polygon.addHole((List) it.next());
            }
            polygonOptions.polygon.setAlpha(parcel.readFloat());
            polygonOptions.polygon.setFillColor(parcel.readInt());
            polygonOptions.polygon.setStrokeColor(parcel.readInt());
            return polygonOptions;
        }

        @Override // android.os.Parcelable.Creator
        public final PolygonOptions[] newArray(int i2) {
            return new PolygonOptions[i2];
        }
    };
    public Polygon polygon = new Polygon();

    @NonNull
    public final void addAll(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.polygon.addPoint((LatLng) it.next());
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        Polygon polygon = this.polygon;
        if (this == obj) {
            return true;
        }
        if (obj == null || PolygonOptions.class != obj.getClass()) {
            return false;
        }
        Polygon polygon2 = ((PolygonOptions) obj).polygon;
        if (Float.compare(polygon2.getAlpha(), polygon.getAlpha()) == 0 && polygon.getFillColor() == polygon2.getFillColor() && polygon.getStrokeColor() == polygon2.getStrokeColor() && polygon.getPoints().equals(polygon2.getPoints())) {
            return polygon.getHoles().equals(polygon2.getHoles());
        }
        return false;
    }

    public final int hashCode() {
        Polygon polygon = this.polygon;
        return polygon.getHoles().hashCode() + ((polygon.getPoints().hashCode() + ((polygon.getStrokeColor() + ((polygon.getFillColor() + (((polygon.getAlpha() != 0.0f ? Float.floatToIntBits(polygon.getAlpha()) : 0) + 31) * 31)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Polygon polygon = this.polygon;
        parcel.writeList(polygon.getPoints());
        parcel.writeList(polygon.getHoles());
        parcel.writeFloat(polygon.getAlpha());
        parcel.writeInt(polygon.getFillColor());
        parcel.writeInt(polygon.getStrokeColor());
    }
}
