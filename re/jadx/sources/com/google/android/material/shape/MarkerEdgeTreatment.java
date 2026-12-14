package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public final class MarkerEdgeTreatment extends EdgeTreatment {
    public final float radius;

    public MarkerEdgeTreatment(float f2) {
        this.radius = f2 - 0.001f;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public final void getEdgePath(float f2, float f3, float f4, @NonNull ShapePath shapePath) {
        double d2 = this.radius;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d2) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d2, 2.0d) - Math.pow(fSqrt, 2.0d));
        shapePath.reset(f3 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d2) - d2))) + fSqrt2, 270.0f, 0.0f);
        shapePath.lineTo(f3, (float) (-((Math.sqrt(2.0d) * d2) - d2)));
        shapePath.lineTo(f3 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d2) - d2))) + fSqrt2);
    }
}
