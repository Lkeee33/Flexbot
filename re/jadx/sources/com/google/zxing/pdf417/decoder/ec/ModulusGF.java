package com.google.zxing.pdf417.decoder.ec;

import com.google.zxing.pdf417.PDF417Common;

/* JADX INFO: loaded from: classes15.dex */
public final class ModulusGF {
    public static final ModulusGF PDF417_GF = new ModulusGF();
    public final int[] expTable = new int[PDF417Common.NUMBER_OF_CODEWORDS];
    public final int[] logTable = new int[PDF417Common.NUMBER_OF_CODEWORDS];
    public final ModulusPoly one;
    public final ModulusPoly zero;

    public ModulusGF() {
        int i2 = 1;
        for (int i3 = 0; i3 < 929; i3++) {
            this.expTable[i3] = i2;
            i2 = (i2 * 3) % PDF417Common.NUMBER_OF_CODEWORDS;
        }
        for (int i4 = 0; i4 < 928; i4++) {
            this.logTable[this.expTable[i4]] = i4;
        }
        this.zero = new ModulusPoly(this, new int[]{0});
        this.one = new ModulusPoly(this, new int[]{1});
    }

    public final int add(int i2, int i3) {
        return (i2 + i3) % PDF417Common.NUMBER_OF_CODEWORDS;
    }

    public final int inverse(int i2) {
        if (i2 == 0) {
            throw new ArithmeticException();
        }
        return this.expTable[928 - this.logTable[i2]];
    }

    public final int multiply(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.logTable;
        return this.expTable[(iArr[i2] + iArr[i3]) % PDF417Common.MAX_CODEWORDS_IN_BARCODE];
    }
}
