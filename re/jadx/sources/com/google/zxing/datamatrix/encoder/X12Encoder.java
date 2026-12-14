package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes15.dex */
public final class X12Encoder extends C40Encoder {
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.Encoder
    public final void encode(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.hasMoreCharacters()) {
            char currentChar = encoderContext.getCurrentChar();
            encoderContext.pos++;
            encodeChar(currentChar, sb);
            if (sb.length() % 3 == 0) {
                C40Encoder.writeNextTriplet(encoderContext, sb);
                int iLookAheadTest = HighLevelEncoder.lookAheadTest(encoderContext.msg, encoderContext.pos, 3);
                if (iLookAheadTest != 3) {
                    encoderContext.newEncoding = iLookAheadTest;
                    break;
                }
            }
        }
        handleEOD(encoderContext, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public final int encodeChar(char c2, StringBuilder sb) {
        if (c2 == '\r') {
            sb.append((char) 0);
            return 1;
        }
        if (c2 == '*') {
            sb.append((char) 1);
            return 1;
        }
        if (c2 == '>') {
            sb.append((char) 2);
            return 1;
        }
        if (c2 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c2 >= '0' && c2 <= '9') {
            sb.append((char) (c2 - ','));
            return 1;
        }
        if (c2 < 'A' || c2 > 'Z') {
            HighLevelEncoder.illegalCharacter(c2);
            return 1;
        }
        sb.append((char) (c2 - '3'));
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public final int getEncodingMode() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public final void handleEOD(EncoderContext encoderContext, StringBuilder sb) {
        StringBuilder sb2 = encoderContext.codewords;
        encoderContext.updateSymbolInfo(sb2.length());
        int length = encoderContext.symbolInfo.dataCapacity - sb2.length();
        int length2 = sb.length();
        if (length2 == 2) {
            encoderContext.writeCodeword((char) 254);
            encoderContext.pos -= 2;
            encoderContext.newEncoding = 0;
        } else if (length2 == 1) {
            encoderContext.pos--;
            if (length > 1) {
                encoderContext.writeCodeword((char) 254);
            }
            encoderContext.newEncoding = 0;
        }
    }
}
