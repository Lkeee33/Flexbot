package org.ejbca.cvc.util;

/* JADX INFO: loaded from: classes21.dex */
public final class StringConverter {
    private static final char[] HEXCHAR = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final String HEXINDEX = "0123456789abcdef          ABCDEF";

    private StringConverter() {
    }

    public static String byteToHex(byte b2) {
        char[] cArr = HEXCHAR;
        char c2 = cArr[((b2 & 255) >> 4) & 15];
        return Character.toString(c2) + cArr[b2 & 15];
    }

    public static String byteToHex(byte[] bArr) {
        return byteToHex(bArr, null);
    }

    public static String byteToHex(byte[] bArr, String str) {
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < length; i2++) {
            stringBuffer.append(byteToHex(bArr[i2]));
            if (str != null && i2 + 1 < length) {
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }

    public static byte[] hexToByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i2 + 1;
            int iIndexOf = (HEXINDEX.indexOf(str.charAt(i2)) & 15) << 4;
            i2 += 2;
            bArr[i3] = (byte) (iIndexOf + (HEXINDEX.indexOf(str.charAt(i4)) & 15));
        }
        return bArr;
    }
}
