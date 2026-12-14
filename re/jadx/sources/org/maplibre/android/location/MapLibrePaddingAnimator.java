package org.maplibre.android.location;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: MapLibrePaddingAnimator.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MapLibrePaddingAnimator extends MapLibreAnimator<double[]> {
    @Override // org.maplibre.android.location.MapLibreAnimator
    public final TypeEvaluator<double[]> provideEvaluator() {
        return new PaddingEvaluator();
    }
}
