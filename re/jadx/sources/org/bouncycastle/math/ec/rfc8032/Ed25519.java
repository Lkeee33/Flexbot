package org.bouncycastle.math.ec.rfc8032;

import androidx.media3.common.C;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.common.base.Ascii;
import java.security.SecureRandom;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.math.ec.rfc7748.X25519;
import org.bouncycastle.math.ec.rfc7748.X25519Field;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Ed25519 {
    private static final int COORD_INTS = 8;
    private static final int POINT_BYTES = 32;
    private static final int PRECOMP_BLOCKS = 8;
    private static final int PRECOMP_MASK = 7;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_RANGE = 256;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_TEETH = 4;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 32;
    private static final int SCALAR_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private static final int WNAF_WIDTH_128 = 4;
    private static final int WNAF_WIDTH_BASE = 6;
    private static final byte[] DOM2_PREFIX = {83, 105, 103, 69, ISOFileInfo.FMD_BYTE, ISO7816.INS_INCREASE, 53, 53, 49, 57, 32, 110, ISOFileInfo.FCI_BYTE, 32, 69, ISOFileInfo.FMD_BYTE, ISO7816.INS_INCREASE, 53, 53, 49, 57, 32, 99, ISOFileInfo.FCI_BYTE, 108, 108, 105, 115, 105, ISOFileInfo.FCI_BYTE, 110, 115};
    private static final int[] P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] ORDER8_y1 = {1886001095, 1339575613, 1980447930, 258412557, -95215574, -959694548, 2013120334, 2047061138};
    private static final int[] ORDER8_y2 = {-1886001114, -1339575614, -1980447931, -258412558, 95215573, 959694547, -2013120335, 100422509};
    private static final int[] B_x = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    private static final int[] B_y = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    private static final int[] B128_x = {12052516, 1174424, 4087752, 38672185, 20040971, 21899680, 55468344, 20105554, 66708015, 9981791};
    private static final int[] B128_y = {66430571, 45040722, 4842939, 15895846, 18981244, 46308410, 4697481, 8903007, 53646190, 12474675};
    private static final int[] C_d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    private static final int[] C_d2 = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    private static final int[] C_d4 = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    private static final Object PRECOMP_LOCK = new Object();
    private static PointPrecomp[] PRECOMP_BASE_WNAF = null;
    private static PointPrecomp[] PRECOMP_BASE128_WNAF = null;
    private static int[] PRECOMP_BASE_COMB = null;

    public static final class Algorithm {
        public static final int Ed25519 = 0;
        public static final int Ed25519ctx = 1;
        public static final int Ed25519ph = 2;
    }

    public static class F extends X25519Field {
        private F() {
        }
    }

    public static class PointAccum {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int[] f9365u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int[] f9366v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f9367x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f9368y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int[] f9369z;

        private PointAccum() {
            this.f9367x = X25519Field.create();
            this.f9368y = X25519Field.create();
            this.f9369z = X25519Field.create();
            this.f9365u = X25519Field.create();
            this.f9366v = X25519Field.create();
        }
    }

    public static class PointAffine {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f9370x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f9371y;

        private PointAffine() {
            this.f9370x = X25519Field.create();
            this.f9371y = X25519Field.create();
        }
    }

    public static class PointExtended {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int[] f9372t;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f9373x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f9374y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int[] f9375z;

        private PointExtended() {
            this.f9373x = X25519Field.create();
            this.f9374y = X25519Field.create();
            this.f9375z = X25519Field.create();
            this.f9372t = X25519Field.create();
        }
    }

    public static class PointPrecomp {
        int[] xyd;
        int[] ymx_h;
        int[] ypx_h;

        private PointPrecomp() {
            this.ymx_h = X25519Field.create();
            this.ypx_h = X25519Field.create();
            this.xyd = X25519Field.create();
        }
    }

    public static class PointPrecompZ {
        int[] xyd;
        int[] ymx_h;
        int[] ypx_h;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int[] f9376z;

        private PointPrecompZ() {
            this.ymx_h = X25519Field.create();
            this.ypx_h = X25519Field.create();
            this.xyd = X25519Field.create();
            this.f9376z = X25519Field.create();
        }
    }

    public static class PointTemp {
        int[] r0;
        int[] r1;

        private PointTemp() {
            this.r0 = X25519Field.create();
            this.r1 = X25519Field.create();
        }
    }

    public static final class PublicPoint {
        final int[] data;

        public PublicPoint(int[] iArr) {
            this.data = iArr;
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        Scalar25519.decode(bArr, iArr);
        int[] iArr2 = new int[8];
        Scalar25519.decode(bArr2, iArr2);
        int[] iArr3 = new int[8];
        Scalar25519.decode(bArr3, iArr3);
        Nat256.mulAddTo(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        Codec.encode32(iArr, 0, 16, bArr4, 0);
        return Scalar25519.reduce512(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr, byte b2) {
        if (bArr == null && b2 == 0) {
            return true;
        }
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(PointAccum pointAccum) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        X25519Field.sqr(pointAccum.f9367x, iArrCreate2);
        X25519Field.sqr(pointAccum.f9368y, iArrCreate3);
        X25519Field.sqr(pointAccum.f9369z, iArrCreate4);
        X25519Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X25519Field.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.sqr(iArrCreate4, iArrCreate4);
        X25519Field.mul(iArrCreate, C_d, iArrCreate);
        X25519Field.add(iArrCreate, iArrCreate4, iArrCreate);
        X25519Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X25519Field.normalize(iArrCreate);
        X25519Field.normalize(iArrCreate3);
        X25519Field.normalize(iArrCreate4);
        return X25519Field.isZero(iArrCreate) & (~X25519Field.isZero(iArrCreate3)) & (~X25519Field.isZero(iArrCreate4));
    }

    private static int checkPoint(PointAffine pointAffine) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        X25519Field.sqr(pointAffine.f9370x, iArrCreate2);
        X25519Field.sqr(pointAffine.f9371y, iArrCreate3);
        X25519Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X25519Field.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        X25519Field.mul(iArrCreate, C_d, iArrCreate);
        X25519Field.addOne(iArrCreate);
        X25519Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X25519Field.normalize(iArrCreate);
        X25519Field.normalize(iArrCreate3);
        return X25519Field.isZero(iArrCreate) & (~X25519Field.isZero(iArrCreate3));
    }

    private static boolean checkPointFullVar(byte[] bArr) {
        int iDecode32 = Codec.decode32(bArr, 28) & Integer.MAX_VALUE;
        int i2 = P[7] ^ iDecode32;
        int i3 = ORDER8_y1[7] ^ iDecode32;
        int i4 = ORDER8_y2[7] ^ iDecode32;
        for (int i5 = 6; i5 > 0; i5--) {
            int iDecode33 = Codec.decode32(bArr, i5 * 4);
            iDecode32 |= iDecode33;
            i2 |= P[i5] ^ iDecode33;
            i3 |= ORDER8_y1[i5] ^ iDecode33;
            i4 |= iDecode33 ^ ORDER8_y2[i5];
        }
        int iDecode34 = Codec.decode32(bArr, 0);
        if (iDecode32 == 0 && iDecode34 - Integer.MIN_VALUE <= -2147483647) {
            return false;
        }
        if (i2 == 0 && Integer.MIN_VALUE + iDecode34 >= P[0] - C.RATE_UNSET_INT) {
            return false;
        }
        return (((ORDER8_y1[0] ^ iDecode34) | i3) != 0) & (((iDecode34 ^ ORDER8_y2[0]) | i4) != 0);
    }

    private static boolean checkPointOrderVar(PointAffine pointAffine) {
        PointAccum pointAccum = new PointAccum();
        scalarMultOrderVar(pointAffine, pointAccum);
        return normalizeToNeutralElementVar(pointAccum);
    }

    private static boolean checkPointVar(byte[] bArr) {
        int iDecode32 = Codec.decode32(bArr, 28) & Integer.MAX_VALUE;
        int[] iArr = P;
        if (iDecode32 < iArr[7]) {
            return true;
        }
        int[] iArr2 = new int[8];
        Codec.decode32(bArr, 0, iArr2, 0, 8);
        iArr2[7] = iArr2[7] & Integer.MAX_VALUE;
        return !Nat256.gte(iArr2, iArr);
    }

    private static byte[] copy(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    private static Digest createDigest() {
        SHA512Digest sHA512Digest = new SHA512Digest();
        if (sHA512Digest.getDigestSize() == 64) {
            return sHA512Digest;
        }
        throw new IllegalStateException();
    }

    public static Digest createPrehash() {
        return createDigest();
    }

    private static boolean decodePointVar(byte[] bArr, boolean z2, PointAffine pointAffine) {
        int i2 = (bArr[31] & 128) >>> 7;
        X25519Field.decode(bArr, pointAffine.f9371y);
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        X25519Field.sqr(pointAffine.f9371y, iArrCreate);
        X25519Field.mul(C_d, iArrCreate, iArrCreate2);
        X25519Field.subOne(iArrCreate);
        X25519Field.addOne(iArrCreate2);
        if (!X25519Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointAffine.f9370x)) {
            return false;
        }
        X25519Field.normalize(pointAffine.f9370x);
        if (i2 == 1 && X25519Field.isZeroVar(pointAffine.f9370x)) {
            return false;
        }
        int[] iArr = pointAffine.f9370x;
        if (z2 ^ (i2 != (iArr[0] & 1))) {
            X25519Field.negate(iArr, iArr);
            X25519Field.normalize(pointAffine.f9370x);
        }
        return true;
    }

    private static void dom2(Digest digest, byte b2, byte[] bArr) {
        byte[] bArr2 = DOM2_PREFIX;
        int length = bArr2.length;
        int i2 = length + 2;
        int length2 = bArr.length + i2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b2;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i2, bArr.length);
        digest.update(bArr3, 0, length2);
    }

    private static void encodePoint(PointAffine pointAffine, byte[] bArr, int i2) {
        X25519Field.encode(pointAffine.f9371y, bArr, i2);
        int i3 = i2 + 31;
        bArr[i3] = (byte) (((pointAffine.f9370x[0] & 1) << 7) | bArr[i3]);
    }

    public static void encodePublicPoint(PublicPoint publicPoint, byte[] bArr, int i2) {
        X25519Field.encode(publicPoint.data, 10, bArr, i2);
        int i3 = i2 + 31;
        bArr[i3] = (byte) (((publicPoint.data[0] & 1) << 7) | bArr[i3]);
    }

    private static int encodeResult(PointAccum pointAccum, byte[] bArr, int i2) {
        PointAffine pointAffine = new PointAffine();
        normalizeToAffine(pointAccum, pointAffine);
        int iCheckPoint = checkPoint(pointAffine);
        encodePoint(pointAffine, bArr, i2);
        return iCheckPoint;
    }

    private static PublicPoint exportPoint(PointAffine pointAffine) {
        int[] iArr = new int[20];
        X25519Field.copy(pointAffine.f9370x, 0, iArr, 0);
        X25519Field.copy(pointAffine.f9371y, 0, iArr, 10);
        return new PublicPoint(iArr);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    public static PublicPoint generatePublicKey(byte[] bArr, int i2) {
        Digest digestCreateDigest = createDigest();
        byte[] bArr2 = new byte[64];
        digestCreateDigest.update(bArr, i2, 32);
        digestCreateDigest.doFinal(bArr2, 0);
        byte[] bArr3 = new byte[32];
        pruneScalar(bArr2, 0, bArr3);
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr3, pointAccum);
        PointAffine pointAffine = new PointAffine();
        normalizeToAffine(pointAccum, pointAffine);
        if (checkPoint(pointAffine) != 0) {
            return exportPoint(pointAffine);
        }
        throw new IllegalStateException();
    }

    public static void generatePublicKey(byte[] bArr, int i2, byte[] bArr2, int i3) {
        Digest digestCreateDigest = createDigest();
        byte[] bArr3 = new byte[64];
        digestCreateDigest.update(bArr, i2, 32);
        digestCreateDigest.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i3);
    }

    private static int getWindow4(int[] iArr, int i2) {
        return (iArr[i2 >>> 3] >>> ((i2 & 7) << 2)) & 15;
    }

    private static void groupCombBits(int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = Interleave.shuffle2(iArr[i2]);
        }
    }

    private static void implSign(Digest digest, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, byte b2, byte[] bArr5, int i3, int i4, byte[] bArr6, int i5) {
        if (bArr4 != null) {
            dom2(digest, b2, bArr4);
        }
        digest.update(bArr, 32, 32);
        digest.update(bArr5, i3, i4);
        digest.doFinal(bArr, 0);
        byte[] bArrReduce512 = Scalar25519.reduce512(bArr);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArrReduce512, bArr7, 0);
        if (bArr4 != null) {
            dom2(digest, b2, bArr4);
        }
        digest.update(bArr7, 0, 32);
        digest.update(bArr3, i2, 32);
        digest.update(bArr5, i3, i4);
        digest.doFinal(bArr, 0);
        byte[] bArrCalculateS = calculateS(bArrReduce512, Scalar25519.reduce512(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i5, 32);
        System.arraycopy(bArrCalculateS, 0, bArr6, i5 + 32, 32);
    }

    private static void implSign(byte[] bArr, int i2, byte[] bArr2, byte b2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        if (!checkContextVar(bArr2, b2)) {
            throw new IllegalArgumentException("ctx");
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[64];
        digestCreateDigest.update(bArr, i2, 32);
        digestCreateDigest.doFinal(bArr5, 0);
        byte[] bArr6 = new byte[32];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(digestCreateDigest, bArr5, bArr6, bArr7, 0, bArr2, b2, bArr3, i3, i4, bArr4, i5);
    }

    private static void implSign(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte b2, byte[] bArr4, int i4, int i5, byte[] bArr5, int i6) {
        if (!checkContextVar(bArr3, b2)) {
            throw new IllegalArgumentException("ctx");
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr6 = new byte[64];
        digestCreateDigest.update(bArr, i2, 32);
        digestCreateDigest.doFinal(bArr6, 0);
        byte[] bArr7 = new byte[32];
        pruneScalar(bArr6, 0, bArr7);
        implSign(digestCreateDigest, bArr6, bArr7, bArr2, i3, bArr3, b2, bArr4, i4, i5, bArr5, i6);
    }

    private static boolean implVerify(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte b2, byte[] bArr3, int i3, int i4) {
        if (!checkContextVar(bArr2, b2)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrCopy = copy(bArr, i2, 32);
        byte[] bArrCopy2 = copy(bArr, i2 + 32, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!Scalar25519.checkVar(bArrCopy2, iArr)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArrCopy, true, pointAffine)) {
            return false;
        }
        PointAffine pointAffine2 = new PointAffine();
        X25519Field.negate(publicPoint.data, pointAffine2.f9370x);
        X25519Field.copy(publicPoint.data, 10, pointAffine2.f9371y, 0);
        byte[] bArr4 = new byte[32];
        encodePublicPoint(publicPoint, bArr4, 0);
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[64];
        if (bArr2 != null) {
            dom2(digestCreateDigest, b2, bArr2);
        }
        digestCreateDigest.update(bArrCopy, 0, 32);
        digestCreateDigest.update(bArr4, 0, 32);
        digestCreateDigest.update(bArr3, i3, i4);
        digestCreateDigest.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        Scalar25519.decode(Scalar25519.reduce512(bArr5), iArr2);
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        if (!Scalar25519.reduceBasisVar(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        Scalar25519.multiply128Var(iArr, iArr4, iArr);
        PointAccum pointAccum = new PointAccum();
        scalarMultStraus128Var(iArr, iArr3, pointAffine2, iArr4, pointAffine, pointAccum);
        return normalizeToNeutralElementVar(pointAccum);
    }

    private static boolean implVerify(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte b2, byte[] bArr4, int i4, int i5) {
        if (!checkContextVar(bArr3, b2)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrCopy = copy(bArr, i2, 32);
        byte[] bArrCopy2 = copy(bArr, i2 + 32, 32);
        byte[] bArrCopy3 = copy(bArr2, i3, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!Scalar25519.checkVar(bArrCopy2, iArr) || !checkPointFullVar(bArrCopy3)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArrCopy, true, pointAffine)) {
            return false;
        }
        PointAffine pointAffine2 = new PointAffine();
        if (!decodePointVar(bArrCopy3, true, pointAffine2)) {
            return false;
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[64];
        if (bArr3 != null) {
            dom2(digestCreateDigest, b2, bArr3);
        }
        digestCreateDigest.update(bArrCopy, 0, 32);
        digestCreateDigest.update(bArrCopy3, 0, 32);
        digestCreateDigest.update(bArr4, i4, i5);
        digestCreateDigest.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        Scalar25519.decode(Scalar25519.reduce512(bArr5), iArr2);
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        if (!Scalar25519.reduceBasisVar(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        Scalar25519.multiply128Var(iArr, iArr4, iArr);
        PointAccum pointAccum = new PointAccum();
        scalarMultStraus128Var(iArr, iArr3, pointAffine2, iArr4, pointAffine, pointAccum);
        return normalizeToNeutralElementVar(pointAccum);
    }

    private static void invertDoubleZs(PointExtended[] pointExtendedArr) {
        int length = pointExtendedArr.length;
        int[] iArrCreateTable = X25519Field.createTable(length);
        int[] iArrCreate = X25519Field.create();
        X25519Field.copy(pointExtendedArr[0].f9375z, 0, iArrCreate, 0);
        X25519Field.copy(iArrCreate, 0, iArrCreateTable, 0);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= length) {
                break;
            }
            X25519Field.mul(iArrCreate, pointExtendedArr[i3].f9375z, iArrCreate);
            X25519Field.copy(iArrCreate, 0, iArrCreateTable, i3 * 10);
            i2 = i3;
        }
        X25519Field.add(iArrCreate, iArrCreate, iArrCreate);
        X25519Field.invVar(iArrCreate, iArrCreate);
        int[] iArrCreate2 = X25519Field.create();
        while (i2 > 0) {
            int i4 = i2 - 1;
            X25519Field.copy(iArrCreateTable, i4 * 10, iArrCreate2, 0);
            X25519Field.mul(iArrCreate2, iArrCreate, iArrCreate2);
            X25519Field.mul(iArrCreate, pointExtendedArr[i2].f9375z, iArrCreate);
            X25519Field.copy(iArrCreate2, 0, pointExtendedArr[i2].f9375z, 0);
            i2 = i4;
        }
        X25519Field.copy(iArrCreate, 0, pointExtendedArr[0].f9375z, 0);
    }

    private static void normalizeToAffine(PointAccum pointAccum, PointAffine pointAffine) {
        X25519Field.inv(pointAccum.f9369z, pointAffine.f9371y);
        X25519Field.mul(pointAffine.f9371y, pointAccum.f9367x, pointAffine.f9370x);
        int[] iArr = pointAffine.f9371y;
        X25519Field.mul(iArr, pointAccum.f9368y, iArr);
        X25519Field.normalize(pointAffine.f9370x);
        X25519Field.normalize(pointAffine.f9371y);
    }

    private static boolean normalizeToNeutralElementVar(PointAccum pointAccum) {
        X25519Field.normalize(pointAccum.f9367x);
        X25519Field.normalize(pointAccum.f9368y);
        X25519Field.normalize(pointAccum.f9369z);
        return X25519Field.isZeroVar(pointAccum.f9367x) && !X25519Field.isZeroVar(pointAccum.f9368y) && X25519Field.areEqualVar(pointAccum.f9368y, pointAccum.f9369z);
    }

    private static void pointAdd(PointExtended pointExtended, PointExtended pointExtended2, PointExtended pointExtended3, PointTemp pointTemp) {
        int[] iArr = pointExtended3.f9373x;
        int[] iArr2 = pointExtended3.f9374y;
        int[] iArr3 = pointTemp.r0;
        int[] iArr4 = pointTemp.r1;
        X25519Field.apm(pointExtended.f9374y, pointExtended.f9373x, iArr2, iArr);
        X25519Field.apm(pointExtended2.f9374y, pointExtended2.f9373x, iArr4, iArr3);
        X25519Field.mul(iArr, iArr3, iArr);
        X25519Field.mul(iArr2, iArr4, iArr2);
        X25519Field.mul(pointExtended.f9372t, pointExtended2.f9372t, iArr3);
        X25519Field.mul(iArr3, C_d2, iArr3);
        int[] iArr5 = pointExtended.f9375z;
        X25519Field.add(iArr5, iArr5, iArr4);
        X25519Field.mul(iArr4, pointExtended2.f9375z, iArr4);
        X25519Field.apm(iArr2, iArr, iArr2, iArr);
        X25519Field.apm(iArr4, iArr3, iArr4, iArr3);
        X25519Field.mul(iArr, iArr2, pointExtended3.f9372t);
        X25519Field.mul(iArr3, iArr4, pointExtended3.f9375z);
        X25519Field.mul(iArr, iArr3, pointExtended3.f9373x);
        X25519Field.mul(iArr2, iArr4, pointExtended3.f9374y);
    }

    private static void pointAdd(PointPrecomp pointPrecomp, PointAccum pointAccum, PointTemp pointTemp) {
        int[] iArr = pointAccum.f9367x;
        int[] iArr2 = pointAccum.f9368y;
        int[] iArr3 = pointTemp.r0;
        int[] iArr4 = pointAccum.f9365u;
        int[] iArr5 = pointAccum.f9366v;
        X25519Field.apm(iArr2, iArr, iArr2, iArr);
        X25519Field.mul(iArr, pointPrecomp.ymx_h, iArr);
        X25519Field.mul(iArr2, pointPrecomp.ypx_h, iArr2);
        X25519Field.mul(pointAccum.f9365u, pointAccum.f9366v, iArr3);
        X25519Field.mul(iArr3, pointPrecomp.xyd, iArr3);
        X25519Field.apm(iArr2, iArr, iArr5, iArr4);
        X25519Field.apm(pointAccum.f9369z, iArr3, iArr2, iArr);
        X25519Field.mul(iArr, iArr2, pointAccum.f9369z);
        X25519Field.mul(iArr, iArr4, pointAccum.f9367x);
        X25519Field.mul(iArr2, iArr5, pointAccum.f9368y);
    }

    private static void pointAdd(PointPrecompZ pointPrecompZ, PointAccum pointAccum, PointTemp pointTemp) {
        int[] iArr = pointAccum.f9367x;
        int[] iArr2 = pointAccum.f9368y;
        int[] iArr3 = pointTemp.r0;
        int[] iArr4 = pointAccum.f9369z;
        int[] iArr5 = pointAccum.f9365u;
        int[] iArr6 = pointAccum.f9366v;
        X25519Field.apm(iArr2, iArr, iArr2, iArr);
        X25519Field.mul(iArr, pointPrecompZ.ymx_h, iArr);
        X25519Field.mul(iArr2, pointPrecompZ.ypx_h, iArr2);
        X25519Field.mul(pointAccum.f9365u, pointAccum.f9366v, iArr3);
        X25519Field.mul(iArr3, pointPrecompZ.xyd, iArr3);
        X25519Field.mul(pointAccum.f9369z, pointPrecompZ.f9376z, iArr4);
        X25519Field.apm(iArr2, iArr, iArr6, iArr5);
        X25519Field.apm(iArr4, iArr3, iArr2, iArr);
        X25519Field.mul(iArr, iArr2, pointAccum.f9369z);
        X25519Field.mul(iArr, iArr5, pointAccum.f9367x);
        X25519Field.mul(iArr2, iArr6, pointAccum.f9368y);
    }

    private static void pointAddVar(boolean z2, PointPrecomp pointPrecomp, PointAccum pointAccum, PointTemp pointTemp) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = pointAccum.f9367x;
        int[] iArr4 = pointAccum.f9368y;
        int[] iArr5 = pointTemp.r0;
        int[] iArr6 = pointAccum.f9365u;
        int[] iArr7 = pointAccum.f9366v;
        if (z2) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        X25519Field.apm(iArr4, iArr3, iArr4, iArr3);
        X25519Field.mul(iArr, pointPrecomp.ymx_h, iArr);
        X25519Field.mul(iArr2, pointPrecomp.ypx_h, iArr2);
        X25519Field.mul(pointAccum.f9365u, pointAccum.f9366v, iArr5);
        X25519Field.mul(iArr5, pointPrecomp.xyd, iArr5);
        X25519Field.apm(iArr4, iArr3, iArr7, iArr6);
        X25519Field.apm(pointAccum.f9369z, iArr5, iArr2, iArr);
        X25519Field.mul(iArr3, iArr4, pointAccum.f9369z);
        X25519Field.mul(iArr3, iArr6, pointAccum.f9367x);
        X25519Field.mul(iArr4, iArr7, pointAccum.f9368y);
    }

    private static void pointAddVar(boolean z2, PointPrecompZ pointPrecompZ, PointAccum pointAccum, PointTemp pointTemp) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = pointAccum.f9367x;
        int[] iArr4 = pointAccum.f9368y;
        int[] iArr5 = pointTemp.r0;
        int[] iArr6 = pointAccum.f9369z;
        int[] iArr7 = pointAccum.f9365u;
        int[] iArr8 = pointAccum.f9366v;
        if (z2) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        X25519Field.apm(iArr4, iArr3, iArr4, iArr3);
        X25519Field.mul(iArr, pointPrecompZ.ymx_h, iArr);
        X25519Field.mul(iArr2, pointPrecompZ.ypx_h, iArr2);
        X25519Field.mul(pointAccum.f9365u, pointAccum.f9366v, iArr5);
        X25519Field.mul(iArr5, pointPrecompZ.xyd, iArr5);
        X25519Field.mul(pointAccum.f9369z, pointPrecompZ.f9376z, iArr6);
        X25519Field.apm(iArr4, iArr3, iArr8, iArr7);
        X25519Field.apm(iArr6, iArr5, iArr2, iArr);
        X25519Field.mul(iArr3, iArr4, pointAccum.f9369z);
        X25519Field.mul(iArr3, iArr7, pointAccum.f9367x);
        X25519Field.mul(iArr4, iArr8, pointAccum.f9368y);
    }

    private static void pointCopy(PointAccum pointAccum, PointExtended pointExtended) {
        X25519Field.copy(pointAccum.f9367x, 0, pointExtended.f9373x, 0);
        X25519Field.copy(pointAccum.f9368y, 0, pointExtended.f9374y, 0);
        X25519Field.copy(pointAccum.f9369z, 0, pointExtended.f9375z, 0);
        X25519Field.mul(pointAccum.f9365u, pointAccum.f9366v, pointExtended.f9372t);
    }

    private static void pointCopy(PointAffine pointAffine, PointExtended pointExtended) {
        X25519Field.copy(pointAffine.f9370x, 0, pointExtended.f9373x, 0);
        X25519Field.copy(pointAffine.f9371y, 0, pointExtended.f9374y, 0);
        X25519Field.one(pointExtended.f9375z);
        X25519Field.mul(pointAffine.f9370x, pointAffine.f9371y, pointExtended.f9372t);
    }

    private static void pointCopy(PointExtended pointExtended, PointPrecompZ pointPrecompZ) {
        X25519Field.apm(pointExtended.f9374y, pointExtended.f9373x, pointPrecompZ.ypx_h, pointPrecompZ.ymx_h);
        X25519Field.mul(pointExtended.f9372t, C_d2, pointPrecompZ.xyd);
        int[] iArr = pointExtended.f9375z;
        X25519Field.add(iArr, iArr, pointPrecompZ.f9376z);
    }

    private static void pointDouble(PointAccum pointAccum) {
        int[] iArr = pointAccum.f9367x;
        int[] iArr2 = pointAccum.f9368y;
        int[] iArr3 = pointAccum.f9369z;
        int[] iArr4 = pointAccum.f9365u;
        int[] iArr5 = pointAccum.f9366v;
        X25519Field.add(iArr, iArr2, iArr4);
        X25519Field.sqr(pointAccum.f9367x, iArr);
        X25519Field.sqr(pointAccum.f9368y, iArr2);
        X25519Field.sqr(pointAccum.f9369z, iArr3);
        X25519Field.add(iArr3, iArr3, iArr3);
        X25519Field.apm(iArr, iArr2, iArr5, iArr2);
        X25519Field.sqr(iArr4, iArr4);
        X25519Field.sub(iArr5, iArr4, iArr4);
        X25519Field.add(iArr3, iArr2, iArr);
        X25519Field.carry(iArr);
        X25519Field.mul(iArr, iArr2, pointAccum.f9369z);
        X25519Field.mul(iArr, iArr4, pointAccum.f9367x);
        X25519Field.mul(iArr2, iArr5, pointAccum.f9368y);
    }

    private static void pointLookup(int i2, int i3, PointPrecomp pointPrecomp) {
        int i4 = i2 * 240;
        for (int i5 = 0; i5 < 8; i5++) {
            int i6 = ((i5 ^ i3) - 1) >> 31;
            X25519Field.cmov(i6, PRECOMP_BASE_COMB, i4, pointPrecomp.ymx_h, 0);
            X25519Field.cmov(i6, PRECOMP_BASE_COMB, i4 + 10, pointPrecomp.ypx_h, 0);
            X25519Field.cmov(i6, PRECOMP_BASE_COMB, i4 + 20, pointPrecomp.xyd, 0);
            i4 += 30;
        }
    }

    private static void pointLookupZ(int[] iArr, int i2, int[] iArr2, PointPrecompZ pointPrecompZ) {
        int window4 = getWindow4(iArr, i2);
        int i3 = (window4 >>> 3) ^ 1;
        int i4 = (window4 ^ (-i3)) & 7;
        int i5 = 0;
        for (int i6 = 0; i6 < 8; i6++) {
            int i7 = ((i6 ^ i4) - 1) >> 31;
            X25519Field.cmov(i7, iArr2, i5, pointPrecompZ.ymx_h, 0);
            X25519Field.cmov(i7, iArr2, i5 + 10, pointPrecompZ.ypx_h, 0);
            X25519Field.cmov(i7, iArr2, i5 + 20, pointPrecompZ.xyd, 0);
            X25519Field.cmov(i7, iArr2, i5 + 30, pointPrecompZ.f9376z, 0);
            i5 += 40;
        }
        X25519Field.cswap(i3, pointPrecompZ.ymx_h, pointPrecompZ.ypx_h);
        X25519Field.cnegate(i3, pointPrecompZ.xyd);
    }

    private static void pointPrecompute(PointAffine pointAffine, PointExtended[] pointExtendedArr, int i2, int i3, PointTemp pointTemp) {
        PointExtended pointExtended = new PointExtended();
        pointExtendedArr[i2] = pointExtended;
        pointCopy(pointAffine, pointExtended);
        PointExtended pointExtended2 = new PointExtended();
        PointExtended pointExtended3 = pointExtendedArr[i2];
        pointAdd(pointExtended3, pointExtended3, pointExtended2, pointTemp);
        for (int i4 = 1; i4 < i3; i4++) {
            int i5 = i2 + i4;
            PointExtended pointExtended4 = pointExtendedArr[i5 - 1];
            PointExtended pointExtended5 = new PointExtended();
            pointExtendedArr[i5] = pointExtended5;
            pointAdd(pointExtended4, pointExtended2, pointExtended5, pointTemp);
        }
    }

    private static void pointPrecomputeZ(PointAffine pointAffine, PointPrecompZ[] pointPrecompZArr, int i2, PointTemp pointTemp) {
        PointExtended pointExtended = new PointExtended();
        pointCopy(pointAffine, pointExtended);
        PointExtended pointExtended2 = new PointExtended();
        pointAdd(pointExtended, pointExtended, pointExtended2, pointTemp);
        int i3 = 0;
        while (true) {
            PointPrecompZ pointPrecompZ = new PointPrecompZ();
            pointPrecompZArr[i3] = pointPrecompZ;
            pointCopy(pointExtended, pointPrecompZ);
            i3++;
            if (i3 == i2) {
                return;
            } else {
                pointAdd(pointExtended, pointExtended2, pointExtended, pointTemp);
            }
        }
    }

    private static int[] pointPrecomputeZ(PointAffine pointAffine, int i2, PointTemp pointTemp) {
        PointExtended pointExtended = new PointExtended();
        pointCopy(pointAffine, pointExtended);
        PointExtended pointExtended2 = new PointExtended();
        pointAdd(pointExtended, pointExtended, pointExtended2, pointTemp);
        PointPrecompZ pointPrecompZ = new PointPrecompZ();
        int[] iArrCreateTable = X25519Field.createTable(i2 * 4);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            pointCopy(pointExtended, pointPrecompZ);
            X25519Field.copy(pointPrecompZ.ymx_h, 0, iArrCreateTable, i3);
            X25519Field.copy(pointPrecompZ.ypx_h, 0, iArrCreateTable, i3 + 10);
            X25519Field.copy(pointPrecompZ.xyd, 0, iArrCreateTable, i3 + 20);
            X25519Field.copy(pointPrecompZ.f9376z, 0, iArrCreateTable, i3 + 30);
            i3 += 40;
            i4++;
            if (i4 == i2) {
                return iArrCreateTable;
            }
            pointAdd(pointExtended, pointExtended2, pointExtended, pointTemp);
        }
    }

    private static void pointSetNeutral(PointAccum pointAccum) {
        X25519Field.zero(pointAccum.f9367x);
        X25519Field.one(pointAccum.f9368y);
        X25519Field.one(pointAccum.f9369z);
        X25519Field.zero(pointAccum.f9365u);
        X25519Field.one(pointAccum.f9366v);
    }

    public static void precompute() {
        synchronized (PRECOMP_LOCK) {
            try {
                if (PRECOMP_BASE_COMB == null) {
                    PointExtended[] pointExtendedArr = new PointExtended[96];
                    PointTemp pointTemp = new PointTemp();
                    PointAffine pointAffine = new PointAffine();
                    int[] iArr = B_x;
                    int i2 = 0;
                    X25519Field.copy(iArr, 0, pointAffine.f9370x, 0);
                    int[] iArr2 = B_y;
                    X25519Field.copy(iArr2, 0, pointAffine.f9371y, 0);
                    pointPrecompute(pointAffine, pointExtendedArr, 0, 16, pointTemp);
                    PointAffine pointAffine2 = new PointAffine();
                    X25519Field.copy(B128_x, 0, pointAffine2.f9370x, 0);
                    X25519Field.copy(B128_y, 0, pointAffine2.f9371y, 0);
                    pointPrecompute(pointAffine2, pointExtendedArr, 16, 16, pointTemp);
                    PointAccum pointAccum = new PointAccum();
                    X25519Field.copy(iArr, 0, pointAccum.f9367x, 0);
                    X25519Field.copy(iArr2, 0, pointAccum.f9368y, 0);
                    X25519Field.one(pointAccum.f9369z);
                    X25519Field.copy(pointAccum.f9367x, 0, pointAccum.f9365u, 0);
                    X25519Field.copy(pointAccum.f9368y, 0, pointAccum.f9366v, 0);
                    int i3 = 4;
                    PointExtended[] pointExtendedArr2 = new PointExtended[4];
                    for (int i4 = 0; i4 < 4; i4++) {
                        pointExtendedArr2[i4] = new PointExtended();
                    }
                    PointExtended pointExtended = new PointExtended();
                    int i5 = 0;
                    int i6 = 32;
                    while (i5 < 8) {
                        int i7 = i6 + 1;
                        PointExtended pointExtended2 = new PointExtended();
                        pointExtendedArr[i6] = pointExtended2;
                        int i8 = i2;
                        while (i8 < i3) {
                            if (i8 == 0) {
                                pointCopy(pointAccum, pointExtended2);
                            } else {
                                pointCopy(pointAccum, pointExtended);
                                pointAdd(pointExtended2, pointExtended, pointExtended2, pointTemp);
                            }
                            pointDouble(pointAccum);
                            pointCopy(pointAccum, pointExtendedArr2[i8]);
                            if (i5 + i8 != 10) {
                                for (int i9 = 1; i9 < 8; i9++) {
                                    pointDouble(pointAccum);
                                }
                            }
                            i8++;
                            i3 = 4;
                        }
                        int[] iArr3 = pointExtended2.f9373x;
                        X25519Field.negate(iArr3, iArr3);
                        int[] iArr4 = pointExtended2.f9372t;
                        X25519Field.negate(iArr4, iArr4);
                        i6 = i7;
                        for (int i10 = 0; i10 < 3; i10++) {
                            int i11 = 1 << i10;
                            int i12 = 0;
                            while (i12 < i11) {
                                PointExtended pointExtended3 = new PointExtended();
                                pointExtendedArr[i6] = pointExtended3;
                                pointAdd(pointExtendedArr[i6 - i11], pointExtendedArr2[i10], pointExtended3, pointTemp);
                                i12++;
                                i6++;
                            }
                        }
                        i5++;
                        i3 = 4;
                        i2 = 0;
                    }
                    invertDoubleZs(pointExtendedArr);
                    PRECOMP_BASE_WNAF = new PointPrecomp[16];
                    for (int i13 = 0; i13 < 16; i13++) {
                        PointExtended pointExtended4 = pointExtendedArr[i13];
                        PointPrecomp[] pointPrecompArr = PRECOMP_BASE_WNAF;
                        PointPrecomp pointPrecomp = new PointPrecomp();
                        pointPrecompArr[i13] = pointPrecomp;
                        int[] iArr5 = pointExtended4.f9373x;
                        X25519Field.mul(iArr5, pointExtended4.f9375z, iArr5);
                        int[] iArr6 = pointExtended4.f9374y;
                        X25519Field.mul(iArr6, pointExtended4.f9375z, iArr6);
                        X25519Field.apm(pointExtended4.f9374y, pointExtended4.f9373x, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                        X25519Field.mul(pointExtended4.f9373x, pointExtended4.f9374y, pointPrecomp.xyd);
                        int[] iArr7 = pointPrecomp.xyd;
                        X25519Field.mul(iArr7, C_d4, iArr7);
                        X25519Field.normalize(pointPrecomp.ymx_h);
                        X25519Field.normalize(pointPrecomp.ypx_h);
                        X25519Field.normalize(pointPrecomp.xyd);
                    }
                    PRECOMP_BASE128_WNAF = new PointPrecomp[16];
                    for (int i14 = 0; i14 < 16; i14++) {
                        PointExtended pointExtended5 = pointExtendedArr[16 + i14];
                        PointPrecomp[] pointPrecompArr2 = PRECOMP_BASE128_WNAF;
                        PointPrecomp pointPrecomp2 = new PointPrecomp();
                        pointPrecompArr2[i14] = pointPrecomp2;
                        int[] iArr8 = pointExtended5.f9373x;
                        X25519Field.mul(iArr8, pointExtended5.f9375z, iArr8);
                        int[] iArr9 = pointExtended5.f9374y;
                        X25519Field.mul(iArr9, pointExtended5.f9375z, iArr9);
                        X25519Field.apm(pointExtended5.f9374y, pointExtended5.f9373x, pointPrecomp2.ypx_h, pointPrecomp2.ymx_h);
                        X25519Field.mul(pointExtended5.f9373x, pointExtended5.f9374y, pointPrecomp2.xyd);
                        int[] iArr10 = pointPrecomp2.xyd;
                        X25519Field.mul(iArr10, C_d4, iArr10);
                        X25519Field.normalize(pointPrecomp2.ymx_h);
                        X25519Field.normalize(pointPrecomp2.ypx_h);
                        X25519Field.normalize(pointPrecomp2.xyd);
                    }
                    PRECOMP_BASE_COMB = X25519Field.createTable(192);
                    PointPrecomp pointPrecomp3 = new PointPrecomp();
                    int i15 = 0;
                    for (int i16 = 32; i16 < 96; i16++) {
                        PointExtended pointExtended6 = pointExtendedArr[i16];
                        int[] iArr11 = pointExtended6.f9373x;
                        X25519Field.mul(iArr11, pointExtended6.f9375z, iArr11);
                        int[] iArr12 = pointExtended6.f9374y;
                        X25519Field.mul(iArr12, pointExtended6.f9375z, iArr12);
                        X25519Field.apm(pointExtended6.f9374y, pointExtended6.f9373x, pointPrecomp3.ypx_h, pointPrecomp3.ymx_h);
                        X25519Field.mul(pointExtended6.f9373x, pointExtended6.f9374y, pointPrecomp3.xyd);
                        int[] iArr13 = pointPrecomp3.xyd;
                        X25519Field.mul(iArr13, C_d4, iArr13);
                        X25519Field.normalize(pointPrecomp3.ymx_h);
                        X25519Field.normalize(pointPrecomp3.ypx_h);
                        X25519Field.normalize(pointPrecomp3.xyd);
                        X25519Field.copy(pointPrecomp3.ymx_h, 0, PRECOMP_BASE_COMB, i15);
                        X25519Field.copy(pointPrecomp3.ypx_h, 0, PRECOMP_BASE_COMB, i15 + 10);
                        X25519Field.copy(pointPrecomp3.xyd, 0, PRECOMP_BASE_COMB, i15 + 20);
                        i15 += 30;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i2, byte[] bArr2) {
        System.arraycopy(bArr, i2, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b2 = (byte) (bArr2[31] & 127);
        bArr2[31] = b2;
        bArr2[31] = (byte) (b2 | 64);
    }

    private static void scalarMult(byte[] bArr, PointAffine pointAffine, PointAccum pointAccum) {
        int[] iArr = new int[8];
        Scalar25519.decode(bArr, iArr);
        Scalar25519.toSignedDigits(256, iArr);
        PointPrecompZ pointPrecompZ = new PointPrecompZ();
        PointTemp pointTemp = new PointTemp();
        int[] iArrPointPrecomputeZ = pointPrecomputeZ(pointAffine, 8, pointTemp);
        pointSetNeutral(pointAccum);
        int i2 = 63;
        while (true) {
            pointLookupZ(iArr, i2, iArrPointPrecomputeZ, pointPrecompZ);
            pointAdd(pointPrecompZ, pointAccum, pointTemp);
            i2--;
            if (i2 < 0) {
                return;
            }
            for (int i3 = 0; i3 < 4; i3++) {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultBase(byte[] bArr, PointAccum pointAccum) {
        precompute();
        int[] iArr = new int[8];
        Scalar25519.decode(bArr, iArr);
        Scalar25519.toSignedDigits(256, iArr);
        groupCombBits(iArr);
        PointPrecomp pointPrecomp = new PointPrecomp();
        PointTemp pointTemp = new PointTemp();
        pointSetNeutral(pointAccum);
        int i2 = 28;
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (i4 < 8) {
                int i5 = iArr[i4] >>> i2;
                int i6 = (i5 >>> 3) & 1;
                pointLookup(i4, (i5 ^ (-i6)) & 7, pointPrecomp);
                int i7 = i3 ^ i6;
                X25519Field.cnegate(i7, pointAccum.f9367x);
                X25519Field.cnegate(i7, pointAccum.f9365u);
                pointAdd(pointPrecomp, pointAccum, pointTemp);
                i4++;
                i3 = i6;
            }
            i2 -= 4;
            if (i2 < 0) {
                X25519Field.cnegate(i3, pointAccum.f9367x);
                X25519Field.cnegate(i3, pointAccum.f9365u);
                return;
            }
            pointDouble(pointAccum);
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i2) {
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr, pointAccum);
        if (encodeResult(pointAccum, bArr2, i2) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void scalarMultBaseYZ(X25519.Friend friend, byte[] bArr, int i2, int[] iArr, int[] iArr2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by X25519");
        }
        byte[] bArr2 = new byte[32];
        pruneScalar(bArr, i2, bArr2);
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr2, pointAccum);
        if (checkPoint(pointAccum) == 0) {
            throw new IllegalStateException();
        }
        X25519Field.copy(pointAccum.f9368y, 0, iArr, 0);
        X25519Field.copy(pointAccum.f9369z, 0, iArr2, 0);
    }

    private static void scalarMultOrderVar(PointAffine pointAffine, PointAccum pointAccum) {
        byte[] bArr = new byte[ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY];
        Scalar25519.getOrderWnafVar(4, bArr);
        PointPrecompZ[] pointPrecompZArr = new PointPrecompZ[4];
        PointTemp pointTemp = new PointTemp();
        pointPrecomputeZ(pointAffine, pointPrecompZArr, 4, pointTemp);
        pointSetNeutral(pointAccum);
        int i2 = ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC;
        while (true) {
            byte b2 = bArr[i2];
            if (b2 != 0) {
                pointAddVar(b2 < 0, pointPrecompZArr[(b2 >> 1) ^ (b2 >> Ascii.US)], pointAccum, pointTemp);
            }
            i2--;
            if (i2 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultStraus128Var(int[] iArr, int[] iArr2, PointAffine pointAffine, int[] iArr3, PointAffine pointAffine2, PointAccum pointAccum) {
        int i2;
        precompute();
        byte[] bArr = new byte[256];
        int i3 = 128;
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[128];
        Wnaf.getSignedVar(iArr, 6, bArr);
        Wnaf.getSignedVar(iArr2, 4, bArr2);
        Wnaf.getSignedVar(iArr3, 4, bArr3);
        PointPrecompZ[] pointPrecompZArr = new PointPrecompZ[4];
        PointPrecompZ[] pointPrecompZArr2 = new PointPrecompZ[4];
        PointTemp pointTemp = new PointTemp();
        pointPrecomputeZ(pointAffine, pointPrecompZArr, 4, pointTemp);
        pointPrecomputeZ(pointAffine2, pointPrecompZArr2, 4, pointTemp);
        pointSetNeutral(pointAccum);
        while (true) {
            i2 = i3 - 1;
            if (i2 < 0 || (bArr[i2] | bArr[i3 + 127] | bArr2[i2] | bArr3[i2]) != 0) {
                break;
            } else {
                i3 = i2;
            }
        }
        while (i2 >= 0) {
            byte b2 = bArr[i2];
            if (b2 != 0) {
                pointAddVar(b2 < 0, PRECOMP_BASE_WNAF[(b2 >> 1) ^ (b2 >> Ascii.US)], pointAccum, pointTemp);
            }
            byte b3 = bArr[i2 + 128];
            if (b3 != 0) {
                pointAddVar(b3 < 0, PRECOMP_BASE128_WNAF[(b3 >> 1) ^ (b3 >> Ascii.US)], pointAccum, pointTemp);
            }
            byte b4 = bArr2[i2];
            if (b4 != 0) {
                pointAddVar(b4 < 0, pointPrecompZArr[(b4 >> 1) ^ (b4 >> Ascii.US)], pointAccum, pointTemp);
            }
            byte b5 = bArr3[i2];
            if (b5 != 0) {
                pointAddVar(b5 < 0, pointPrecompZArr2[(b5 >> 1) ^ (b5 >> Ascii.US)], pointAccum, pointTemp);
            }
            pointDouble(pointAccum);
            i2--;
        }
        pointDouble(pointAccum);
        pointDouble(pointAccum);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5) {
        implSign(bArr, i2, null, (byte) 0, bArr2, i3, i4, bArr3, i5);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, int i4, int i5, byte[] bArr4, int i6) {
        implSign(bArr, i2, bArr2, i3, null, (byte) 0, bArr3, i4, i5, bArr4, i6);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, int i5, byte[] bArr5, int i6) {
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 0, bArr4, i4, i5, bArr5, i6);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        implSign(bArr, i2, bArr2, (byte) 0, bArr3, i3, i4, bArr4, i5);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, Digest digest, byte[] bArr4, int i4) {
        byte[] bArr5 = new byte[64];
        if (64 != digest.doFinal(bArr5, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i4);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, i4, 64, bArr5, i5);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, Digest digest, byte[] bArr3, int i3) {
        byte[] bArr4 = new byte[64];
        if (64 != digest.doFinal(bArr4, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i2, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i3);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i2, bArr2, (byte) 1, bArr3, i3, 64, bArr4, i4);
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 32);
        if (!checkPointFullVar(bArrCopy)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (decodePointVar(bArrCopy, false, pointAffine)) {
            return checkPointOrderVar(pointAffine);
        }
        return false;
    }

    public static PublicPoint validatePublicKeyFullExport(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 32);
        if (!checkPointFullVar(bArrCopy)) {
            return null;
        }
        PointAffine pointAffine = new PointAffine();
        if (decodePointVar(bArrCopy, false, pointAffine) && checkPointOrderVar(pointAffine)) {
            return exportPoint(pointAffine);
        }
        return null;
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 32);
        if (checkPointFullVar(bArrCopy)) {
            return decodePointVar(bArrCopy, false, new PointAffine());
        }
        return false;
    }

    public static PublicPoint validatePublicKeyPartialExport(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 32);
        if (!checkPointFullVar(bArrCopy)) {
            return null;
        }
        PointAffine pointAffine = new PointAffine();
        if (decodePointVar(bArrCopy, false, pointAffine)) {
            return exportPoint(pointAffine);
        }
        return null;
    }

    public static boolean verify(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, int i3, int i4) {
        return implVerify(bArr, i2, publicPoint, null, (byte) 0, bArr2, i3, i4);
    }

    public static boolean verify(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte[] bArr3, int i3, int i4) {
        return implVerify(bArr, i2, publicPoint, bArr2, (byte) 0, bArr3, i3, i4);
    }

    public static boolean verify(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, int i4, int i5) {
        return implVerify(bArr, i2, bArr2, i3, null, (byte) 0, bArr3, i4, i5);
    }

    public static boolean verify(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, int i5) {
        return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 0, bArr4, i4, i5);
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, Digest digest) {
        byte[] bArr3 = new byte[64];
        if (64 == digest.doFinal(bArr3, 0)) {
            return implVerify(bArr, i2, publicPoint, bArr2, (byte) 1, bArr3, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte[] bArr3, int i3) {
        return implVerify(bArr, i2, publicPoint, bArr2, (byte) 1, bArr3, i3, 64);
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, Digest digest) {
        byte[] bArr4 = new byte[64];
        if (64 == digest.doFinal(bArr4, 0)) {
            return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4) {
        return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, i4, 64);
    }
}
