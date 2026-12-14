package com.google.zxing.aztec;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;

/* JADX INFO: loaded from: classes15.dex */
public final class AztecDetectorResult extends DetectorResult {
    public final boolean compact;
    public final int nbDatablocks;
    public final int nbLayers;

    public AztecDetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z2, int i2, int i3) {
        super(bitMatrix, resultPointArr);
        this.compact = z2;
        this.nbDatablocks = i2;
        this.nbLayers = i3;
    }
}
