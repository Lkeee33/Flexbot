package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.SparkleDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SparkleEngine extends AEADBaseEngine {
    private static final int[] RCON = {-1209970334, -1083090816, 951376470, 844003128, -1156479509, 1333558103, -809524792, -1028445891};
    private final int CAP_MASK;
    private final int KEY_WORDS;
    private final int RATE_WORDS;
    private final int SPARKLE_STEPS_BIG;
    private final int SPARKLE_STEPS_SLIM;
    private final int STATE_WORDS;
    private final int TAG_WORDS;
    private final int _A0;
    private final int _A1;
    private final int _M2;
    private final int _M3;
    private boolean encrypted;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f9158k;
    private final int[] npub;
    private final int[] state;

    public enum SparkleParameters {
        SCHWAEMM128_128,
        SCHWAEMM256_128,
        SCHWAEMM192_192,
        SCHWAEMM256_256
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    public SparkleEngine(SparkleParameters sparkleParameters) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iOrdinal = sparkleParameters.ordinal();
        int i8 = 256;
        int i9 = 128;
        if (iOrdinal != 0) {
            i2 = 384;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    this.SPARKLE_STEPS_SLIM = 7;
                    this.SPARKLE_STEPS_BIG = 11;
                    this.algorithmName = "SCHWAEMM192-192";
                    i8 = 192;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalArgumentException("Invalid definition of SCHWAEMM instance");
                    }
                    this.SPARKLE_STEPS_SLIM = 8;
                    this.SPARKLE_STEPS_BIG = 12;
                    this.algorithmName = "SCHWAEMM256-256";
                    i2 = 512;
                }
                i3 = i8;
                i4 = i3;
                i9 = i4;
            } else {
                this.SPARKLE_STEPS_SLIM = 7;
                this.SPARKLE_STEPS_BIG = 11;
                this.algorithmName = "SCHWAEMM256-128";
                i3 = 256;
                i4 = 128;
            }
            int i10 = i8 >>> 5;
            this.KEY_WORDS = i10;
            this.KEY_SIZE = i8 >>> 3;
            this.TAG_WORDS = i9 >>> 5;
            this.MAC_SIZE = i9 >>> 3;
            int i11 = i2 >>> 5;
            this.STATE_WORDS = i11;
            i5 = i3 >>> 5;
            this.RATE_WORDS = i5;
            int i12 = i3 >>> 3;
            this.IV_SIZE = i12;
            int i13 = i4 >>> 6;
            i6 = i4 >>> 5;
            if (i5 > i6) {
                i7 = i6 - 1;
            } else {
                i7 = -1;
            }
            this.CAP_MASK = i7;
            int i14 = 1 << i13;
            this._A0 = i14 << 24;
            this._A1 = (i14 ^ 1) << 24;
            this._M2 = (i14 ^ 2) << 24;
            this._M3 = (i14 ^ 3) << 24;
            this.state = new int[i11];
            this.f9158k = new int[i10];
            this.npub = new int[i5];
            this.BlockSize = i12;
            this.AADBufferSize = i12;
            setInnerMembers(AEADBaseEngine.ProcessingBufferType.Buffered, AEADBaseEngine.AADOperatorType.Default, AEADBaseEngine.DataOperatorType.Default);
        }
        this.SPARKLE_STEPS_SLIM = 7;
        this.SPARKLE_STEPS_BIG = 10;
        this.algorithmName = "SCHWAEMM128-128";
        i2 = 256;
        i3 = 128;
        i4 = 128;
        i8 = i4;
        int i15 = i8 >>> 5;
        this.KEY_WORDS = i15;
        this.KEY_SIZE = i8 >>> 3;
        this.TAG_WORDS = i9 >>> 5;
        this.MAC_SIZE = i9 >>> 3;
        int i16 = i2 >>> 5;
        this.STATE_WORDS = i16;
        i5 = i3 >>> 5;
        this.RATE_WORDS = i5;
        int i17 = i3 >>> 3;
        this.IV_SIZE = i17;
        int i18 = i4 >>> 6;
        i6 = i4 >>> 5;
        if (i5 > i6) {
            i7 = i6 - 1;
        } else {
            i7 = -1;
        }
        this.CAP_MASK = i7;
        int i19 = 1 << i18;
        this._A0 = i19 << 24;
        this._A1 = (i19 ^ 1) << 24;
        this._M2 = (i19 ^ 2) << 24;
        this._M3 = (i19 ^ 3) << 24;
        this.state = new int[i16];
        this.f9158k = new int[i15];
        this.npub = new int[i5];
        this.BlockSize = i17;
        this.AADBufferSize = i17;
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Buffered, AEADBaseEngine.AADOperatorType.Default, AEADBaseEngine.DataOperatorType.Default);
    }

    private static int ELL(int i2) {
        return (i2 & 65535) ^ Integers.rotateRight(i2, 16);
    }

    private static void sparkle_opt(int[] iArr, int i2) {
        int length = iArr.length;
        if (length == 8) {
            sparkle_opt8(iArr, i2);
        } else if (length == 12) {
            sparkle_opt12(iArr, i2);
        } else {
            if (length != 16) {
                throw new IllegalStateException();
            }
            sparkle_opt16(iArr, i2);
        }
    }

    public static void sparkle_opt12(SparkleDigest.Friend friend, int[] iArr, int i2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by SparkleDigest");
        }
        sparkle_opt12(iArr, i2);
    }

    public static void sparkle_opt12(int[] iArr, int i2) {
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        char c2 = 4;
        int i7 = iArr[4];
        char c3 = 5;
        int i8 = iArr[5];
        char c4 = 6;
        int i9 = iArr[6];
        char c5 = 7;
        int i10 = iArr[7];
        int i11 = iArr[8];
        int i12 = iArr[9];
        int i13 = iArr[10];
        int i14 = iArr[11];
        int i15 = 0;
        int i16 = i12;
        while (i15 < i2) {
            int[] iArr2 = RCON;
            int i17 = i4 ^ iArr2[i15 & 7];
            int i18 = i6 ^ i15;
            int i19 = iArr2[0];
            char c6 = c2;
            int iRotateRight = Integers.rotateRight(i17, 31) + i3;
            char c7 = c3;
            int iRotateRight2 = i17 ^ Integers.rotateRight(iRotateRight, 24);
            char c8 = c4;
            int iRotateRight3 = Integers.rotateRight(iRotateRight2, 17) + (iRotateRight ^ i19);
            int iRotateRight4 = iRotateRight2 ^ Integers.rotateRight(iRotateRight3, 17);
            int i20 = (iRotateRight3 ^ i19) + iRotateRight4;
            int iRotateRight5 = iRotateRight4 ^ Integers.rotateRight(i20, 31);
            int iRotateRight6 = Integers.rotateRight(iRotateRight5, 24) + (i20 ^ i19);
            char c9 = c5;
            int iRotateRight7 = iRotateRight5 ^ Integers.rotateRight(iRotateRight6, 16);
            int i21 = iRotateRight6 ^ i19;
            int i22 = iArr2[1];
            int iRotateRight8 = Integers.rotateRight(i18, 31) + i5;
            int iRotateRight9 = i18 ^ Integers.rotateRight(iRotateRight8, 24);
            int iRotateRight10 = Integers.rotateRight(iRotateRight9, 17) + (iRotateRight8 ^ i22);
            int iRotateRight11 = iRotateRight9 ^ Integers.rotateRight(iRotateRight10, 17);
            int i23 = (iRotateRight10 ^ i22) + iRotateRight11;
            int iRotateRight12 = iRotateRight11 ^ Integers.rotateRight(i23, 31);
            int iRotateRight13 = Integers.rotateRight(iRotateRight12, 24) + (i23 ^ i22);
            int iRotateRight14 = iRotateRight12 ^ Integers.rotateRight(iRotateRight13, 16);
            int i24 = iRotateRight13 ^ i22;
            int i25 = iArr2[2];
            int iRotateRight15 = Integers.rotateRight(i8, 31) + i7;
            int iRotateRight16 = i8 ^ Integers.rotateRight(iRotateRight15, 24);
            int iRotateRight17 = Integers.rotateRight(iRotateRight16, 17) + (iRotateRight15 ^ i25);
            int iRotateRight18 = iRotateRight16 ^ Integers.rotateRight(iRotateRight17, 17);
            int i26 = (iRotateRight17 ^ i25) + iRotateRight18;
            int iRotateRight19 = iRotateRight18 ^ Integers.rotateRight(i26, 31);
            int iRotateRight20 = Integers.rotateRight(iRotateRight19, 24) + (i26 ^ i25);
            int iRotateRight21 = iRotateRight19 ^ Integers.rotateRight(iRotateRight20, 16);
            int i27 = iRotateRight20 ^ i25;
            int i28 = iArr2[3];
            int iRotateRight22 = Integers.rotateRight(i10, 31) + i9;
            int iRotateRight23 = i10 ^ Integers.rotateRight(iRotateRight22, 24);
            int iRotateRight24 = Integers.rotateRight(iRotateRight23, 17) + (iRotateRight22 ^ i28);
            int iRotateRight25 = iRotateRight23 ^ Integers.rotateRight(iRotateRight24, 17);
            int i29 = (iRotateRight24 ^ i28) + iRotateRight25;
            int iRotateRight26 = iRotateRight25 ^ Integers.rotateRight(i29, 31);
            int iRotateRight27 = Integers.rotateRight(iRotateRight26, 24) + (i29 ^ i28);
            int iRotateRight28 = iRotateRight26 ^ Integers.rotateRight(iRotateRight27, 16);
            int i30 = iRotateRight27 ^ i28;
            int i31 = iArr2[c6];
            int iRotateRight29 = Integers.rotateRight(i16, 31) + i11;
            int iRotateRight30 = i16 ^ Integers.rotateRight(iRotateRight29, 24);
            int iRotateRight31 = Integers.rotateRight(iRotateRight30, 17) + (iRotateRight29 ^ i31);
            int iRotateRight32 = iRotateRight30 ^ Integers.rotateRight(iRotateRight31, 17);
            int i32 = (iRotateRight31 ^ i31) + iRotateRight32;
            int iRotateRight33 = iRotateRight32 ^ Integers.rotateRight(i32, 31);
            int iRotateRight34 = Integers.rotateRight(iRotateRight33, 24) + (i32 ^ i31);
            int iRotateRight35 = iRotateRight33 ^ Integers.rotateRight(iRotateRight34, 16);
            int i33 = iRotateRight34 ^ i31;
            int i34 = iArr2[c7];
            int iRotateRight36 = Integers.rotateRight(i14, 31) + i13;
            int iRotateRight37 = i14 ^ Integers.rotateRight(iRotateRight36, 24);
            int iRotateRight38 = Integers.rotateRight(iRotateRight37, 17) + (iRotateRight36 ^ i34);
            int iRotateRight39 = iRotateRight37 ^ Integers.rotateRight(iRotateRight38, 17);
            int i35 = (iRotateRight38 ^ i34) + iRotateRight39;
            int iRotateRight40 = iRotateRight39 ^ Integers.rotateRight(i35, 31);
            int iRotateRight41 = Integers.rotateRight(iRotateRight40, 24) + (i35 ^ i34);
            int iRotateRight42 = iRotateRight40 ^ Integers.rotateRight(iRotateRight41, 16);
            int i36 = iRotateRight41 ^ i34;
            int iELL = ELL((i21 ^ i24) ^ i27);
            int iELL2 = ELL((iRotateRight7 ^ iRotateRight14) ^ iRotateRight21);
            int i37 = (i33 ^ i24) ^ iELL2;
            int i38 = (iRotateRight35 ^ iRotateRight14) ^ iELL;
            int i39 = (iRotateRight42 ^ iRotateRight21) ^ iELL;
            int i40 = iELL ^ (iRotateRight28 ^ iRotateRight7);
            i15++;
            i10 = iRotateRight7;
            i11 = i24;
            i5 = (i36 ^ i27) ^ iELL2;
            i13 = i27;
            i7 = (i30 ^ i21) ^ iELL2;
            c2 = c6;
            c5 = c9;
            i4 = i38;
            i9 = i21;
            i16 = iRotateRight14;
            i3 = i37;
            c4 = c8;
            i6 = i39;
            i14 = iRotateRight21;
            i8 = i40;
            c3 = c7;
        }
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[2] = i5;
        iArr[3] = i6;
        iArr[c2] = i7;
        iArr[c3] = i8;
        iArr[c4] = i9;
        iArr[c5] = i10;
        iArr[8] = i11;
        iArr[9] = i16;
        iArr[10] = i13;
        iArr[11] = i14;
    }

    public static void sparkle_opt16(SparkleDigest.Friend friend, int[] iArr, int i2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by SparkleDigest");
        }
        sparkle_opt16(iArr, i2);
    }

    public static void sparkle_opt16(int[] iArr, int i2) {
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        int i7 = iArr[4];
        int i8 = iArr[5];
        char c2 = 6;
        int i9 = iArr[6];
        char c3 = 7;
        int i10 = iArr[7];
        int i11 = iArr[8];
        int i12 = iArr[9];
        int i13 = iArr[10];
        int i14 = iArr[11];
        int i15 = iArr[12];
        int i16 = iArr[13];
        int i17 = iArr[14];
        int i18 = i14;
        int i19 = i16;
        int i20 = iArr[15];
        int i21 = 0;
        int i22 = i12;
        while (i21 < i2) {
            int[] iArr2 = RCON;
            int i23 = i4 ^ iArr2[i21 & 7];
            int i24 = i6 ^ i21;
            int i25 = iArr2[0];
            char c4 = c2;
            int iRotateRight = Integers.rotateRight(i23, 31) + i3;
            char c5 = c3;
            int iRotateRight2 = i23 ^ Integers.rotateRight(iRotateRight, 24);
            int iRotateRight3 = Integers.rotateRight(iRotateRight2, 17) + (iRotateRight ^ i25);
            int iRotateRight4 = iRotateRight2 ^ Integers.rotateRight(iRotateRight3, 17);
            int i26 = (iRotateRight3 ^ i25) + iRotateRight4;
            int iRotateRight5 = iRotateRight4 ^ Integers.rotateRight(i26, 31);
            int iRotateRight6 = Integers.rotateRight(iRotateRight5, 24) + (i26 ^ i25);
            int iRotateRight7 = iRotateRight5 ^ Integers.rotateRight(iRotateRight6, 16);
            int i27 = iRotateRight6 ^ i25;
            int i28 = iArr2[1];
            int iRotateRight8 = Integers.rotateRight(i24, 31) + i5;
            int iRotateRight9 = i24 ^ Integers.rotateRight(iRotateRight8, 24);
            int iRotateRight10 = Integers.rotateRight(iRotateRight9, 17) + (iRotateRight8 ^ i28);
            int iRotateRight11 = iRotateRight9 ^ Integers.rotateRight(iRotateRight10, 17);
            int i29 = (iRotateRight10 ^ i28) + iRotateRight11;
            int iRotateRight12 = iRotateRight11 ^ Integers.rotateRight(i29, 31);
            int iRotateRight13 = Integers.rotateRight(iRotateRight12, 24) + (i29 ^ i28);
            int iRotateRight14 = iRotateRight12 ^ Integers.rotateRight(iRotateRight13, 16);
            int i30 = iRotateRight13 ^ i28;
            int i31 = iArr2[2];
            int iRotateRight15 = Integers.rotateRight(i8, 31) + i7;
            int iRotateRight16 = i8 ^ Integers.rotateRight(iRotateRight15, 24);
            int iRotateRight17 = Integers.rotateRight(iRotateRight16, 17) + (iRotateRight15 ^ i31);
            int iRotateRight18 = iRotateRight16 ^ Integers.rotateRight(iRotateRight17, 17);
            int i32 = (iRotateRight17 ^ i31) + iRotateRight18;
            int iRotateRight19 = iRotateRight18 ^ Integers.rotateRight(i32, 31);
            int iRotateRight20 = Integers.rotateRight(iRotateRight19, 24) + (i32 ^ i31);
            int iRotateRight21 = iRotateRight19 ^ Integers.rotateRight(iRotateRight20, 16);
            int i33 = iRotateRight20 ^ i31;
            int i34 = iArr2[3];
            int iRotateRight22 = Integers.rotateRight(i10, 31) + i9;
            int iRotateRight23 = i10 ^ Integers.rotateRight(iRotateRight22, 24);
            int iRotateRight24 = Integers.rotateRight(iRotateRight23, 17) + (iRotateRight22 ^ i34);
            int iRotateRight25 = iRotateRight23 ^ Integers.rotateRight(iRotateRight24, 17);
            int i35 = (iRotateRight24 ^ i34) + iRotateRight25;
            int iRotateRight26 = iRotateRight25 ^ Integers.rotateRight(i35, 31);
            int iRotateRight27 = Integers.rotateRight(iRotateRight26, 24) + (i35 ^ i34);
            int iRotateRight28 = iRotateRight26 ^ Integers.rotateRight(iRotateRight27, 16);
            int i36 = i34 ^ iRotateRight27;
            int i37 = iArr2[4];
            int iRotateRight29 = Integers.rotateRight(i22, 31) + i11;
            int iRotateRight30 = i22 ^ Integers.rotateRight(iRotateRight29, 24);
            int iRotateRight31 = Integers.rotateRight(iRotateRight30, 17) + (iRotateRight29 ^ i37);
            int iRotateRight32 = iRotateRight30 ^ Integers.rotateRight(iRotateRight31, 17);
            int i38 = (iRotateRight31 ^ i37) + iRotateRight32;
            int iRotateRight33 = iRotateRight32 ^ Integers.rotateRight(i38, 31);
            int iRotateRight34 = Integers.rotateRight(iRotateRight33, 24) + (i38 ^ i37);
            int iRotateRight35 = iRotateRight33 ^ Integers.rotateRight(iRotateRight34, 16);
            int i39 = iRotateRight34 ^ i37;
            int i40 = iArr2[5];
            int iRotateRight36 = Integers.rotateRight(i18, 31) + i13;
            int iRotateRight37 = i18 ^ Integers.rotateRight(iRotateRight36, 24);
            int iRotateRight38 = Integers.rotateRight(iRotateRight37, 17) + (iRotateRight36 ^ i40);
            int iRotateRight39 = iRotateRight37 ^ Integers.rotateRight(iRotateRight38, 17);
            int i41 = (iRotateRight38 ^ i40) + iRotateRight39;
            int iRotateRight40 = iRotateRight39 ^ Integers.rotateRight(i41, 31);
            int iRotateRight41 = Integers.rotateRight(iRotateRight40, 24) + (i41 ^ i40);
            int iRotateRight42 = iRotateRight40 ^ Integers.rotateRight(iRotateRight41, 16);
            int i42 = iRotateRight41 ^ i40;
            int i43 = iArr2[c4];
            int iRotateRight43 = Integers.rotateRight(i19, 31) + i15;
            int iRotateRight44 = i19 ^ Integers.rotateRight(iRotateRight43, 24);
            int iRotateRight45 = Integers.rotateRight(iRotateRight44, 17) + (iRotateRight43 ^ i43);
            int iRotateRight46 = iRotateRight44 ^ Integers.rotateRight(iRotateRight45, 17);
            int i44 = (iRotateRight45 ^ i43) + iRotateRight46;
            int iRotateRight47 = iRotateRight46 ^ Integers.rotateRight(i44, 31);
            int iRotateRight48 = Integers.rotateRight(iRotateRight47, 24) + (i44 ^ i43);
            int iRotateRight49 = iRotateRight47 ^ Integers.rotateRight(iRotateRight48, 16);
            int i45 = iRotateRight48 ^ i43;
            int i46 = iArr2[c5];
            int iRotateRight50 = Integers.rotateRight(i20, 31) + i17;
            int iRotateRight51 = i20 ^ Integers.rotateRight(iRotateRight50, 24);
            int iRotateRight52 = Integers.rotateRight(iRotateRight51, 17) + (iRotateRight50 ^ i46);
            int iRotateRight53 = iRotateRight51 ^ Integers.rotateRight(iRotateRight52, 17);
            int i47 = (iRotateRight52 ^ i46) + iRotateRight53;
            int iRotateRight54 = iRotateRight53 ^ Integers.rotateRight(i47, 31);
            int iRotateRight55 = Integers.rotateRight(iRotateRight54, 24) + (i47 ^ i46);
            int iRotateRight56 = iRotateRight54 ^ Integers.rotateRight(iRotateRight55, 16);
            int i48 = iRotateRight55 ^ i46;
            int iELL = ELL(((i27 ^ i30) ^ i33) ^ i36);
            int iELL2 = ELL(((iRotateRight7 ^ iRotateRight14) ^ iRotateRight21) ^ iRotateRight28);
            int i49 = iRotateRight14 ^ iRotateRight42;
            int i50 = (i42 ^ i30) ^ iELL2;
            int i51 = (i45 ^ i33) ^ iELL2;
            int i52 = (iRotateRight21 ^ iRotateRight49) ^ iELL;
            int i53 = (i48 ^ i36) ^ iELL2;
            int i54 = (i27 ^ i39) ^ iELL2;
            i10 = (iRotateRight7 ^ iRotateRight35) ^ iELL;
            i21++;
            i8 = (iRotateRight56 ^ iRotateRight28) ^ iELL;
            i22 = iRotateRight7;
            i4 = i49 ^ iELL;
            i13 = i30;
            i5 = i51;
            i19 = iRotateRight21;
            i9 = i54;
            i3 = i50;
            i18 = iRotateRight14;
            i17 = i36;
            i6 = i52;
            c2 = c4;
            i11 = i27;
            i15 = i33;
            i7 = i53;
            i20 = iRotateRight28;
            c3 = c5;
        }
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[2] = i5;
        iArr[3] = i6;
        iArr[4] = i7;
        iArr[5] = i8;
        iArr[c2] = i9;
        iArr[c3] = i10;
        iArr[8] = i11;
        iArr[9] = i22;
        iArr[10] = i13;
        iArr[11] = i18;
        iArr[12] = i15;
        iArr[13] = i19;
        iArr[14] = i17;
        iArr[15] = i20;
    }

    public static void sparkle_opt8(int[] iArr, int i2) {
        int i3 = iArr[0];
        int i4 = iArr[1];
        char c2 = 2;
        int i5 = iArr[2];
        char c3 = 3;
        int i6 = iArr[3];
        char c4 = 4;
        int i7 = iArr[4];
        char c5 = 5;
        int i8 = iArr[5];
        int i9 = iArr[6];
        int i10 = iArr[7];
        int i11 = 0;
        while (i11 < i2) {
            int[] iArr2 = RCON;
            int i12 = i4 ^ iArr2[i11 & 7];
            int i13 = i6 ^ i11;
            int i14 = iArr2[0];
            char c6 = c2;
            int iRotateRight = Integers.rotateRight(i12, 31) + i3;
            char c7 = c3;
            int iRotateRight2 = i12 ^ Integers.rotateRight(iRotateRight, 24);
            char c8 = c4;
            int iRotateRight3 = Integers.rotateRight(iRotateRight2, 17) + (iRotateRight ^ i14);
            int iRotateRight4 = iRotateRight2 ^ Integers.rotateRight(iRotateRight3, 17);
            int i15 = (iRotateRight3 ^ i14) + iRotateRight4;
            int iRotateRight5 = iRotateRight4 ^ Integers.rotateRight(i15, 31);
            int iRotateRight6 = Integers.rotateRight(iRotateRight5, 24) + (i15 ^ i14);
            char c9 = c5;
            int iRotateRight7 = iRotateRight5 ^ Integers.rotateRight(iRotateRight6, 16);
            int i16 = iRotateRight6 ^ i14;
            int i17 = iArr2[1];
            int iRotateRight8 = Integers.rotateRight(i13, 31) + i5;
            int iRotateRight9 = i13 ^ Integers.rotateRight(iRotateRight8, 24);
            int iRotateRight10 = Integers.rotateRight(iRotateRight9, 17) + (iRotateRight8 ^ i17);
            int iRotateRight11 = iRotateRight9 ^ Integers.rotateRight(iRotateRight10, 17);
            int i18 = (iRotateRight10 ^ i17) + iRotateRight11;
            int iRotateRight12 = iRotateRight11 ^ Integers.rotateRight(i18, 31);
            int iRotateRight13 = Integers.rotateRight(iRotateRight12, 24) + (i18 ^ i17);
            int iRotateRight14 = iRotateRight12 ^ Integers.rotateRight(iRotateRight13, 16);
            int i19 = iRotateRight13 ^ i17;
            int i20 = iArr2[c6];
            int iRotateRight15 = Integers.rotateRight(i8, 31) + i7;
            int iRotateRight16 = i8 ^ Integers.rotateRight(iRotateRight15, 24);
            int iRotateRight17 = Integers.rotateRight(iRotateRight16, 17) + (iRotateRight15 ^ i20);
            int iRotateRight18 = iRotateRight16 ^ Integers.rotateRight(iRotateRight17, 17);
            int i21 = (iRotateRight17 ^ i20) + iRotateRight18;
            int iRotateRight19 = iRotateRight18 ^ Integers.rotateRight(i21, 31);
            int iRotateRight20 = Integers.rotateRight(iRotateRight19, 24) + (i21 ^ i20);
            int iRotateRight21 = iRotateRight19 ^ Integers.rotateRight(iRotateRight20, 16);
            int i22 = iArr2[c7];
            int iRotateRight22 = Integers.rotateRight(i10, 31) + i9;
            int iRotateRight23 = i10 ^ Integers.rotateRight(iRotateRight22, 24);
            int iRotateRight24 = Integers.rotateRight(iRotateRight23, 17) + (iRotateRight22 ^ i22);
            int iRotateRight25 = Integers.rotateRight(iRotateRight24, 17) ^ iRotateRight23;
            int i23 = (iRotateRight24 ^ i22) + iRotateRight25;
            int iRotateRight26 = Integers.rotateRight(i23, 31) ^ iRotateRight25;
            int iRotateRight27 = Integers.rotateRight(iRotateRight26, 24) + (i23 ^ i22);
            int iRotateRight28 = iRotateRight26 ^ Integers.rotateRight(iRotateRight27, 16);
            int iELL = ELL(i16 ^ i19);
            int iELL2 = ELL(iRotateRight7 ^ iRotateRight14);
            int i24 = ((iRotateRight27 ^ i22) ^ i19) ^ iELL2;
            int i25 = (iRotateRight28 ^ iRotateRight14) ^ iELL;
            int i26 = iELL ^ (iRotateRight21 ^ iRotateRight7);
            i11++;
            i8 = iRotateRight7;
            i4 = i25;
            i9 = i19;
            i10 = iRotateRight14;
            i6 = i26;
            i5 = ((iRotateRight20 ^ i20) ^ i16) ^ iELL2;
            c2 = c6;
            c4 = c8;
            c5 = c9;
            i7 = i16;
            i3 = i24;
            c3 = c7;
        }
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[c2] = i5;
        iArr[c3] = i6;
        iArr[c4] = i7;
        iArr[c5] = i8;
        iArr[6] = i9;
        iArr[7] = i10;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        finishAAD2(state);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getIVBytesSize() {
        return super.getIVBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getKeyBytesSize() {
        return super.getKeyBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ byte[] getMac() {
        return super.getMac();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getOutputSize(int i2) {
        return super.getOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getUpdateOutputSize(int i2) {
        return super.getUpdateOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void init(boolean z2, CipherParameters cipherParameters) {
        super.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void init(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        Pack.littleEndianToInt(bArr, 0, this.f9158k);
        Pack.littleEndianToInt(bArr2, 0, this.npub);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADByte(byte b2) {
        super.processAADByte(b2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADBytes(byte[] bArr, int i2, int i3) {
        super.processAADBytes(bArr, i2, i3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferAAD(byte[] bArr, int i2) {
        int i3 = 0;
        while (true) {
            int i4 = this.RATE_WORDS;
            if (i3 >= i4 / 2) {
                sparkle_opt(this.state, this.SPARKLE_STEPS_SLIM);
                return;
            }
            int i5 = (i4 / 2) + i3;
            int[] iArr = this.state;
            int i6 = iArr[i3];
            int i7 = iArr[i5];
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, (i3 * 4) + i2);
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, (i5 * 4) + i2);
            int[] iArr2 = this.state;
            int i8 = this.RATE_WORDS;
            iArr2[i3] = (iLittleEndianToInt ^ i7) ^ iArr2[i8 + i3];
            iArr2[i5] = ((i7 ^ i6) ^ iLittleEndianToInt2) ^ iArr2[i8 + (this.CAP_MASK & i5)];
            i3++;
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = 0;
        while (true) {
            int i5 = this.RATE_WORDS;
            if (i4 >= i5 / 2) {
                sparkle_opt(this.state, this.SPARKLE_STEPS_SLIM);
                this.encrypted = true;
                return;
            }
            int i6 = (i5 / 2) + i4;
            int[] iArr = this.state;
            int i7 = iArr[i4];
            int i8 = iArr[i6];
            int i9 = i4 * 4;
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, i2 + i9);
            int i10 = i6 * 4;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, i2 + i10);
            int[] iArr2 = this.state;
            int i11 = this.RATE_WORDS;
            iArr2[i4] = ((i7 ^ i8) ^ iLittleEndianToInt) ^ iArr2[i11 + i4];
            iArr2[i6] = (i7 ^ iLittleEndianToInt2) ^ iArr2[i11 + (this.CAP_MASK & i6)];
            Pack.intToLittleEndian(iLittleEndianToInt ^ i7, bArr2, i3 + i9);
            Pack.intToLittleEndian(iLittleEndianToInt2 ^ i8, bArr2, i3 + i10);
            i4++;
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = 0;
        while (true) {
            int i5 = this.RATE_WORDS;
            if (i4 >= i5 / 2) {
                sparkle_opt(this.state, this.SPARKLE_STEPS_SLIM);
                this.encrypted = true;
                return;
            }
            int i6 = (i5 / 2) + i4;
            int[] iArr = this.state;
            int i7 = iArr[i4];
            int i8 = iArr[i6];
            int i9 = i4 * 4;
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, i2 + i9);
            int i10 = i6 * 4;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, i2 + i10);
            int[] iArr2 = this.state;
            int i11 = this.RATE_WORDS;
            iArr2[i4] = (i8 ^ iLittleEndianToInt) ^ iArr2[i11 + i4];
            iArr2[i6] = ((i7 ^ i8) ^ iLittleEndianToInt2) ^ iArr2[i11 + (this.CAP_MASK & i6)];
            Pack.intToLittleEndian(iLittleEndianToInt ^ i7, bArr2, i3 + i9);
            Pack.intToLittleEndian(iLittleEndianToInt2 ^ i8, bArr2, i3 + i10);
            i4++;
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processByte(byte b2, byte[] bArr, int i2) throws DataLengthException {
        return super.processByte(b2, bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws DataLengthException {
        return super.processBytes(bArr, i2, i3, bArr2, i4);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalAAD() {
        int i2 = this.m_aadPos;
        int i3 = this.BlockSize;
        int i4 = 0;
        if (i2 < i3) {
            int[] iArr = this.state;
            int i5 = this.STATE_WORDS - 1;
            iArr[i5] = iArr[i5] ^ this._A0;
            byte[] bArr = this.m_aad;
            int i6 = i2 + 1;
            this.m_aadPos = i6;
            bArr[i2] = -128;
            Arrays.fill(bArr, i6, i3, (byte) 0);
        } else {
            int[] iArr2 = this.state;
            int i7 = this.STATE_WORDS - 1;
            iArr2[i7] = iArr2[i7] ^ this._A1;
        }
        while (true) {
            int i8 = this.RATE_WORDS;
            if (i4 >= i8 / 2) {
                sparkle_opt(this.state, this.SPARKLE_STEPS_BIG);
                return;
            }
            int i9 = (i8 / 2) + i4;
            int[] iArr3 = this.state;
            int i10 = iArr3[i4];
            int i11 = iArr3[i9];
            int iLittleEndianToInt = Pack.littleEndianToInt(this.m_aad, i4 * 4);
            int iLittleEndianToInt2 = Pack.littleEndianToInt(this.m_aad, i9 * 4);
            int[] iArr4 = this.state;
            int i12 = this.RATE_WORDS;
            iArr4[i4] = (iLittleEndianToInt ^ i11) ^ iArr4[i12 + i4];
            iArr4[i9] = ((i11 ^ i10) ^ iLittleEndianToInt2) ^ iArr4[i12 + (this.CAP_MASK & i9)];
            i4++;
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        int i3;
        if (this.encrypted || this.m_bufPos > 0) {
            int[] iArr = this.state;
            int i4 = this.STATE_WORDS - 1;
            iArr[i4] = iArr[i4] ^ (this.m_bufPos < this.IV_SIZE ? this._M2 : this._M3);
            int[] iArr2 = new int[this.RATE_WORDS];
            int i5 = 0;
            while (true) {
                i3 = this.m_bufPos;
                if (i5 >= i3) {
                    break;
                }
                int i6 = i5 >>> 2;
                iArr2[i6] = iArr2[i6] | ((this.m_buf[i5] & 255) << ((i5 & 3) << 3));
                i5++;
            }
            if (i3 < this.IV_SIZE) {
                if (!this.forEncryption) {
                    int i7 = (i3 & 3) << 3;
                    int i8 = i3 >>> 2;
                    int i9 = iArr2[i8];
                    int[] iArr3 = this.state;
                    iArr2[i8] = ((iArr3[i3 >>> 2] >>> i7) << i7) | i9;
                    int i10 = (i3 >>> 2) + 1;
                    System.arraycopy(iArr3, i10, iArr2, i10, this.RATE_WORDS - i10);
                }
                int i11 = this.m_bufPos;
                int i12 = i11 >>> 2;
                iArr2[i12] = (128 << ((i11 & 3) << 3)) ^ iArr2[i12];
            }
            int i13 = 0;
            while (true) {
                int i14 = this.RATE_WORDS;
                if (i13 >= i14 / 2) {
                    break;
                }
                int i15 = (i14 / 2) + i13;
                int[] iArr4 = this.state;
                int i16 = iArr4[i13];
                int i17 = iArr4[i15];
                if (this.forEncryption) {
                    iArr4[i13] = (iArr2[i13] ^ i17) ^ iArr4[i14 + i13];
                    iArr4[i15] = iArr4[i14 + (this.CAP_MASK & i15)] ^ ((i16 ^ i17) ^ iArr2[i15]);
                } else {
                    iArr4[i13] = ((i16 ^ i17) ^ iArr2[i13]) ^ iArr4[i14 + i13];
                    iArr4[i15] = iArr4[i14 + (this.CAP_MASK & i15)] ^ (iArr2[i15] ^ i16);
                }
                iArr2[i13] = iArr2[i13] ^ i16;
                iArr2[i15] = iArr2[i15] ^ i17;
                i13++;
            }
            int i18 = 0;
            while (i18 < this.m_bufPos) {
                bArr[i2] = (byte) (iArr2[i18 >>> 2] >>> ((i18 & 3) << 3));
                i18++;
                i2++;
            }
            sparkle_opt(this.state, this.SPARKLE_STEPS_BIG);
        }
        for (int i19 = 0; i19 < this.KEY_WORDS; i19++) {
            int[] iArr5 = this.state;
            int i20 = this.RATE_WORDS + i19;
            iArr5[i20] = iArr5[i20] ^ this.f9158k[i19];
        }
        Pack.intToLittleEndian(this.state, this.RATE_WORDS, this.TAG_WORDS, this.mac, 0);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        this.encrypted = false;
        System.arraycopy(this.npub, 0, this.state, 0, this.RATE_WORDS);
        System.arraycopy(this.f9158k, 0, this.state, this.RATE_WORDS, this.KEY_WORDS);
        sparkle_opt(this.state, this.SPARKLE_STEPS_BIG);
        super.reset(z2);
    }
}
