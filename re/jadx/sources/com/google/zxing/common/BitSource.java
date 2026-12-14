package com.google.zxing.common;

/* JADX INFO: loaded from: classes15.dex */
public final class BitSource {
    public int bitOffset;
    public int byteOffset;
    public final byte[] bytes;

    public BitSource(byte[] bArr) {
        this.bytes = bArr;
    }

    public final int available() {
        return ((this.bytes.length - this.byteOffset) * 8) - this.bitOffset;
    }

    public final int readBits(int i2) {
        if (i2 < 1 || i2 > 32 || i2 > available()) {
            throw new IllegalArgumentException(String.valueOf(i2));
        }
        int i3 = this.bitOffset;
        int i4 = 0;
        byte[] bArr = this.bytes;
        if (i3 > 0) {
            int i5 = 8 - i3;
            int i6 = i2 < i5 ? i2 : i5;
            int i7 = i5 - i6;
            int i8 = this.byteOffset;
            int i9 = (((255 >> (8 - i6)) << i7) & bArr[i8]) >> i7;
            i2 -= i6;
            int i10 = i3 + i6;
            this.bitOffset = i10;
            if (i10 == 8) {
                this.bitOffset = 0;
                this.byteOffset = i8 + 1;
            }
            i4 = i9;
        }
        if (i2 > 0) {
            while (i2 >= 8) {
                int i11 = i4 << 8;
                int i12 = this.byteOffset;
                int i13 = i11 | (bArr[i12] & 255);
                this.byteOffset = i12 + 1;
                i2 -= 8;
                i4 = i13;
            }
            if (i2 > 0) {
                int i14 = 8 - i2;
                int i15 = ((((255 >> i14) << i14) & bArr[this.byteOffset]) >> i14) | (i4 << i2);
                this.bitOffset += i2;
                return i15;
            }
        }
        return i4;
    }
}
