package com.google.zxing.datamatrix.encoder;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes15.dex */
public final class ASCIIEncoder implements Encoder {
    private static char encodeASCIIDigits(char c2, char c3) {
        if (HighLevelEncoder.isDigit(c2) && HighLevelEncoder.isDigit(c3)) {
            return (char) ((c3 - '0') + ((c2 - '0') * 10) + 130);
        }
        throw new IllegalArgumentException("not digits: " + c2 + c3);
    }

    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public final void encode(EncoderContext encoderContext) {
        String str = encoderContext.msg;
        if (HighLevelEncoder.determineConsecutiveDigitCount(str, encoderContext.pos) >= 2) {
            encoderContext.writeCodeword(encodeASCIIDigits(str.charAt(encoderContext.pos), str.charAt(encoderContext.pos + 1)));
            encoderContext.pos += 2;
            return;
        }
        char currentChar = encoderContext.getCurrentChar();
        int iLookAheadTest = HighLevelEncoder.lookAheadTest(str, encoderContext.pos, 0);
        if (iLookAheadTest == 0) {
            if (!HighLevelEncoder.isExtendedASCII(currentChar)) {
                encoderContext.writeCodeword((char) (currentChar + 1));
                encoderContext.pos++;
                return;
            } else {
                encoderContext.writeCodeword((char) 235);
                encoderContext.writeCodeword((char) (currentChar - 127));
                encoderContext.pos++;
                return;
            }
        }
        if (iLookAheadTest == 1) {
            encoderContext.writeCodeword((char) 230);
            encoderContext.newEncoding = 1;
            return;
        }
        if (iLookAheadTest == 2) {
            encoderContext.writeCodeword((char) 239);
            encoderContext.newEncoding = 2;
            return;
        }
        if (iLookAheadTest == 3) {
            encoderContext.writeCodeword((char) 238);
            encoderContext.newEncoding = 3;
        } else if (iLookAheadTest == 4) {
            encoderContext.writeCodeword((char) 240);
            encoderContext.newEncoding = 4;
        } else {
            if (iLookAheadTest != 5) {
                throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(iLookAheadTest, "Illegal mode: "));
            }
            encoderContext.writeCodeword((char) 231);
            encoderContext.newEncoding = 5;
        }
    }
}
