package com.google.zxing.datamatrix.encoder;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes15.dex */
public final class Base256Encoder implements Encoder {
    private static char randomize255State(char c2, int i2) {
        int i3 = ((i2 * 149) % 255) + 1 + c2;
        return i3 <= 255 ? (char) i3 : (char) (i3 - 256);
    }

    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public final void encode(EncoderContext encoderContext) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            boolean zHasMoreCharacters = encoderContext.hasMoreCharacters();
            sb = encoderContext.codewords;
            if (!zHasMoreCharacters) {
                break;
            }
            sb2.append(encoderContext.getCurrentChar());
            int i2 = encoderContext.pos + 1;
            encoderContext.pos = i2;
            int iLookAheadTest = HighLevelEncoder.lookAheadTest(encoderContext.msg, i2, 5);
            if (iLookAheadTest != 5) {
                encoderContext.newEncoding = iLookAheadTest;
                break;
            }
        }
        int length = sb2.length() - 1;
        int length2 = sb.length() + length + 1;
        encoderContext.updateSymbolInfo(length2);
        boolean z2 = encoderContext.symbolInfo.dataCapacity - length2 > 0;
        if (encoderContext.hasMoreCharacters() || z2) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length <= 249 || length > 1555) {
                    throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(length, "Message length not in valid ranges: "));
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb2.length();
        for (int i3 = 0; i3 < length3; i3++) {
            encoderContext.writeCodeword(randomize255State(sb2.charAt(i3), sb.length() + 1));
        }
    }
}
