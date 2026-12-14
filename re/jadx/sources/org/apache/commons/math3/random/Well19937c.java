package org.apache.commons.math3.random;

/* JADX INFO: loaded from: classes20.dex */
public class Well19937c extends AbstractWell {
    private static final int K = 19937;
    private static final int M1 = 70;
    private static final int M2 = 179;
    private static final int M3 = 449;
    private static final long serialVersionUID = -7203498180754925124L;

    @Override // org.apache.commons.math3.random.BitsStreamGenerator
    public final int next(int i2) {
        int i3 = this.index;
        int i4 = this.iRm1[i3];
        int i5 = this.iRm2[i3];
        int[] iArr = this.f9041v;
        int i6 = iArr[i3];
        int i7 = iArr[this.i1[i3]];
        int i8 = iArr[this.i2[i3]];
        int i9 = iArr[this.i3[i3]];
        int i10 = (i6 ^ (i6 << 25)) ^ (i7 ^ (i7 >>> 27));
        int i11 = (i8 >>> 9) ^ ((i9 >>> 1) ^ i9);
        int i12 = i10 ^ i11;
        int i13 = (((i10 ^ (i10 << 9)) ^ ((iArr[i4] & Integer.MIN_VALUE) ^ (Integer.MAX_VALUE & iArr[i5]))) ^ (i11 ^ (i11 << 21))) ^ ((i12 >>> 21) ^ i12);
        iArr[i3] = i12;
        iArr[i4] = i13;
        iArr[i5] = iArr[i5] & Integer.MIN_VALUE;
        this.index = i4;
        int i14 = ((i13 << 7) & (-462547200)) ^ i13;
        return (i14 ^ ((i14 << 15) & (-1685684224))) >>> (32 - i2);
    }
}
