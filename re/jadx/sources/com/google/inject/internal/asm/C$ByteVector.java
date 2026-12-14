package com.google.inject.internal.asm;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$ByteVector, reason: invalid class name */
/* JADX INFO: compiled from: ByteVector.java */
/* JADX INFO: loaded from: classes15.dex */
public class C$ByteVector {
    public byte[] data = new byte[64];
    public int length;

    public final void enlarge(int i2) {
        byte[] bArr = this.data;
        int length = bArr.length * 2;
        int i3 = this.length;
        int i4 = i2 + i3;
        if (length <= i4) {
            length = i4;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        this.data = bArr2;
    }

    public final void put11(int i2, int i3) {
        int i4 = this.length;
        int i5 = i4 + 2;
        if (i5 > this.data.length) {
            enlarge(2);
        }
        byte[] bArr = this.data;
        bArr[i4] = (byte) i2;
        bArr[i4 + 1] = (byte) i3;
        this.length = i5;
    }

    public final void putByte(int i2) {
        int i3 = this.length;
        int i4 = i3 + 1;
        if (i4 > this.data.length) {
            enlarge(1);
        }
        this.data[i3] = (byte) i2;
        this.length = i4;
    }

    public final void putInt(int i2) {
        int i3 = this.length;
        int i4 = i3 + 4;
        if (i4 > this.data.length) {
            enlarge(4);
        }
        byte[] bArr = this.data;
        bArr[i3] = (byte) (i2 >>> 24);
        bArr[i3 + 1] = (byte) (i2 >>> 16);
        bArr[i3 + 2] = (byte) (i2 >>> 8);
        bArr[i3 + 3] = (byte) i2;
        this.length = i4;
    }

    public final void putShort(int i2) {
        int i3 = this.length;
        int i4 = i3 + 2;
        if (i4 > this.data.length) {
            enlarge(2);
        }
        byte[] bArr = this.data;
        bArr[i3] = (byte) (i2 >>> 8);
        bArr[i3 + 1] = (byte) i2;
        this.length = i4;
    }
}
