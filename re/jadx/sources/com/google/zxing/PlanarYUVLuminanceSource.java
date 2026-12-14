package com.google.zxing;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes15.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {
    private static final int THUMBNAIL_SCALE_FACTOR = 2;
    public final int dataHeight;
    public final int dataWidth;
    public final int left;
    public final int top;
    public final byte[] yuvData;

    public PlanarYUVLuminanceSource(byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        super(i6, i7);
        if (i4 + i6 > i2 || i5 + i7 > i3) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.yuvData = bArr;
        this.dataWidth = i2;
        this.dataHeight = i3;
        this.left = i4;
        this.top = i5;
        if (z2) {
            int i8 = (i5 * i2) + i4;
            int i9 = 0;
            while (i9 < i7) {
                int i10 = (i6 / 2) + i8;
                int i11 = (i8 + i6) - 1;
                int i12 = i8;
                while (i12 < i10) {
                    byte b2 = bArr[i12];
                    bArr[i12] = bArr[i11];
                    bArr[i11] = b2;
                    i12++;
                    i11--;
                }
                i9++;
                i8 += i2;
            }
        }
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getMatrix() {
        byte[] bArr = this.yuvData;
        int i2 = this.width;
        int i3 = this.height;
        int i4 = this.dataWidth;
        if (i2 == i4 && i3 == this.dataHeight) {
            return bArr;
        }
        int i5 = i2 * i3;
        byte[] bArr2 = new byte[i5];
        int i6 = (this.top * i4) + this.left;
        if (i2 == i4) {
            System.arraycopy(bArr, i6, bArr2, 0, i5);
            return bArr2;
        }
        for (int i7 = 0; i7 < i3; i7++) {
            System.arraycopy(bArr, i6, bArr2, i7 * i2, i2);
            i6 += i4;
        }
        return bArr2;
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getRow(int i2, byte[] bArr) {
        if (i2 < 0 || i2 >= this.height) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Requested row is outside the image: "));
        }
        int i3 = this.width;
        if (bArr == null || bArr.length < i3) {
            bArr = new byte[i3];
        }
        System.arraycopy(this.yuvData, ((i2 + this.top) * this.dataWidth) + this.left, bArr, 0, i3);
        return bArr;
    }
}
