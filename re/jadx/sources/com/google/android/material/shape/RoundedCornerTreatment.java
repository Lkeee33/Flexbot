package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public class RoundedCornerTreatment extends CornerTreatment {
    public final float radius = -1.0f;

    @Override // com.google.android.material.shape.CornerTreatment
    public final void getCornerPath(@NonNull ShapePath shapePath, float f2, float f3) {
        float f4 = f3 * f2;
        shapePath.reset(0.0f, f4, 180.0f, 90.0f);
        float f5 = f4 * 2.0f;
        shapePath.addArc(0.0f, 0.0f, f5, f5, 180.0f, 90.0f);
    }
}
