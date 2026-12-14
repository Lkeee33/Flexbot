package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes15.dex */
public final class EdifactEncoder implements Encoder {
    private static void encodeChar(char c2, StringBuilder sb) {
        if (c2 >= ' ' && c2 <= '?') {
            sb.append(c2);
        } else if (c2 < '@' || c2 > '^') {
            HighLevelEncoder.illegalCharacter(c2);
        } else {
            sb.append((char) (c2 - '@'));
        }
    }

    private static String encodeToCodewords(CharSequence charSequence, int i2) {
        int length = charSequence.length() - i2;
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(i2) << 18) + ((length >= 2 ? charSequence.charAt(i2 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i2 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i2 + 3) : (char) 0);
        char c2 = (char) ((iCharAt >> 16) & 255);
        char c3 = (char) ((iCharAt >> 8) & 255);
        char c4 = (char) (iCharAt & 255);
        StringBuilder sb = new StringBuilder(3);
        sb.append(c2);
        if (length >= 2) {
            sb.append(c3);
        }
        if (length >= 3) {
            sb.append(c4);
        }
        return sb.toString();
    }

    private static void handleEOD(EncoderContext encoderContext, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                encoderContext.newEncoding = 0;
                return;
            }
            if (length == 1) {
                encoderContext.updateSymbolInfo(encoderContext.codewords.length());
                int length2 = encoderContext.symbolInfo.dataCapacity - encoderContext.codewords.length();
                if ((encoderContext.msg.length() - encoderContext.skipAtEnd) - encoderContext.pos == 0 && length2 <= 2) {
                    encoderContext.newEncoding = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i2 = length - 1;
            String strEncodeToCodewords = encodeToCodewords(charSequence, 0);
            boolean zHasMoreCharacters = encoderContext.hasMoreCharacters();
            StringBuilder sb = encoderContext.codewords;
            boolean z2 = !zHasMoreCharacters && i2 <= 2;
            if (i2 <= 2) {
                encoderContext.updateSymbolInfo(sb.length() + i2);
                if (encoderContext.symbolInfo.dataCapacity - sb.length() >= 3) {
                    encoderContext.updateSymbolInfo(sb.length() + strEncodeToCodewords.length());
                    z2 = false;
                }
            }
            if (z2) {
                encoderContext.symbolInfo = null;
                encoderContext.pos -= i2;
            } else {
                sb.append(strEncodeToCodewords);
            }
            encoderContext.newEncoding = 0;
        } catch (Throwable th) {
            encoderContext.newEncoding = 0;
            throw th;
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public final void encode(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.hasMoreCharacters()) {
            encodeChar(encoderContext.getCurrentChar(), sb);
            encoderContext.pos++;
            if (sb.length() >= 4) {
                encoderContext.codewords.append(encodeToCodewords(sb, 0));
                sb.delete(0, 4);
                if (HighLevelEncoder.lookAheadTest(encoderContext.msg, encoderContext.pos, 4) != 4) {
                    encoderContext.newEncoding = 0;
                    break;
                }
            }
        }
        sb.append((char) 31);
        handleEOD(encoderContext, sb);
    }
}
