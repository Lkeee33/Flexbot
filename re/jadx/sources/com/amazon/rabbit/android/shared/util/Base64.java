package com.amazon.rabbit.android.shared.util;

import com.google.common.base.Charsets;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes11.dex */
public final class Base64 {
    private static final Hashtable<Character, Integer> BASE_64_LOOKUP_TABLE;
    private static final byte[] LOOKUP_TABLE;
    private static final String LOOKUP_TABLE_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    static {
        byte[] bytes = LOOKUP_TABLE_STRING.getBytes(Charsets.UTF_8);
        LOOKUP_TABLE = bytes;
        BASE_64_LOOKUP_TABLE = new Hashtable<>(bytes.length + 1, 1.0f);
    }

    private Base64() {
    }

    public static String encode(String str) {
        return (str == null || str.length() == 0) ? "" : encode(str.getBytes(Charsets.UTF_8));
    }

    public static String encode(String str, String str2) throws UnsupportedEncodingException {
        return (str == null || str.length() == 0) ? "" : encode(str.getBytes(str2));
    }

    public static String encode(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? "" : encode(bArr, true);
    }

    public static String encode(byte[] bArr, boolean z2) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer(((length / 3) + 1) * 4);
        char[] cArr = new char[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 3;
            int i5 = 0;
            int i6 = 3;
            while (i2 < i4 && i2 < length) {
                i5 = (i5 << 8) | (bArr[i2] & 255);
                i2++;
                i6--;
            }
            int i7 = i5 << (i6 * 8);
            for (int i8 = 3; i8 >= 0; i8--) {
                if (i6 <= 0 || i8 <= 3 - i6) {
                    cArr[i8] = (char) LOOKUP_TABLE[i7 & 63];
                } else {
                    cArr[i8] = '=';
                }
                i7 >>>= 6;
            }
            stringBuffer.append(cArr);
            i3 += 4;
            if (z2 && i3 == 76 && i2 < length - 1) {
                stringBuffer.append('\n');
                i3 = 0;
            }
        }
        return stringBuffer.toString();
    }
}
