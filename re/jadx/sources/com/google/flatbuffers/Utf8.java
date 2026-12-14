package com.google.flatbuffers;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: loaded from: classes15.dex */
public abstract class Utf8 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static Utf8 DEFAULT;

    public static class DecodeUtil {
        public static void handleFourBytes(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i2) throws IllegalArgumentException {
            if (!isNotTrailingByte(b3)) {
                if ((((b3 + ISO7816.INS_MANAGE_CHANNEL) + (b2 << 28)) >> 30) == 0 && !isNotTrailingByte(b4) && !isNotTrailingByte(b5)) {
                    int iTrailingByteValue = ((b2 & 7) << 18) | (trailingByteValue(b3) << 12) | (trailingByteValue(b4) << 6) | trailingByteValue(b5);
                    cArr[i2] = highSurrogate(iTrailingByteValue);
                    cArr[i2 + 1] = lowSurrogate(iTrailingByteValue);
                    return;
                }
            }
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        public static void handleOneByte(byte b2, char[] cArr, int i2) {
            cArr[i2] = (char) b2;
        }

        public static void handleThreeBytes(byte b2, byte b3, byte b4, char[] cArr, int i2) throws IllegalArgumentException {
            if (isNotTrailingByte(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || isNotTrailingByte(b4)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i2] = (char) (((b2 & 15) << 12) | (trailingByteValue(b3) << 6) | trailingByteValue(b4));
        }

        public static void handleTwoBytes(byte b2, byte b3, char[] cArr, int i2) throws IllegalArgumentException {
            if (b2 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (isNotTrailingByte(b3)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i2] = (char) (((b2 & Ascii.US) << 6) | trailingByteValue(b3));
        }

        private static char highSurrogate(int i2) {
            return (char) ((i2 >>> 10) + 55232);
        }

        private static boolean isNotTrailingByte(byte b2) {
            return b2 > -65;
        }

        public static boolean isOneByte(byte b2) {
            return b2 >= 0;
        }

        public static boolean isThreeBytes(byte b2) {
            return b2 < -16;
        }

        public static boolean isTwoBytes(byte b2) {
            return b2 < -32;
        }

        private static char lowSurrogate(int i2) {
            return (char) ((i2 & 1023) + 56320);
        }

        private static int trailingByteValue(byte b2) {
            return b2 & 63;
        }
    }

    public static class UnpairedSurrogateException extends IllegalArgumentException {
    }

    public static int encodeUtf8CodePoint(CharSequence charSequence, int i2, byte[] bArr) {
        int length = charSequence.length();
        if (i2 >= length) {
            return 0;
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt < 128) {
            bArr[0] = (byte) cCharAt;
            return 1;
        }
        if (cCharAt < 2048) {
            bArr[0] = (byte) ((cCharAt >>> 6) | 192);
            bArr[1] = (byte) ((cCharAt & '?') | 128);
            return 2;
        }
        if (cCharAt < 55296 || 57343 < cCharAt) {
            bArr[0] = (byte) ((cCharAt >>> '\f') | 224);
            bArr[1] = (byte) (((cCharAt >>> 6) & 63) | 128);
            bArr[2] = (byte) ((cCharAt & '?') | 128);
            return 3;
        }
        int i3 = i2 + 1;
        if (i3 != length) {
            char cCharAt2 = charSequence.charAt(i3);
            if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                bArr[0] = (byte) ((codePoint >>> 18) | 240);
                bArr[1] = (byte) (((codePoint >>> 12) & 63) | 128);
                bArr[2] = (byte) (((codePoint >>> 6) & 63) | 128);
                bArr[3] = (byte) ((codePoint & 63) | 128);
                return 4;
            }
        }
        throw new UnpairedSurrogateException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, length, "Unpaired surrogate at index ", " of "));
    }

    public static Utf8 getDefault() {
        if (DEFAULT == null) {
            DEFAULT = new Utf8Safe();
        }
        return DEFAULT;
    }

    public static void setDefault(Utf8 utf8) {
        DEFAULT = utf8;
    }

    public abstract String decodeUtf8(ByteBuffer byteBuffer, int i2, int i3);

    public abstract void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int encodedLength(CharSequence charSequence);
}
