package com.google.zxing.common;

import com.google.zxing.ResultPoint;

/* JADX INFO: loaded from: classes15.dex */
public class DetectorResult {
    public final BitMatrix bits;
    public final ResultPoint[] points;

    public DetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr) {
        this.bits = bitMatrix;
        this.points = resultPointArr;
    }
}
