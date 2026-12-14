package kotlin.internal;

import kotlin.UInt;
import kotlin.ULong;

/* JADX INFO: compiled from: UProgressionUtil.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UProgressionUtilKt {
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m22658differenceModuloWZ9TVnA(int i2, int i3, int i4) {
        int iRemainderUnsigned = Integer.remainderUnsigned(i2, i4);
        int iRemainderUnsigned2 = Integer.remainderUnsigned(i3, i4);
        int iCompareUnsigned = Integer.compareUnsigned(iRemainderUnsigned, iRemainderUnsigned2);
        int iM21624constructorimpl = UInt.m21624constructorimpl(iRemainderUnsigned - iRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? iM21624constructorimpl : UInt.m21624constructorimpl(iM21624constructorimpl + i4);
    }

    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m22659differenceModulosambcqE(long j2, long j3, long j4) {
        long jRemainderUnsigned = Long.remainderUnsigned(j2, j4);
        long jRemainderUnsigned2 = Long.remainderUnsigned(j3, j4);
        int iCompareUnsigned = Long.compareUnsigned(jRemainderUnsigned, jRemainderUnsigned2);
        long jM21696constructorimpl = ULong.m21696constructorimpl(jRemainderUnsigned - jRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? jM21696constructorimpl : ULong.m21696constructorimpl(jM21696constructorimpl + j4);
    }

    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m22660getProgressionLastElement7ftBX0g(long j2, long j3, long j4) {
        if (j4 > 0) {
            return Long.compareUnsigned(j2, j3) >= 0 ? j3 : ULong.m21696constructorimpl(j3 - m22659differenceModulosambcqE(j3, j2, ULong.m21696constructorimpl(j4)));
        }
        if (j4 < 0) {
            return Long.compareUnsigned(j2, j3) <= 0 ? j3 : ULong.m21696constructorimpl(j3 + m22659differenceModulosambcqE(j2, j3, ULong.m21696constructorimpl(-j4)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m22661getProgressionLastElementNkh28Cs(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (Integer.compareUnsigned(i2, i3) < 0) {
                return UInt.m21624constructorimpl(i3 - m22658differenceModuloWZ9TVnA(i3, i2, UInt.m21624constructorimpl(i4)));
            }
        } else {
            if (i4 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compareUnsigned(i2, i3) > 0) {
                return UInt.m21624constructorimpl(i3 + m22658differenceModuloWZ9TVnA(i2, i3, UInt.m21624constructorimpl(-i4)));
            }
        }
        return i3;
    }
}
