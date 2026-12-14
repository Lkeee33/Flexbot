package com.google.android.gms.vision.face;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class Face {
    public static final float UNCOMPUTED_PROBABILITY = -1.0f;
    public final int id;
    public final float zzcc;
    public final List<Landmark> zzce;
    public final List<Contour> zzcf;
    public final float zzcg;
    public final float zzch;
    public final float zzci;

    public Face(int i2, float f2, Landmark[] landmarkArr, Contour[] contourArr, float f3, float f4, float f5) {
        this.id = i2;
        this.zzcc = f2;
        this.zzce = Arrays.asList(landmarkArr);
        this.zzcf = Arrays.asList(contourArr);
        if (f3 < 0.0f || f3 > 1.0f) {
            this.zzcg = -1.0f;
        } else {
            this.zzcg = f3;
        }
        if (f4 < 0.0f || f4 > 1.0f) {
            this.zzch = -1.0f;
        } else {
            this.zzch = f4;
        }
        if (f5 < 0.0f || f5 > 1.0f) {
            this.zzci = -1.0f;
        } else {
            this.zzci = f5;
        }
    }
}
