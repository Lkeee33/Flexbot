package com.amazon.minerva.identifiers.schemaid.attribute.parser;

import java.util.Arrays;
import java.util.BitSet;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes26.dex */
public abstract class BaseAttributesParser {
    public static final int NUMBER_OF_BITS = 32;
    private static final Pattern PATTERN_ATTRIBUTE = Pattern.compile("[0-9a-f]{8}");

    public static BitSet createBitSet(String str) {
        Objects.requireNonNull(str, "hexAttributeStr can not be null.");
        if (!PATTERN_ATTRIBUTE.matcher(str).matches()) {
            throw new IllegalArgumentException("hexAttributeStr should be a 8-digits hex-encoded String.");
        }
        byte[] bArr = new byte[4];
        for (int i2 = 3; i2 >= 0; i2--) {
            bArr[3 - i2] = Long.valueOf(str.substring(i2 * 2, (i2 + 1) * 2), 16).byteValue();
        }
        return BitSet.valueOf(bArr);
    }

    public static BitSet createEmptyBitSet() {
        return BitSet.valueOf(new long[]{Long.valueOf("00", 16).longValue()});
    }

    public static String getAttributesHexString(BitSet bitSet) {
        byte[] bArrCopyOf = Arrays.copyOf(bitSet.toByteArray(), 4);
        StringBuilder sb = new StringBuilder();
        for (int length = bArrCopyOf.length - 1; length >= 0; length--) {
            sb.append(String.format(Locale.US, "%02x", Byte.valueOf(bArrCopyOf[length])));
        }
        return sb.toString();
    }

    public static boolean getBoolean(BitSet bitSet, int i2) {
        return getInteger(bitSet, i2, i2) == 1;
    }

    public static int getInteger(BitSet bitSet, int i2, int i3) {
        if (isIndexOutOfBounds(i2, i3)) {
            throw new IndexOutOfBoundsException("Index should be in the range of [0, 32)");
        }
        int iPow = 0;
        for (int i4 = 0; i4 <= i3 - i2; i4++) {
            if (bitSet.get(i2 + i4)) {
                iPow += (int) Math.pow(2.0d, i4);
            }
        }
        return iPow;
    }

    private static boolean isIndexOutOfBounds(int i2, int i3) {
        return i2 < 0 || i2 >= 32 || i3 < 0 || i3 >= 32 || i2 > i3;
    }

    public static void setBitPositionsForValue(BitSet bitSet, int i2, int i3, int i4) {
        if (isIndexOutOfBounds(i3, i4)) {
            throw new IndexOutOfBoundsException("Index should be in the range of [0, 32)");
        }
        BitSet bitSetValueOf = BitSet.valueOf(new byte[]{(byte) i2});
        for (int i5 = i3; i5 <= i4; i5++) {
            bitSet.set(i5, bitSetValueOf.get(i5 - i3));
        }
    }
}
