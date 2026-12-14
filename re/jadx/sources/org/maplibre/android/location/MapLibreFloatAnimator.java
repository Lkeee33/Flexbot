package org.maplibre.android.location;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes21.dex */
public class MapLibreFloatAnimator extends MapLibreAnimator<Float> {
    @Override // org.maplibre.android.location.MapLibreAnimator
    @NonNull
    public final TypeEvaluator provideEvaluator() {
        return new FloatEvaluator();
    }
}
