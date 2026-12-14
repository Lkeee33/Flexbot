package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public class CutCornerTreatment extends CornerTreatment {
    public final float size = -1.0f;

    @Override // com.google.android.material.shape.CornerTreatment
    public final void getCornerPath(@NonNull ShapePath shapePath, float f2, float f3) {
        float f4 = f3 * f2;
        shapePath.reset(0.0f, f4, 180.0f, 90.0f);
        double d2 = f4;
        shapePath.lineTo((float) (Math.sin(Math.toRadians(90.0f)) * d2), (float) (Math.sin(Math.toRadians(0.0f)) * d2));
    }
}
