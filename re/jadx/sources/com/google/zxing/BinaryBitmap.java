package com.google.zxing;

import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;

/* JADX INFO: loaded from: classes15.dex */
public final class BinaryBitmap {
    public final HybridBinarizer binarizer;
    public BitMatrix matrix;

    public BinaryBitmap(HybridBinarizer hybridBinarizer) {
        this.binarizer = hybridBinarizer;
    }

    public final BitMatrix getBlackMatrix() throws NotFoundException {
        if (this.matrix == null) {
            this.matrix = this.binarizer.getBlackMatrix();
        }
        return this.matrix;
    }

    public final String toString() {
        try {
            return getBlackMatrix().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
