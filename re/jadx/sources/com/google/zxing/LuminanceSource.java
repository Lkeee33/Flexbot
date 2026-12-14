package com.google.zxing;

/* JADX INFO: loaded from: classes15.dex */
public abstract class LuminanceSource {
    public final int height;
    public final int width;

    public LuminanceSource(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public abstract byte[] getMatrix();

    public abstract byte[] getRow(int i2, byte[] bArr);

    public LuminanceSource invert() {
        return new InvertedLuminanceSource(this);
    }

    public boolean isRotateSupported() {
        return false;
    }

    public LuminanceSource rotateCounterClockwise() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c2;
        int i2 = this.width;
        byte[] row = new byte[i2];
        int i3 = this.height;
        StringBuilder sb = new StringBuilder((i2 + 1) * i3);
        for (int i4 = 0; i4 < i3; i4++) {
            row = getRow(i4, row);
            for (int i5 = 0; i5 < i2; i5++) {
                int i6 = row[i5] & 255;
                if (i6 < 64) {
                    c2 = '#';
                } else if (i6 < 128) {
                    c2 = '+';
                } else {
                    c2 = i6 < 192 ? '.' : ' ';
                }
                sb.append(c2);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
