package org.bouncycastle.util.encoders;

import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

/* JADX INFO: loaded from: classes21.dex */
public class HexTranslator implements Translator {
    private static final byte[] hexTable = {ISO7816.INS_DECREASE, 49, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55, 56, 57, 97, ISOFileInfo.FCP_BYTE, 99, ISOFileInfo.FMD_BYTE, 101, 102};

    @Override // org.bouncycastle.util.encoders.Translator
    public int decode(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        int i5 = i3 / 2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = (i6 * 2) + i2;
            byte b2 = bArr[i7];
            byte b3 = bArr[i7 + 1];
            if (b2 < 97) {
                bArr2[i4] = (byte) ((b2 + ISO7816.INS_WRITE_BINARY) << 4);
            } else {
                bArr2[i4] = (byte) ((b2 - 87) << 4);
            }
            if (b3 < 97) {
                bArr2[i4] = (byte) (bArr2[i4] + ((byte) (b3 + ISO7816.INS_WRITE_BINARY)));
            } else {
                bArr2[i4] = (byte) (bArr2[i4] + ((byte) (b3 - 87)));
            }
            i4++;
        }
        return i5;
    }

    @Override // org.bouncycastle.util.encoders.Translator
    public int encode(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        int i5 = 0;
        int i6 = i2;
        int i7 = 0;
        while (i5 < i3) {
            int i8 = i4 + i7;
            byte[] bArr3 = hexTable;
            bArr2[i8] = bArr3[(bArr[i6] >> 4) & 15];
            bArr2[i8 + 1] = bArr3[bArr[i6] & 15];
            i6++;
            i5++;
            i7 += 2;
        }
        return i3 * 2;
    }

    @Override // org.bouncycastle.util.encoders.Translator
    public int getDecodedBlockSize() {
        return 1;
    }

    @Override // org.bouncycastle.util.encoders.Translator
    public int getEncodedBlockSize() {
        return 2;
    }
}
