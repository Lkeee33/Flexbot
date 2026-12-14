package org.bouncycastle.pqc.crypto.snova;

import java.lang.reflect.Array;
import org.bouncycastle.util.GF16;

/* JADX INFO: loaded from: classes21.dex */
class MapGroup1 {
    public final byte[][][] aAlpha;
    public final byte[][][] bAlpha;
    public final byte[][][][] p11;
    public final byte[][][][] p12;
    public final byte[][][][] p21;
    public final byte[][][] qAlpha1;
    public final byte[][][] qAlpha2;

    public MapGroup1(SnovaParameters snovaParameters) {
        int m2 = snovaParameters.getM();
        int v2 = snovaParameters.getV();
        int o2 = snovaParameters.getO();
        int alpha = snovaParameters.getAlpha();
        int lsq = snovaParameters.getLsq();
        Class cls = Byte.TYPE;
        this.p11 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, v2, v2, lsq);
        this.p12 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, v2, o2, lsq);
        this.p21 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, o2, v2, lsq);
        this.aAlpha = (byte[][][]) Array.newInstance((Class<?>) cls, m2, alpha, lsq);
        this.bAlpha = (byte[][][]) Array.newInstance((Class<?>) cls, m2, alpha, lsq);
        this.qAlpha1 = (byte[][][]) Array.newInstance((Class<?>) cls, m2, alpha, lsq);
        this.qAlpha2 = (byte[][][]) Array.newInstance((Class<?>) cls, m2, alpha, lsq);
    }

    private static int decodeAlpha(byte[] bArr, int i2, byte[][][] bArr2, int i3) {
        int iDecodeArray = 0;
        for (byte[][] bArr3 : bArr2) {
            iDecodeArray += decodeArray(bArr, i2 + iDecodeArray, bArr3, i3 - iDecodeArray);
        }
        return iDecodeArray;
    }

    public static int decodeArray(byte[] bArr, int i2, byte[][] bArr2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            int iMin = Math.min(bArr2[i5].length, i3 << 1);
            GF16.decode(bArr, i2 + i4, bArr2[i5], 0, iMin);
            int i6 = (iMin + 1) >> 1;
            i4 += i6;
            i3 -= i6;
        }
        return i4;
    }

    public static int decodeP(byte[] bArr, int i2, byte[][][][] bArr2, int i3) {
        int iDecodeAlpha = 0;
        for (byte[][][] bArr3 : bArr2) {
            iDecodeAlpha += decodeAlpha(bArr, i2 + iDecodeAlpha, bArr3, i3);
        }
        return iDecodeAlpha;
    }

    public static int fillAlpha(byte[] bArr, int i2, byte[][][] bArr2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            int i6 = 0;
            while (true) {
                byte[][] bArr3 = bArr2[i5];
                if (i6 < bArr3.length) {
                    int iMin = Math.min(bArr3[i6].length, i3 - i4);
                    System.arraycopy(bArr, i2 + i4, bArr2[i5][i6], 0, iMin);
                    i4 += iMin;
                    i6++;
                }
            }
        }
        return i4;
    }

    public static int fillP(byte[] bArr, int i2, byte[][][][] bArr2, int i3) {
        int iFillAlpha = 0;
        for (byte[][][] bArr3 : bArr2) {
            iFillAlpha += fillAlpha(bArr, i2 + iFillAlpha, bArr3, i3 - iFillAlpha);
        }
        return iFillAlpha;
    }

    public void decode(byte[] bArr, int i2, boolean z2) {
        int iDecodeP = decodeP(bArr, 0, this.p11, i2);
        int iDecodeP2 = iDecodeP + decodeP(bArr, iDecodeP, this.p12, i2 - iDecodeP);
        int iDecodeP3 = iDecodeP2 + decodeP(bArr, iDecodeP2, this.p21, i2 - iDecodeP2);
        if (z2) {
            int iDecodeAlpha = iDecodeP3 + decodeAlpha(bArr, iDecodeP3, this.aAlpha, i2 - iDecodeP3);
            int iDecodeAlpha2 = iDecodeAlpha + decodeAlpha(bArr, iDecodeAlpha, this.bAlpha, i2 - iDecodeAlpha);
            int iDecodeAlpha3 = iDecodeAlpha2 + decodeAlpha(bArr, iDecodeAlpha2, this.qAlpha1, i2 - iDecodeAlpha2);
            decodeAlpha(bArr, iDecodeAlpha3, this.qAlpha2, i2 - iDecodeAlpha3);
        }
    }

    public void fill(byte[] bArr, boolean z2) {
        int iFillP = fillP(bArr, 0, this.p11, bArr.length);
        int iFillP2 = iFillP + fillP(bArr, iFillP, this.p12, bArr.length - iFillP);
        int iFillP3 = iFillP2 + fillP(bArr, iFillP2, this.p21, bArr.length - iFillP2);
        if (z2) {
            int iFillAlpha = iFillP3 + fillAlpha(bArr, iFillP3, this.aAlpha, bArr.length - iFillP3);
            int iFillAlpha2 = iFillAlpha + fillAlpha(bArr, iFillAlpha, this.bAlpha, bArr.length - iFillAlpha);
            int iFillAlpha3 = iFillAlpha2 + fillAlpha(bArr, iFillAlpha2, this.qAlpha1, bArr.length - iFillAlpha2);
            fillAlpha(bArr, iFillAlpha3, this.qAlpha2, bArr.length - iFillAlpha3);
        }
    }
}
