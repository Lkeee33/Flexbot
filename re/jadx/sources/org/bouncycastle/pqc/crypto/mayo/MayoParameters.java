package org.bouncycastle.pqc.crypto.mayo;

import org.jmrtd.lds.icao.DG11File;

/* JADX INFO: loaded from: classes21.dex */
public class MayoParameters {
    public static final MayoParameters mayo1 = new MayoParameters("MAYO_1", 86, 78, 5, 8, 78, 81, 10, 39, 312, 39, 40, 120159, DG11File.PERSONAL_NUMBER_TAG, 24, 1420, 454, new int[]{8, 1, 1, 0}, 24, 32, 24);
    public static final MayoParameters mayo2 = new MayoParameters("MAYO_2", 81, 64, 4, 17, 64, 69, 4, 32, 544, 32, 34, 66560, 34816, 24, 4912, 186, new int[]{8, 0, 2, 8}, 24, 32, 24);
    public static final MayoParameters mayo3 = new MayoParameters("MAYO_3", 118, 108, 7, 10, 108, 111, 11, 54, 540, 54, 55, 317844, 58320, 32, 2986, 681, new int[]{8, 0, 1, 7}, 32, 48, 32);
    public static final MayoParameters mayo5 = new MayoParameters("MAYO_5", 154, 142, 9, 12, 142, 145, 12, 71, 852, 71, 72, 720863, 120984, 40, 5554, 964, new int[]{4, 0, 8, 1}, 40, 64, 40);
    private static final int pkSeedBytes = 16;
    private final int ACols;
    private final int OBytes;
    private final int P1Bytes;
    private final int P2Bytes;
    private final int cpkBytes;
    private final int cskBytes;
    private final int digestBytes;
    private final int[] fTail;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9473k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f9474m;
    private final int mBytes;
    private final int mVecLimbs;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f9475n;
    private final String name;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f9476o;
    private final int rBytes;
    private final int saltBytes;
    private final int sigBytes;
    private final int skSeedBytes;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f9477v;
    private final int vBytes;

    private MayoParameters(String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int i18, int i19, int i20) {
        this.name = str;
        this.f9475n = i2;
        this.f9474m = i3;
        this.mVecLimbs = i4;
        this.f9476o = i5;
        this.f9477v = i6;
        this.ACols = i7;
        this.f9473k = i8;
        this.mBytes = i9;
        this.OBytes = i10;
        this.vBytes = i11;
        this.rBytes = i12;
        this.P1Bytes = i13;
        this.P2Bytes = i14;
        this.cskBytes = i15;
        this.cpkBytes = i16;
        this.sigBytes = i17;
        this.fTail = iArr;
        this.saltBytes = i18;
        this.digestBytes = i19;
        this.skSeedBytes = i20;
    }

    public int getACols() {
        return this.ACols;
    }

    public int getCpkBytes() {
        return this.cpkBytes;
    }

    public int getCskBytes() {
        return this.cskBytes;
    }

    public int getDigestBytes() {
        return this.digestBytes;
    }

    public int[] getFTail() {
        return this.fTail;
    }

    public int getK() {
        return this.f9473k;
    }

    public int getM() {
        return this.f9474m;
    }

    public int getMBytes() {
        return this.mBytes;
    }

    public int getMVecLimbs() {
        return this.mVecLimbs;
    }

    public int getN() {
        return this.f9475n;
    }

    public String getName() {
        return this.name;
    }

    public int getO() {
        return this.f9476o;
    }

    public int getOBytes() {
        return this.OBytes;
    }

    public int getP1Bytes() {
        return this.P1Bytes;
    }

    public int getP1Limbs() {
        int i2 = this.f9477v;
        return (((i2 + 1) * i2) >> 1) * this.mVecLimbs;
    }

    public int getP2Bytes() {
        return this.P2Bytes;
    }

    public int getP2Limbs() {
        return this.f9477v * this.f9476o * this.mVecLimbs;
    }

    public int getP3Limbs() {
        int i2 = this.f9476o;
        return (((i2 + 1) * i2) >> 1) * this.mVecLimbs;
    }

    public int getPkSeedBytes() {
        return 16;
    }

    public int getRBytes() {
        return this.rBytes;
    }

    public int getSaltBytes() {
        return this.saltBytes;
    }

    public int getSigBytes() {
        return this.sigBytes;
    }

    public int getSkSeedBytes() {
        return this.skSeedBytes;
    }

    public int getV() {
        return this.f9477v;
    }

    public int getVBytes() {
        return this.vBytes;
    }
}
