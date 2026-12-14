package org.maplibre.android.location;

import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
public class LatLngEvaluator implements TypeEvaluator<LatLng> {
    public final LatLng latLng = new LatLng();

    @Override // android.animation.TypeEvaluator
    @NonNull
    public final LatLng evaluate(float f2, @NonNull LatLng latLng, @NonNull LatLng latLng2) {
        LatLng latLng3 = latLng;
        LatLng latLng4 = latLng2;
        double latitude = latLng3.getLatitude();
        double latitude2 = latLng4.getLatitude() - latLng3.getLatitude();
        double d2 = f2;
        LatLng latLng5 = this.latLng;
        latLng5.setLatitude((latitude2 * d2) + latitude);
        latLng5.setLongitude(((latLng4.getLongitude() - latLng3.getLongitude()) * d2) + latLng3.getLongitude());
        return latLng5;
    }
}
