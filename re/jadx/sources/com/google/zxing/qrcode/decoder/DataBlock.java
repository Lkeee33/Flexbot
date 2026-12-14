package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: classes15.dex */
public final class DataBlock {
    public final byte[] codewords;
    public final int numDataCodewords;

    public DataBlock(int i2, byte[] bArr) {
        this.numDataCodewords = i2;
        this.codewords = bArr;
    }

    public static DataBlock[] getDataBlocks(byte[] bArr, Version version, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != version.totalCodewords) {
            throw new IllegalArgumentException();
        }
        Version.ECBlocks eCBlocks = version.ecBlocks[errorCorrectionLevel.ordinal()];
        Version.ECB[] ecbArr = eCBlocks.ecBlocks;
        int i2 = eCBlocks.ecCodewordsPerBlock;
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
        int length = dataBlockArr[0].codewords.length;
        int i7 = i3 - 1;
        while (i7 >= 0 && dataBlockArr[i7].codewords.length != length) {
            i7--;
        }
        int i8 = i7 + 1;
        int i9 = length - i2;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = 0;
            while (i12 < i4) {
                dataBlockArr[i12].codewords[i11] = bArr[i10];
                i12++;
                i10++;
            }
        }
        int i13 = i8;
        while (i13 < i4) {
            dataBlockArr[i13].codewords[i9] = bArr[i10];
            i13++;
            i10++;
        }
        int length2 = dataBlockArr[0].codewords.length;
        while (i9 < length2) {
            int i14 = 0;
            while (i14 < i4) {
                dataBlockArr[i14].codewords[i14 < i8 ? i9 : i9 + 1] = bArr[i10];
                i14++;
                i10++;
            }
            i9++;
        }
        return dataBlockArr;
    }
}
