package org.maplibre.android.location;

import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
public final class MapLibreLatLngAnimator extends MapLibreAnimator<LatLng> {
    @Override // org.maplibre.android.location.MapLibreAnimator
    @NonNull
    public final TypeEvaluator provideEvaluator() {
        return new LatLngEvaluator();
    }
}
