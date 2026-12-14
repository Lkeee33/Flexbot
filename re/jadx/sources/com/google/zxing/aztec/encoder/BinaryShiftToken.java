package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes15.dex */
public final class BinaryShiftToken extends Token {
    public final short binaryShiftByteCount;
    public final short binaryShiftStart;

    public BinaryShiftToken(Token token, int i2, int i3) {
        super(token);
        this.binaryShiftStart = (short) i2;
        this.binaryShiftByteCount = (short) i3;
    }

    @Override // com.google.zxing.aztec.encoder.Token
    public final void appendTo(BitArray bitArray, byte[] bArr) {
        int i2 = 0;
        while (true) {
            short s2 = this.binaryShiftByteCount;
            if (i2 >= s2) {
                return;
            }
            if (i2 == 0 || (i2 == 31 && s2 <= 62)) {
                bitArray.appendBits(31, 5);
                if (s2 > 62) {
                    bitArray.appendBits(s2 - 31, 16);
                } else if (i2 == 0) {
                    bitArray.appendBits(Math.min((int) s2, 31), 5);
                } else {
                    bitArray.appendBits(s2 - 31, 5);
                }
            }
            bitArray.appendBits(bArr[this.binaryShiftStart + i2], 8);
            i2++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        short s2 = this.binaryShiftStart;
        sb.append((int) s2);
        sb.append("::");
        sb.append((s2 + this.binaryShiftByteCount) - 1);
        sb.append('>');
        return sb.toString();
    }
}
