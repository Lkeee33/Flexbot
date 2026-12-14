package aws.smithy.kotlin.runtime.text.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharsKt__CharKt;

/* JADX INFO: compiled from: Hex.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HexKt {
    private static final char[] hexChars;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        hexChars = charArray;
    }

    public static final byte[] decodeHex(String s2) {
        Intrinsics.checkNotNullParameter(s2, "s");
        int i2 = 1;
        byte[] bArr = new byte[(s2.length() + 1) / 2];
        int i3 = 0;
        if (s2.length() % 2 == 1) {
            bArr[0] = (byte) CharsKt__CharKt.digitToInt(s2.charAt(0), 16);
            i3 = 1;
        } else {
            i2 = 0;
        }
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(i2, s2.length()), 2);
        int i4 = intProgressionStep.first;
        int i5 = intProgressionStep.last;
        int i6 = intProgressionStep.step;
        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
            while (true) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) ((CharsKt__CharKt.digitToInt(s2.charAt(i4), 16) << 4) | CharsKt__CharKt.digitToInt(s2.charAt(i4 + 1), 16));
                if (i4 == i5) {
                    break;
                }
                i4 += i6;
                i3 = i7;
            }
        }
        return bArr;
    }

    public static final byte[] decodeHexBytes(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return decodeHex(str);
    }

    public static final String encodeHex(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b2 : bytes) {
            char[] cArr = hexChars;
            sb.append(cArr[(b2 & 255) >> 4]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }

    public static final String encodeToHex(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return encodeHex(bArr);
    }
}
