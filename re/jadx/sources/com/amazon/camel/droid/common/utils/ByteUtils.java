package com.amazon.camel.droid.common.utils;

import com.google.common.primitives.Bytes;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public final class ByteUtils {
    private ByteUtils() {
    }

    public static Integer byteArrayToInt(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("b is marked non-null but is null");
        }
        Integer numValueOf = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            numValueOf = Integer.valueOf((numValueOf.intValue() * 256) + (bArr[length] & 255));
        }
        return numValueOf;
    }

    public static Long byteArrayToLong(byte[] bArr) {
        if (bArr == 0) {
            throw new NullPointerException("b is marked non-null but is null");
        }
        Long lValueOf = 0L;
        for (int length = bArr.length - 1; length >= 0; length--) {
            int i2 = bArr[length];
            if (i2 < 0) {
                i2 += 256;
            }
            lValueOf = Long.valueOf((lValueOf.longValue() * 256) + ((long) i2));
        }
        return lValueOf;
    }

    public static int getTotalByteLength(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += it.next().length;
        }
        return length;
    }

    public static byte[] mergeArrays(List<byte[]> list) {
        byte[] bArrConcat = new byte[0];
        Iterator<byte[]> it = list.iterator();
        while (it.hasNext()) {
            bArrConcat = Bytes.concat(bArrConcat, it.next());
        }
        return bArrConcat;
    }
}
