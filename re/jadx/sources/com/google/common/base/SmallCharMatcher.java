package com.google.common.base;

import java.util.BitSet;

/* JADX INFO: loaded from: classes12.dex */
public final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final double DESIRED_LOAD_FACTOR = 0.5d;
    static final int MAX_SIZE = 1023;
    public final boolean containsZero;
    public final long filter;
    public final char[] table;

    public SmallCharMatcher(char[] cArr, long j2, boolean z2, String str) {
        super(str);
        this.table = cArr;
        this.filter = j2;
        this.containsZero = z2;
    }

    public static int chooseTableSize(int i2) {
        if (i2 == 1) {
            return 2;
        }
        int iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        while (((double) iHighestOneBit) * 0.5d < i2) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static CharMatcher from(BitSet bitSet, String str) {
        int i2;
        int iCardinality = bitSet.cardinality();
        boolean z2 = bitSet.get(0);
        int iChooseTableSize = chooseTableSize(iCardinality);
        char[] cArr = new char[iChooseTableSize];
        int i3 = iChooseTableSize - 1;
        int iNextSetBit = bitSet.nextSetBit(0);
        long j2 = 0;
        while (iNextSetBit != -1) {
            long j3 = (1 << iNextSetBit) | j2;
            int iSmear = smear(iNextSetBit);
            while (true) {
                i2 = iSmear & i3;
                if (cArr[i2] == 0) {
                    break;
                }
                iSmear = i2 + 1;
            }
            cArr[i2] = (char) iNextSetBit;
            iNextSetBit = bitSet.nextSetBit(iNextSetBit + 1);
            j2 = j3;
        }
        return new SmallCharMatcher(cArr, j2, z2, str);
    }

    public static int smear(int i2) {
        return Integer.rotateLeft(i2 * (-862048943), 15) * C2;
    }

    @Override // com.google.common.base.CharMatcher
    public final boolean matches(char c2) {
        if (c2 == 0) {
            return this.containsZero;
        }
        if (((this.filter >> c2) & 1) == 1) {
            char[] cArr = this.table;
            int length = cArr.length - 1;
            int iSmear = smear(c2) & length;
            int i2 = iSmear;
            do {
                char c3 = cArr[i2];
                if (c3 == 0) {
                    return false;
                }
                if (c3 == c2) {
                    return true;
                }
                i2 = (i2 + 1) & length;
            } while (i2 != iSmear);
        }
        return false;
    }

    @Override // com.google.common.base.CharMatcher
    public final void setBits(BitSet bitSet) {
        if (this.containsZero) {
            bitSet.set(0);
        }
        for (char c2 : this.table) {
            if (c2 != 0) {
                bitSet.set(c2);
            }
        }
    }
}
