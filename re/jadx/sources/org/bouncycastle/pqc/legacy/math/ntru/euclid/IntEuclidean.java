package org.bouncycastle.pqc.legacy.math.ntru.euclid;

/* JADX INFO: loaded from: classes21.dex */
public class IntEuclidean {
    public int gcd;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f9613x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9614y;

    private IntEuclidean() {
    }

    public static IntEuclidean calculate(int i2, int i3) {
        int i4 = 0;
        int i5 = i2;
        int i6 = i3;
        int i7 = 1;
        int i8 = 1;
        int i9 = 0;
        while (i6 != 0) {
            int i10 = i5 / i6;
            int i11 = i5 % i6;
            int i12 = i8 - (i10 * i9);
            i5 = i6;
            i6 = i11;
            int i13 = i7;
            i7 = i4 - (i10 * i7);
            i4 = i13;
            i8 = i9;
            i9 = i12;
        }
        IntEuclidean intEuclidean = new IntEuclidean();
        intEuclidean.f9613x = i8;
        intEuclidean.f9614y = i4;
        intEuclidean.gcd = i5;
        return intEuclidean;
    }
}
