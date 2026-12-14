package com.google.zxing.pdf417.encoder;

import a.a$$ExternalSyntheticOutline0;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes15.dex */
public final class BarcodeMatrix {
    public int currentRow;
    public final int height;
    public final BarcodeRow[] matrix;
    public final int width;

    public BarcodeMatrix(int i2, int i3) {
        this.matrix = new BarcodeRow[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            this.matrix[i4] = new BarcodeRow(a$$ExternalSyntheticOutline0.m$1(i3, 4, 17, 1));
        }
        this.width = i3 * 17;
        this.height = i2;
        this.currentRow = -1;
    }

    public final BarcodeRow getCurrentRow() {
        return this.matrix[this.currentRow];
    }

    public final byte[][] getScaledMatrix(int i2, int i3) {
        int i4 = this.height;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i4 * i3, this.width * i2);
        int i5 = i4 * i3;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = (i5 - i6) - 1;
            byte[] bArr2 = this.matrix[i6 / i3].row;
            int length = bArr2.length * i2;
            byte[] bArr3 = new byte[length];
            for (int i8 = 0; i8 < length; i8++) {
                bArr3[i8] = bArr2[i8 / i2];
            }
            bArr[i7] = bArr3;
        }
        return bArr;
    }
}
