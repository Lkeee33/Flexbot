package com.google.zxing.common;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes15.dex */
public final class BitMatrix implements Cloneable {
    public final int[] bits;
    public final int height;
    public final int rowSize;
    public final int width;

    public BitMatrix(int i2, int i3) {
        if (i2 < 1 || i3 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.width = i2;
        this.height = i3;
        int i4 = (i2 + 31) / 32;
        this.rowSize = i4;
        this.bits = new int[i4 * i3];
    }

    public BitMatrix(int i2, int i3, int i4, int[] iArr) {
        this.width = i2;
        this.height = i3;
        this.rowSize = i4;
        this.bits = iArr;
    }

    public final Object clone() throws CloneNotSupportedException {
        return new BitMatrix(this.width, this.height, this.rowSize, (int[]) this.bits.clone());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bitMatrix = (BitMatrix) obj;
        return this.width == bitMatrix.width && this.height == bitMatrix.height && this.rowSize == bitMatrix.rowSize && Arrays.equals(this.bits, bitMatrix.bits);
    }

    public final void flip(int i2, int i3) {
        int i4 = (i2 / 32) + (i3 * this.rowSize);
        int[] iArr = this.bits;
        iArr[i4] = (1 << (i2 & 31)) ^ iArr[i4];
    }

    public final boolean get(int i2, int i3) {
        return ((this.bits[(i2 / 32) + (i3 * this.rowSize)] >>> (i2 & 31)) & 1) != 0;
    }

    public final int[] getBottomRightOnBit() {
        int[] iArr = this.bits;
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i2 = this.rowSize;
        int i3 = length / i2;
        int i4 = (length % i2) * 32;
        int i5 = iArr[length];
        int i6 = 31;
        while ((i5 >>> i6) == 0) {
            i6--;
        }
        return new int[]{i4 + i6, i3};
    }

    public final BitArray getRow(int i2, BitArray bitArray) {
        int i3 = bitArray.size;
        int i4 = this.width;
        if (i3 < i4) {
            bitArray = new BitArray(i4);
        } else {
            int length = bitArray.bits.length;
            for (int i5 = 0; i5 < length; i5++) {
                bitArray.bits[i5] = 0;
            }
        }
        int i6 = this.rowSize;
        int i7 = i2 * i6;
        for (int i8 = 0; i8 < i6; i8++) {
            bitArray.bits[(i8 * 32) / 32] = this.bits[i7 + i8];
        }
        return bitArray;
    }

    public final int[] getTopLeftOnBit() {
        int[] iArr;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.bits;
            if (i3 >= iArr.length || iArr[i3] != 0) {
                break;
            }
            i3++;
        }
        if (i3 == iArr.length) {
            return null;
        }
        int i4 = this.rowSize;
        int i5 = i3 / i4;
        int i6 = (i3 % i4) * 32;
        while ((iArr[i3] << (31 - i2)) == 0) {
            i2++;
        }
        return new int[]{i6 + i2, i5};
    }

    public final int hashCode() {
        int i2 = this.width;
        return Arrays.hashCode(this.bits) + ((((ExifInterface$$ExternalSyntheticOutline0.m(i2, 31, i2, 31) + this.height) * 31) + this.rowSize) * 31);
    }

    public final void set(int i2, int i3) {
        int i4 = (i2 / 32) + (i3 * this.rowSize);
        int[] iArr = this.bits;
        iArr[i4] = (1 << (i2 & 31)) | iArr[i4];
    }

    public final void setRegion(int i2, int i3, int i4, int i5) {
        if (i3 < 0 || i2 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i5 < 1 || i4 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i6 = i4 + i2;
        int i7 = i5 + i3;
        if (i7 > this.height || i6 > this.width) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i3 < i7) {
            int i8 = this.rowSize * i3;
            for (int i9 = i2; i9 < i6; i9++) {
                int i10 = (i9 / 32) + i8;
                int[] iArr = this.bits;
                iArr[i10] = iArr[i10] | (1 << (i9 & 31));
            }
            i3++;
        }
    }

    public final String toString() {
        int i2 = this.width;
        int i3 = this.height;
        StringBuilder sb = new StringBuilder((i2 + 1) * i3);
        for (int i4 = 0; i4 < i3; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                sb.append(get(i5, i4) ? "X " : "  ");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
