package com.google.zxing.datamatrix.encoder;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes15.dex */
public class C40Encoder implements Encoder {
    private static String encodeToCodewords(CharSequence charSequence, int i2) {
        int iCharAt = (charSequence.charAt(i2 + 1) * '(') + (charSequence.charAt(i2) * 1600) + charSequence.charAt(i2 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    public static void writeNextTriplet(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.codewords.append(encodeToCodewords(sb, 0));
        sb.delete(0, 3);
    }

    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public void encode(EncoderContext encoderContext) {
        int iLookAheadTest;
        StringBuilder sb = new StringBuilder();
        while (encoderContext.hasMoreCharacters()) {
            char currentChar = encoderContext.getCurrentChar();
            encoderContext.pos++;
            int iEncodeChar = encodeChar(currentChar, sb);
            int length = encoderContext.codewords.length() + ((sb.length() / 3) * 2);
            encoderContext.updateSymbolInfo(length);
            int i2 = encoderContext.symbolInfo.dataCapacity - length;
            if (!encoderContext.hasMoreCharacters()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (i2 < 2 || i2 > 2)) {
                    int length2 = sb.length();
                    sb.delete(length2 - iEncodeChar, length2);
                    encoderContext.pos--;
                    iEncodeChar = encodeChar(encoderContext.getCurrentChar(), sb2);
                    encoderContext.symbolInfo = null;
                }
                while (sb.length() % 3 == 1 && ((iEncodeChar <= 3 && i2 != 1) || iEncodeChar > 3)) {
                    int length3 = sb.length();
                    sb.delete(length3 - iEncodeChar, length3);
                    encoderContext.pos--;
                    iEncodeChar = encodeChar(encoderContext.getCurrentChar(), sb2);
                    encoderContext.symbolInfo = null;
                }
                break;
            }
            if (sb.length() % 3 == 0 && (iLookAheadTest = HighLevelEncoder.lookAheadTest(encoderContext.msg, encoderContext.pos, getEncodingMode())) != getEncodingMode()) {
                encoderContext.newEncoding = iLookAheadTest;
                break;
            }
        }
        handleEOD(encoderContext, sb);
    }

    public int encodeChar(char c2, StringBuilder sb) {
        if (c2 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c2 >= '0' && c2 <= '9') {
            sb.append((char) (c2 - ','));
            return 1;
        }
        if (c2 >= 'A' && c2 <= 'Z') {
            sb.append((char) (c2 - '3'));
            return 1;
        }
        if (c2 >= 0 && c2 <= 31) {
            sb.append((char) 0);
            sb.append(c2);
            return 2;
        }
        if (c2 >= '!' && c2 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c2 - '!'));
            return 2;
        }
        if (c2 >= ':' && c2 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c2 - '+'));
            return 2;
        }
        if (c2 >= '[' && c2 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c2 - 'E'));
            return 2;
        }
        if (c2 >= '`' && c2 <= 127) {
            sb.append((char) 2);
            sb.append((char) (c2 - '`'));
            return 2;
        }
        if (c2 < 128) {
            throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Illegal character: ", c2));
        }
        sb.append("\u0001\u001e");
        return encodeChar((char) (c2 - 128), sb) + 2;
    }

    public int getEncodingMode() {
        return 1;
    }

    public void handleEOD(EncoderContext encoderContext, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int length3 = encoderContext.codewords.length() + length;
        encoderContext.updateSymbolInfo(length3);
        int i2 = encoderContext.symbolInfo.dataCapacity - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                writeNextTriplet(encoderContext, sb);
            }
            if (encoderContext.hasMoreCharacters()) {
                encoderContext.writeCodeword((char) 254);
            }
        } else if (i2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                writeNextTriplet(encoderContext, sb);
            }
            if (encoderContext.hasMoreCharacters()) {
                encoderContext.writeCodeword((char) 254);
            }
            encoderContext.pos--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                writeNextTriplet(encoderContext, sb);
            }
            if (i2 > 0 || encoderContext.hasMoreCharacters()) {
                encoderContext.writeCodeword((char) 254);
            }
        }
        encoderContext.newEncoding = 0;
    }
}
