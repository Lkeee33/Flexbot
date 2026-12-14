package com.google.zxing.datamatrix.decoder;

/* JADX INFO: loaded from: classes15.dex */
public final class DataBlock {
    public final byte[] codewords;
    public final int numDataCodewords;

    public DataBlock(int i2, byte[] bArr) {
        this.numDataCodewords = i2;
        this.codewords = bArr;
    }

    public static DataBlock[] getDataBlocks(byte[] bArr, Version version) {
        Version.ECBlocks eCBlocks = version.ecBlocks;
        Version.ECB[] ecbArr = eCBlocks.ecBlocks;
        int i2 = eCBlocks.ecCodewords;
        int i3 = 0;
        for (Version.ECB ecb : ecbArr) {
            i3 += ecb.count;
        }
        DataBlock[] dataBlockArr = new DataBlock[i3];
        int i4 = 0;
        for (Version.ECB ecb2 : ecbArr) {
            int i5 = 0;
            while (i5 < ecb2.count) {
                int i6 = ecb2.dataCodewords;
                dataBlockArr[i4] = new DataBlock(i6, new byte[i2 + i6]);
                i5++;
                i4++;
            }
        }
        int length = dataBlockArr[0].codewords.length - i2;
        int i7 = length - 1;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = 0;
            while (i10 < i4) {
                dataBlockArr[i10].codewords[i9] = bArr[i8];
                i10++;
                i8++;
            }
        }
        boolean z2 = version.versionNumber == 24;
        int i11 = z2 ? 8 : i4;
        int i12 = 0;
        while (i12 < i11) {
            dataBlockArr[i12].codewords[i7] = bArr[i8];
            i12++;
            i8++;
        }
        int length2 = dataBlockArr[0].codewords.length;
        while (length < length2) {
            int i13 = 0;
            while (i13 < i4) {
                dataBlockArr[i13].codewords[(!z2 || i13 <= 7) ? length : length - 1] = bArr[i8];
                i13++;
                i8++;
            }
            length++;
        }
        if (i8 == bArr.length) {
            return dataBlockArr;
        }
        throw new IllegalArgumentException();
    }
}
