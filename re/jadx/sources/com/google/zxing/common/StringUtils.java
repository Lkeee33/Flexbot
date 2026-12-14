package com.google.zxing.common;

import com.google.zxing.DecodeHintType;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class StringUtils {
    private static final boolean ASSUME_SHIFT_JIS;
    private static final String EUC_JP = "EUC_JP";
    public static final String GB2312 = "GB2312";
    private static final String ISO88591 = "ISO8859_1";
    private static final String PLATFORM_DEFAULT_ENCODING;
    public static final String SHIFT_JIS = "SJIS";
    private static final String UTF8 = "UTF8";

    static {
        String strName = Charset.defaultCharset().name();
        PLATFORM_DEFAULT_ENCODING = strName;
        ASSUME_SHIFT_JIS = SHIFT_JIS.equalsIgnoreCase(strName) || EUC_JP.equalsIgnoreCase(strName);
    }

    private StringUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    public static String guessEncoding(byte[] bArr, Map<DecodeHintType, ?> map) {
        boolean z2;
        String str;
        byte[] bArr2 = bArr;
        if (map != null && (str = (String) map.get(DecodeHintType.CHARACTER_SET)) != null) {
            return str;
        }
        int length = bArr2.length;
        boolean z3 = true;
        int i2 = 0;
        boolean z4 = bArr2.length > 3 && bArr2[0] == -17 && bArr2[1] == -69 && bArr2[2] == -65;
        boolean z5 = true;
        boolean z6 = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i4 < length && (z3 || z5 || z6)) {
            byte b2 = bArr2[i4];
            int i14 = b2 & 255;
            if (z6) {
                if (i5 <= 0) {
                    z2 = z4;
                    if ((b2 & 128) != 0) {
                        if ((b2 & 64) != 0) {
                            int i15 = i5 + 1;
                            if ((b2 & 32) == 0) {
                                i7++;
                            } else {
                                i15 = i5 + 2;
                                if ((b2 & 16) == 0) {
                                    i8++;
                                } else {
                                    i5 += 3;
                                    if ((b2 & 8) == 0) {
                                        i9++;
                                    }
                                }
                            }
                            i5 = i15;
                        }
                    }
                } else if ((b2 & 128) == 0) {
                    z2 = z4;
                } else {
                    i5--;
                    z2 = z4;
                }
                z6 = false;
            } else {
                z2 = z4;
            }
            if (z3) {
                if (i14 > 127 && i14 < 160) {
                    z3 = false;
                } else if (i14 > 159 && (i14 < 192 || i14 == 215 || i14 == 247)) {
                    i11++;
                }
            }
            if (z5) {
                if (i6 > 0) {
                    if (i14 < 64 || i14 == 127 || i14 > 252) {
                        z5 = false;
                    } else {
                        i6--;
                    }
                } else if (i14 == 128 || i14 == 160 || i14 > 239) {
                    z5 = false;
                } else if (i14 <= 160 || i14 >= 224) {
                    if (i14 > 127) {
                        i6++;
                        int i16 = i12 + 1;
                        if (i16 > i2) {
                            i2 = i16;
                            i12 = i2;
                        } else {
                            i12 = i16;
                        }
                    } else {
                        i12 = 0;
                    }
                    i13 = 0;
                } else {
                    i3++;
                    int i17 = i13 + 1;
                    if (i17 > i10) {
                        i10 = i17;
                        i13 = i10;
                    } else {
                        i13 = i17;
                    }
                    i12 = 0;
                }
            }
            i4++;
            bArr2 = bArr;
            z4 = z2;
        }
        boolean z7 = z4;
        if (z6 && i5 > 0) {
            z6 = false;
        }
        if (z5 && i6 > 0) {
            z5 = false;
        }
        if (z6 && (z7 || i7 + i8 + i9 > 0)) {
            return UTF8;
        }
        if (z5 && (ASSUME_SHIFT_JIS || i10 >= 3 || i2 >= 3)) {
            return SHIFT_JIS;
        }
        if (z3 && z5) {
            return (!(i10 == 2 && i3 == 2) && i11 * 10 < length) ? ISO88591 : SHIFT_JIS;
        }
        if (z3) {
            return ISO88591;
        }
        if (z5) {
            return SHIFT_JIS;
        }
        return z6 ? UTF8 : PLATFORM_DEFAULT_ENCODING;
    }
}
