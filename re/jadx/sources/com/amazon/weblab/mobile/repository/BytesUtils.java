package com.amazon.weblab.mobile.repository;

import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: classes18.dex */
class BytesUtils {
    static final int NOT_FOUND = -1;
    private static final int RADIX = 10;

    private int findEndOfNumeric(byte[] bArr, int i2) {
        if (isOutOfBounds(bArr, i2)) {
            return -1;
        }
        while (i2 <= bArr.length - 1) {
            byte b2 = bArr[i2];
            if (b2 < LazyJSONKeys.ZERO || b2 > LazyJSONKeys.NINE) {
                return i2 - 1;
            }
            i2++;
        }
        return i2 - 1;
    }

    private int findEndPositionOfString(byte[] bArr, byte[] bArr2, int i2, int i3) {
        int iFindStartPositionOfString;
        if (bArr2 == null || isOutOfBounds(bArr, i2, i3) || (iFindStartPositionOfString = findStartPositionOfString(bArr, bArr2, i2, i3)) == -1) {
            return -1;
        }
        return (iFindStartPositionOfString + bArr2.length) - 1;
    }

    private int findStartPositionOfString(byte[] bArr, byte[] bArr2, int i2, int i3) {
        if (bArr2 != null && !isOutOfBounds(bArr, i2, i3)) {
            int length = bArr2.length - 1;
            loop0: while (true) {
                int i4 = 0;
                while (i2 < i3) {
                    if (bArr2[i4] != bArr[i2]) {
                        i2++;
                    } else {
                        if (i4 == length) {
                            return i2 - length;
                        }
                        i2++;
                        i4++;
                    }
                }
                break loop0;
            }
        }
        return -1;
    }

    private long getLongFromRange(byte[] bArr, int i2, int i3) {
        long jPow = 0;
        if (isOutOfBounds(bArr, i2, i3)) {
            return 0L;
        }
        while (i2 <= i3) {
            jPow = (long) ((Math.pow(10.0d, i3 - i2) * ((double) Character.digit(bArr[i2], 10))) + jPow);
            i2++;
        }
        return jPow;
    }

    private int[] getRangeOfStringValue(byte[] bArr, byte[] bArr2, int i2, int i3) throws JSONException {
        if (isOutOfBounds(bArr, i2, i3)) {
            throw new JSONException("Index out of bounds");
        }
        int iFindEndPositionOfString = findEndPositionOfString(bArr, bArr2, i2, i3);
        if (iFindEndPositionOfString == -1) {
            throw new JSONException("Property not found");
        }
        int i4 = iFindEndPositionOfString + 3;
        if (isOutOfBounds(bArr, i4)) {
            throw new JSONException("Malformed JSON");
        }
        int iFindNextDelimiter = findNextDelimiter(bArr, LazyJSONKeys.QUOTE, i4);
        if (iFindNextDelimiter != -1) {
            return new int[]{i4, iFindNextDelimiter - 1};
        }
        throw new JSONException("Value not found");
    }

    public int findEndPositionOfString(byte[] bArr, byte[] bArr2, int i2) {
        return findEndPositionOfString(bArr, bArr2, i2, bArr.length - 1);
    }

    public int findNextDelimiter(byte[] bArr, byte b2, int i2) {
        if (isOutOfBounds(bArr, i2)) {
            return -1;
        }
        while (i2 < bArr.length) {
            if (bArr[i2] == b2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public boolean getBooleanValue(byte[] bArr, byte[] bArr2, int i2) throws JSONException {
        if (bArr2 == null || isOutOfBounds(bArr, i2)) {
            throw new JSONException("Property not found");
        }
        int iFindEndPositionOfString = findEndPositionOfString(bArr, bArr2, i2);
        if (iFindEndPositionOfString == -1) {
            throw new JSONException("Property not found");
        }
        int i3 = iFindEndPositionOfString + 2;
        if (isOutOfBounds(bArr, i3)) {
            throw new JSONException("Value not found");
        }
        byte b2 = bArr[i3];
        if (b2 == LazyJSONKeys.TRUE_PREFIX) {
            return true;
        }
        if (b2 == LazyJSONKeys.FALSE_PREFIX) {
            return false;
        }
        throw new JSONException("Value not found");
    }

    public long getLongValue(byte[] bArr, byte[] bArr2, int i2) throws JSONException {
        if (bArr2 == null || isOutOfBounds(bArr, i2)) {
            throw new JSONException("Property not found");
        }
        int iFindEndPositionOfString = findEndPositionOfString(bArr, bArr2, i2);
        if (iFindEndPositionOfString == -1) {
            throw new JSONException("Property not found");
        }
        int i3 = iFindEndPositionOfString + 2;
        int iFindEndOfNumeric = findEndOfNumeric(bArr, i3);
        if (isOutOfBounds(bArr, i3, iFindEndOfNumeric)) {
            throw new JSONException("Value not found");
        }
        return getLongFromRange(bArr, i3, iFindEndOfNumeric);
    }

    public int[] getRangeOfStringValue(byte[] bArr, byte[] bArr2, int i2) throws JSONException {
        return getRangeOfStringValue(bArr, bArr2, i2, bArr.length - 1);
    }

    public String getStringFromRange(byte[] bArr, int[] iArr) throws JSONException {
        if (isInvalidRange(bArr, iArr)) {
            throw new JSONException("Index out of bounds");
        }
        return new String(Arrays.copyOfRange(bArr, iArr[0], iArr[1] + 1));
    }

    public String getStringValue(byte[] bArr, byte[] bArr2, int i2) throws JSONException {
        return getStringValue(bArr, bArr2, i2, bArr.length - 1);
    }

    public String getStringValue(byte[] bArr, byte[] bArr2, int i2, int i3) throws JSONException {
        int[] rangeOfStringValue = getRangeOfStringValue(bArr, bArr2, i2, i3);
        if (rangeOfStringValue != null) {
            return getStringFromRange(bArr, rangeOfStringValue);
        }
        throw new JSONException("Value not found");
    }

    public boolean isInvalidRange(byte[] bArr, int[] iArr) {
        return bArr == null || iArr == null || iArr.length != 2 || isOutOfBounds(bArr, iArr[0], iArr[1]);
    }

    public boolean isOutOfBounds(byte[] bArr, int i2) {
        return bArr == null || i2 < 0 || i2 >= bArr.length;
    }

    public boolean isOutOfBounds(byte[] bArr, int i2, int i3) {
        return bArr == null || i2 < 0 || i3 >= bArr.length || i2 > i3;
    }
}
