package kotlinx.datetime.internal;

import androidx.collection.SieveCacheKt;

/* JADX INFO: compiled from: math.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class MathKt {
    private static final int[] POWERS_OF_TEN = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    public static final int clampToInt(long j2) {
        if (j2 > SieveCacheKt.NodeLinkMask) {
            return Integer.MAX_VALUE;
        }
        if (j2 < SieveCacheKt.NodeMetaAndPreviousMask) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }

    public static final int[] getPOWERS_OF_TEN() {
        return POWERS_OF_TEN;
    }

    private static final long high(long j2) {
        return (j2 >> 32) & 4294967295L;
    }

    private static final long indexBit(long j2, int i2) {
        return (j2 >> i2) & 1;
    }

    private static final long low(long j2) {
        return j2 & 4294967295L;
    }

    public static final long multiplyAddAndDivide(long j2, long j3, long j4, long j5) {
        if (j2 > 0 && j4 < 0) {
            j2--;
            j4 += j3;
        } else if (j2 < 0 && j4 > 0) {
            j2++;
            j4 -= j3;
        }
        long j6 = j2;
        if (j6 == 0) {
            return j4 / j5;
        }
        DivRemResult divRemResultMultiplyAndDivide = multiplyAndDivide(j6, j3, j5);
        return MathJvmKt.safeAdd(divRemResultMultiplyAndDivide.f8940q, MathJvmKt.safeAdd(j4 / j5, MathJvmKt.safeAdd(j4 % j5, divRemResultMultiplyAndDivide.f8941r) / j5));
    }

    public static final long multiplyAndAdd(long j2, long j3, long j4) {
        if (j2 > 0 && j4 < 0) {
            j2--;
            j4 += j3;
        } else if (j2 < 0 && j4 > 0) {
            j2++;
            j4 -= j3;
        }
        return MathJvmKt.safeAdd(MathJvmKt.safeMultiply(j2, j3), j4);
    }

    public static final DivRemResult multiplyAndDivide(long j2, long j3, long j4) {
        if (j2 == 0 || j3 == 0) {
            return new DivRemResult(0L, 0L);
        }
        long jSafeMultiplyOrZero = safeMultiplyOrZero(j2, j3);
        if (jSafeMultiplyOrZero != 0) {
            return new DivRemResult(jSafeMultiplyOrZero / j4, jSafeMultiplyOrZero % j4);
        }
        if (j3 == j4) {
            return new DivRemResult(j2, 0L);
        }
        if (j2 == j4) {
            return new DivRemResult(j3, 0L);
        }
        long j5 = j2 >= 0 ? 0L : -1L;
        long j6 = j3 >= 0 ? 0L : -1L;
        long j7 = j2 & 4294967295L;
        long j8 = (j2 >> 32) & 4294967295L;
        long j9 = j3 & 4294967295L;
        long j10 = (j3 >> 32) & 4294967295L;
        long j11 = (j8 * j6) + (j5 * j10);
        long j12 = (j6 * j7) + (j8 * j10) + (j5 * j9);
        long j13 = j8 * j9;
        long j14 = j10 * j7;
        long j15 = j7 * j9;
        long j16 = j15 & 4294967295L;
        long j17 = (j13 & 4294967295L) + (j14 & 4294967295L) + ((j15 >> 32) & 4294967295L);
        long j18 = j17 & 4294967295L;
        long j19 = ((j17 >> 32) & 4294967295L) + (j12 & 4294967295L) + ((j13 >> 32) & 4294967295L) + ((j14 >> 32) & 4294967295L);
        long j20 = (j18 << 32) | j16;
        long j21 = (j19 & 4294967295L) | (((((j19 >> 32) & 4294967295L) + ((j12 >> 32) & 4294967295L)) + (j11 & 4294967295L)) << 32);
        int i2 = ((j21 >> 63) & 1) == 1 ? -1 : 1;
        if (i2 == -1) {
            j20 = (~j20) + 1;
            j21 = ~j21;
            if (j20 == 0) {
                j21++;
            }
        }
        int i3 = 127;
        long j22 = 0;
        long j23 = 0;
        while (-1 < i3) {
            j23 = (j23 << 1) | ((i3 < 64 ? j20 >> i3 : j21 >> (i3 - 64)) & 1);
            if (j23 >= j4 || j23 < 0) {
                j23 -= j4;
                if (i3 >= 63) {
                    throw new ArithmeticException("The result of a multiplication followed by division overflows a long");
                }
                j22 |= 1 << i3;
            }
            i3--;
        }
        long j24 = i2;
        return new DivRemResult(j22 * j24, j24 * j23);
    }

    public static final long safeMultiplyOrZero(long j2, long j3) {
        if (j3 == -1) {
            if (j2 == Long.MIN_VALUE) {
                return 0L;
            }
            return -j2;
        }
        if (j3 == 1) {
            return j2;
        }
        long j4 = j2 * j3;
        if (j4 / j3 != j2) {
            return 0L;
        }
        return j4;
    }
}
