package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public final class OffsetEdgeTreatment extends EdgeTreatment {
    public final float offset;
    public final MarkerEdgeTreatment other;

    public OffsetEdgeTreatment(@NonNull MarkerEdgeTreatment markerEdgeTreatment, float f2) {
        this.other = markerEdgeTreatment;
        this.offset = f2;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public final boolean forceIntersection() {
        this.other.getClass();
        return true;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public final void getEdgePath(float f2, float f3, float f4, @NonNull ShapePath shapePath) {
        this.other.getEdgePath(f2, f3 - this.offset, f4, shapePath);
    }
}
