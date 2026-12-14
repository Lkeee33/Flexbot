package com.google.zxing;

/* JADX INFO: loaded from: classes15.dex */
public final class InvertedLuminanceSource extends LuminanceSource {
    public final LuminanceSource delegate;

    public InvertedLuminanceSource(LuminanceSource luminanceSource) {
        super(luminanceSource.width, luminanceSource.height);
        this.delegate = luminanceSource;
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getMatrix() {
        byte[] matrix = this.delegate.getMatrix();
        int i2 = this.width * this.height;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) (255 - (matrix[i3] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] getRow(int i2, byte[] bArr) {
        byte[] row = this.delegate.getRow(i2, bArr);
        for (int i3 = 0; i3 < this.width; i3++) {
            row[i3] = (byte) (255 - (row[i3] & 255));
        }
        return row;
    }

    @Override // com.google.zxing.LuminanceSource
    public final LuminanceSource invert() {
        return this.delegate;
    }

    @Override // com.google.zxing.LuminanceSource
    public final boolean isRotateSupported() {
        return this.delegate.isRotateSupported();
    }

    @Override // com.google.zxing.LuminanceSource
    public final LuminanceSource rotateCounterClockwise() {
        return new InvertedLuminanceSource(this.delegate.rotateCounterClockwise());
    }
}
