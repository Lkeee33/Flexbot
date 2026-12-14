package org.bouncycastle.math.ec.rfc8032;

import androidx.media3.common.C;
import com.google.common.base.Ascii;
import java.security.SecureRandom;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.ec.rfc7748.X448;
import org.bouncycastle.math.ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Ed448 {
    private static final int COORD_INTS = 14;
    private static final int C_d = 39081;
    private static final int POINT_BYTES = 57;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_MASK = 15;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_RANGE = 450;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_TEETH = 5;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    private static final int SCALAR_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final int WNAF_WIDTH_225 = 5;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM4_PREFIX = {83, 105, 103, 69, ISOFileInfo.FMD_BYTE, ISO7816.INS_DECREASE_STAMPED, ISO7816.INS_DECREASE_STAMPED, 56};
    private static final int[] P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};
    private static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static final int[] B225_x = {110141154, 30892124, 160820362, 264558960, 217232225, 47722141, 19029845, 8326902, 183409749, 170134547, 90340180, 222600478, 61097333, 7431335, 198491505, 102372861};
    private static final int[] B225_y = {221945828, 50763449, 132637478, 109250759, 216053960, 61612587, 50649998, 138339097, 98949899, 248139835, 186410297, 126520782, 47339196, 78164062, 198835543, 169622712};
    private static final Object PRECOMP_LOCK = new Object();
    private static PointAffine[] PRECOMP_BASE_WNAF = null;
    private static PointAffine[] PRECOMP_BASE225_WNAF = null;
    private static int[] PRECOMP_BASE_COMB = null;

    public static final class Algorithm {
        public static final int Ed448 = 0;
        public static final int Ed448ph = 1;
    }

    public static class F extends X448Field {
        private F() {
        }
    }

    public static class PointAffine {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f9377x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f9378y;

        private PointAffine() {
            this.f9377x = X448Field.create();
            this.f9378y = X448Field.create();
        }
    }

    public static class PointProjective {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f9379x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f9380y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int[] f9381z;

        private PointProjective() {
            this.f9379x = X448Field.create();
            this.f9380y = X448Field.create();
            this.f9381z = X448Field.create();
        }
    }

    public static class PointTemp {
        int[] r0;
        int[] r1;
        int[] r2;
        int[] r3;
        int[] r4;
        int[] r5;
        int[] r6;
        int[] r7;

        private PointTemp() {
            this.r0 = X448Field.create();
            this.r1 = X448Field.create();
            this.r2 = X448Field.create();
            this.r3 = X448Field.create();
            this.r4 = X448Field.create();
            this.r5 = X448Field.create();
            this.r6 = X448Field.create();
            this.r7 = X448Field.create();
        }
    }

    public static final class PublicPoint {
        final int[] data;

        public PublicPoint(int[] iArr) {
            this.data = iArr;
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        Scalar448.decode(bArr, iArr);
        int[] iArr2 = new int[14];
        Scalar448.decode(bArr2, iArr2);
        int[] iArr3 = new int[14];
        Scalar448.decode(bArr3, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        Codec.encode32(iArr, 0, 28, bArr4, 0);
        return Scalar448.reduce912(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(PointAffine pointAffine) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        X448Field.sqr(pointAffine.f9377x, iArrCreate2);
        X448Field.sqr(pointAffine.f9378y, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, C_d, iArrCreate);
        X448Field.subOne(iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        X448Field.normalize(iArrCreate3);
        return X448Field.isZero(iArrCreate) & (~X448Field.isZero(iArrCreate3));
    }

    private static int checkPoint(PointProjective pointProjective) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        X448Field.sqr(pointProjective.f9379x, iArrCreate2);
        X448Field.sqr(pointProjective.f9380y, iArrCreate3);
        X448Field.sqr(pointProjective.f9381z, iArrCreate4);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X448Field.sqr(iArrCreate4, iArrCreate4);
        X448Field.mul(iArrCreate, C_d, iArrCreate);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        X448Field.normalize(iArrCreate3);
        X448Field.normalize(iArrCreate4);
        return X448Field.isZero(iArrCreate) & (~X448Field.isZero(iArrCreate3)) & (~X448Field.isZero(iArrCreate4));
    }

    private static boolean checkPointFullVar(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        int iDecode32 = Codec.decode32(bArr, 52);
        int i2 = P[13] ^ iDecode32;
        for (int i3 = 12; i3 > 0; i3--) {
            int iDecode33 = Codec.decode32(bArr, i3 * 4);
            if (i2 == 0 && iDecode33 - Integer.MIN_VALUE > P[i3] - Integer.MIN_VALUE) {
                return false;
            }
            iDecode32 |= iDecode33;
            i2 |= P[i3] ^ iDecode33;
        }
        int iDecode34 = Codec.decode32(bArr, 0);
        if (iDecode32 != 0 || iDecode34 - Integer.MIN_VALUE > -2147483647) {
            return i2 != 0 || iDecode34 + Integer.MIN_VALUE < P[0] - C.RATE_UNSET_INT;
        }
        return false;
    }

    private static boolean checkPointOrderVar(PointAffine pointAffine) {
        PointProjective pointProjective = new PointProjective();
        scalarMultOrderVar(pointAffine, pointProjective);
        return normalizeToNeutralElementVar(pointProjective);
    }

    private static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        int iDecode32 = Codec.decode32(bArr, 52);
        int[] iArr = P;
        if (iDecode32 != iArr[13]) {
            return true;
        }
        int[] iArr2 = new int[14];
        Codec.decode32(bArr, 0, iArr2, 0, 14);
        return !Nat.gte(14, iArr2, iArr);
    }

    private static byte[] copy(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    public static Xof createPrehash() {
        return createXof();
    }

    private static Xof createXof() {
        return new SHAKEDigest(256);
    }

    private static boolean decodePointVar(byte[] bArr, boolean z2, PointAffine pointAffine) {
        int i2 = (bArr[56] & 128) >>> 7;
        X448Field.decode(bArr, pointAffine.f9378y);
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.sqr(pointAffine.f9378y, iArrCreate);
        X448Field.mul(iArrCreate, C_d, iArrCreate2);
        X448Field.negate(iArrCreate, iArrCreate);
        X448Field.addOne(iArrCreate);
        X448Field.addOne(iArrCreate2);
        if (!X448Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointAffine.f9377x)) {
            return false;
        }
        X448Field.normalize(pointAffine.f9377x);
        if (i2 == 1 && X448Field.isZeroVar(pointAffine.f9377x)) {
            return false;
        }
        int[] iArr = pointAffine.f9377x;
        if (z2 ^ (i2 != (iArr[0] & 1))) {
            X448Field.negate(iArr, iArr);
            X448Field.normalize(pointAffine.f9377x);
        }
        return true;
    }

    private static void dom4(Xof xof, byte b2, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        int length = bArr2.length;
        int i2 = length + 2;
        int length2 = bArr.length + i2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b2;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i2, bArr.length);
        xof.update(bArr3, 0, length2);
    }

    private static void encodePoint(PointAffine pointAffine, byte[] bArr, int i2) {
        X448Field.encode(pointAffine.f9378y, bArr, i2);
        bArr[i2 + 56] = (byte) ((pointAffine.f9377x[0] & 1) << 7);
    }

    public static void encodePublicPoint(PublicPoint publicPoint, byte[] bArr, int i2) {
        X448Field.encode(publicPoint.data, 16, bArr, i2);
        bArr[i2 + 56] = (byte) ((publicPoint.data[0] & 1) << 7);
    }

    private static int encodeResult(PointProjective pointProjective, byte[] bArr, int i2) {
        PointAffine pointAffine = new PointAffine();
        normalizeToAffine(pointProjective, pointAffine);
        int iCheckPoint = checkPoint(pointAffine);
        encodePoint(pointAffine, bArr, i2);
        return iCheckPoint;
    }

    private static PublicPoint exportPoint(PointAffine pointAffine) {
        int[] iArr = new int[32];
        X448Field.copy(pointAffine.f9377x, 0, iArr, 0);
        X448Field.copy(pointAffine.f9378y, 0, iArr, 16);
        return new PublicPoint(iArr);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 57) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    public static PublicPoint generatePublicKey(byte[] bArr, int i2) {
        Xof xofCreateXof = createXof();
        byte[] bArr2 = new byte[114];
        xofCreateXof.update(bArr, i2, 57);
        xofCreateXof.doFinal(bArr2, 0, 114);
        byte[] bArr3 = new byte[57];
        pruneScalar(bArr2, 0, bArr3);
        PointProjective pointProjective = new PointProjective();
        scalarMultBase(bArr3, pointProjective);
        PointAffine pointAffine = new PointAffine();
        normalizeToAffine(pointProjective, pointAffine);
        if (checkPoint(pointAffine) != 0) {
            return exportPoint(pointAffine);
        }
        throw new IllegalStateException();
    }

    public static void generatePublicKey(byte[] bArr, int i2, byte[] bArr2, int i3) {
        Xof xofCreateXof = createXof();
        byte[] bArr3 = new byte[114];
        xofCreateXof.update(bArr, i2, 57);
        xofCreateXof.doFinal(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i3);
    }

    private static int getWindow4(int[] iArr, int i2) {
        return (iArr[i2 >>> 3] >>> ((i2 & 7) << 2)) & 15;
    }

    private static void implSign(Xof xof, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, byte b2, byte[] bArr5, int i3, int i4, byte[] bArr6, int i5) {
        dom4(xof, b2, bArr4);
        xof.update(bArr, 57, 57);
        xof.update(bArr5, i3, i4);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrReduce912 = Scalar448.reduce912(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArrReduce912, bArr7, 0);
        dom4(xof, b2, bArr4);
        xof.update(bArr7, 0, 57);
        xof.update(bArr3, i2, 57);
        xof.update(bArr5, i3, i4);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrCalculateS = calculateS(bArrReduce912, Scalar448.reduce912(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i5, 57);
        System.arraycopy(bArrCalculateS, 0, bArr6, i5 + 57, 57);
    }

    private static void implSign(byte[] bArr, int i2, byte[] bArr2, byte b2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        if (!checkContextVar(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        xofCreateXof.update(bArr, i2, 57);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArr6 = new byte[57];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(xofCreateXof, bArr5, bArr6, bArr7, 0, bArr2, b2, bArr3, i3, i4, bArr4, i5);
    }

    private static void implSign(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte b2, byte[] bArr4, int i4, int i5, byte[] bArr5, int i6) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr6 = new byte[114];
        xofCreateXof.update(bArr, i2, 57);
        xofCreateXof.doFinal(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        pruneScalar(bArr6, 0, bArr7);
        implSign(xofCreateXof, bArr6, bArr7, bArr2, i3, bArr3, b2, bArr4, i4, i5, bArr5, i6);
    }

    private static boolean implVerify(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte b2, byte[] bArr3, int i3, int i4) {
        if (!checkContextVar(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrCopy = copy(bArr, i2, 57);
        byte[] bArrCopy2 = copy(bArr, i2 + 57, 57);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!Scalar448.checkVar(bArrCopy2, iArr)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArrCopy, true, pointAffine)) {
            return false;
        }
        PointAffine pointAffine2 = new PointAffine();
        X448Field.negate(publicPoint.data, pointAffine2.f9377x);
        X448Field.copy(publicPoint.data, 16, pointAffine2.f9378y, 0);
        byte[] bArr4 = new byte[57];
        encodePublicPoint(publicPoint, bArr4, 0);
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        dom4(xofCreateXof, b2, bArr2);
        xofCreateXof.update(bArrCopy, 0, 57);
        xofCreateXof.update(bArr4, 0, 57);
        xofCreateXof.update(bArr3, i3, i4);
        xofCreateXof.doFinal(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        Scalar448.decode(Scalar448.reduce912(bArr5), iArr2);
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        if (!Scalar448.reduceBasisVar(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        Scalar448.multiply225Var(iArr, iArr4, iArr);
        PointProjective pointProjective = new PointProjective();
        scalarMultStraus225Var(iArr, iArr3, pointAffine2, iArr4, pointAffine, pointProjective);
        return normalizeToNeutralElementVar(pointProjective);
    }

    private static boolean implVerify(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte b2, byte[] bArr4, int i4, int i5) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrCopy = copy(bArr, i2, 57);
        byte[] bArrCopy2 = copy(bArr, i2 + 57, 57);
        byte[] bArrCopy3 = copy(bArr2, i3, 57);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!Scalar448.checkVar(bArrCopy2, iArr) || !checkPointFullVar(bArrCopy3)) {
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
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        dom4(xofCreateXof, b2, bArr3);
        xofCreateXof.update(bArrCopy, 0, 57);
        xofCreateXof.update(bArrCopy3, 0, 57);
        xofCreateXof.update(bArr4, i4, i5);
        xofCreateXof.doFinal(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        Scalar448.decode(Scalar448.reduce912(bArr5), iArr2);
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        if (!Scalar448.reduceBasisVar(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        Scalar448.multiply225Var(iArr, iArr4, iArr);
        PointProjective pointProjective = new PointProjective();
        scalarMultStraus225Var(iArr, iArr3, pointAffine2, iArr4, pointAffine, pointProjective);
        return normalizeToNeutralElementVar(pointProjective);
    }

    private static void invertZs(PointProjective[] pointProjectiveArr) {
        int length = pointProjectiveArr.length;
        int[] iArrCreateTable = X448Field.createTable(length);
        int[] iArrCreate = X448Field.create();
        X448Field.copy(pointProjectiveArr[0].f9381z, 0, iArrCreate, 0);
        X448Field.copy(iArrCreate, 0, iArrCreateTable, 0);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= length) {
                break;
            }
            X448Field.mul(iArrCreate, pointProjectiveArr[i3].f9381z, iArrCreate);
            X448Field.copy(iArrCreate, 0, iArrCreateTable, i3 * 16);
            i2 = i3;
        }
        X448Field.invVar(iArrCreate, iArrCreate);
        int[] iArrCreate2 = X448Field.create();
        while (i2 > 0) {
            int i4 = i2 - 1;
            X448Field.copy(iArrCreateTable, i4 * 16, iArrCreate2, 0);
            X448Field.mul(iArrCreate2, iArrCreate, iArrCreate2);
            X448Field.mul(iArrCreate, pointProjectiveArr[i2].f9381z, iArrCreate);
            X448Field.copy(iArrCreate2, 0, pointProjectiveArr[i2].f9381z, 0);
            i2 = i4;
        }
        X448Field.copy(iArrCreate, 0, pointProjectiveArr[0].f9381z, 0);
    }

    private static void normalizeToAffine(PointProjective pointProjective, PointAffine pointAffine) {
        X448Field.inv(pointProjective.f9381z, pointAffine.f9378y);
        X448Field.mul(pointAffine.f9378y, pointProjective.f9379x, pointAffine.f9377x);
        int[] iArr = pointAffine.f9378y;
        X448Field.mul(iArr, pointProjective.f9380y, iArr);
        X448Field.normalize(pointAffine.f9377x);
        X448Field.normalize(pointAffine.f9378y);
    }

    private static boolean normalizeToNeutralElementVar(PointProjective pointProjective) {
        X448Field.normalize(pointProjective.f9379x);
        X448Field.normalize(pointProjective.f9380y);
        X448Field.normalize(pointProjective.f9381z);
        return X448Field.isZeroVar(pointProjective.f9379x) && !X448Field.isZeroVar(pointProjective.f9380y) && X448Field.areEqualVar(pointProjective.f9380y, pointProjective.f9381z);
    }

    private static void pointAdd(PointAffine pointAffine, PointProjective pointProjective, PointTemp pointTemp) {
        int[] iArr = pointTemp.r1;
        int[] iArr2 = pointTemp.r2;
        int[] iArr3 = pointTemp.r3;
        int[] iArr4 = pointTemp.r4;
        int[] iArr5 = pointTemp.r5;
        int[] iArr6 = pointTemp.r6;
        int[] iArr7 = pointTemp.r7;
        X448Field.sqr(pointProjective.f9381z, iArr);
        X448Field.mul(pointAffine.f9377x, pointProjective.f9379x, iArr2);
        X448Field.mul(pointAffine.f9378y, pointProjective.f9380y, iArr3);
        X448Field.mul(iArr2, iArr3, iArr4);
        X448Field.mul(iArr4, C_d, iArr4);
        X448Field.add(iArr, iArr4, iArr5);
        X448Field.sub(iArr, iArr4, iArr6);
        X448Field.add(pointAffine.f9378y, pointAffine.f9377x, iArr7);
        X448Field.add(pointProjective.f9380y, pointProjective.f9379x, iArr4);
        X448Field.mul(iArr7, iArr4, iArr7);
        X448Field.add(iArr3, iArr2, iArr);
        X448Field.sub(iArr3, iArr2, iArr4);
        X448Field.carry(iArr);
        X448Field.sub(iArr7, iArr, iArr7);
        X448Field.mul(iArr7, pointProjective.f9381z, iArr7);
        X448Field.mul(iArr4, pointProjective.f9381z, iArr4);
        X448Field.mul(iArr5, iArr7, pointProjective.f9379x);
        X448Field.mul(iArr4, iArr6, pointProjective.f9380y);
        X448Field.mul(iArr5, iArr6, pointProjective.f9381z);
    }

    private static void pointAdd(PointProjective pointProjective, PointProjective pointProjective2, PointTemp pointTemp) {
        int[] iArr = pointTemp.r0;
        int[] iArr2 = pointTemp.r1;
        int[] iArr3 = pointTemp.r2;
        int[] iArr4 = pointTemp.r3;
        int[] iArr5 = pointTemp.r4;
        int[] iArr6 = pointTemp.r5;
        int[] iArr7 = pointTemp.r6;
        int[] iArr8 = pointTemp.r7;
        X448Field.mul(pointProjective.f9381z, pointProjective2.f9381z, iArr);
        X448Field.sqr(iArr, iArr2);
        X448Field.mul(pointProjective.f9379x, pointProjective2.f9379x, iArr3);
        X448Field.mul(pointProjective.f9380y, pointProjective2.f9380y, iArr4);
        X448Field.mul(iArr3, iArr4, iArr5);
        X448Field.mul(iArr5, C_d, iArr5);
        X448Field.add(iArr2, iArr5, iArr6);
        X448Field.sub(iArr2, iArr5, iArr7);
        X448Field.add(pointProjective.f9380y, pointProjective.f9379x, iArr8);
        X448Field.add(pointProjective2.f9380y, pointProjective2.f9379x, iArr5);
        X448Field.mul(iArr8, iArr5, iArr8);
        X448Field.add(iArr4, iArr3, iArr2);
        X448Field.sub(iArr4, iArr3, iArr5);
        X448Field.carry(iArr2);
        X448Field.sub(iArr8, iArr2, iArr8);
        X448Field.mul(iArr8, iArr, iArr8);
        X448Field.mul(iArr5, iArr, iArr5);
        X448Field.mul(iArr6, iArr8, pointProjective2.f9379x);
        X448Field.mul(iArr5, iArr7, pointProjective2.f9380y);
        X448Field.mul(iArr6, iArr7, pointProjective2.f9381z);
    }

    private static void pointAddVar(boolean z2, PointAffine pointAffine, PointProjective pointProjective, PointTemp pointTemp) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = pointTemp.r1;
        int[] iArr6 = pointTemp.r2;
        int[] iArr7 = pointTemp.r3;
        int[] iArr8 = pointTemp.r4;
        int[] iArr9 = pointTemp.r5;
        int[] iArr10 = pointTemp.r6;
        int[] iArr11 = pointTemp.r7;
        if (z2) {
            X448Field.sub(pointAffine.f9378y, pointAffine.f9377x, iArr11);
            iArr2 = iArr5;
            iArr = iArr8;
            iArr4 = iArr9;
            iArr3 = iArr10;
        } else {
            X448Field.add(pointAffine.f9378y, pointAffine.f9377x, iArr11);
            iArr = iArr5;
            iArr2 = iArr8;
            iArr3 = iArr9;
            iArr4 = iArr10;
        }
        X448Field.sqr(pointProjective.f9381z, iArr5);
        X448Field.mul(pointAffine.f9377x, pointProjective.f9379x, iArr6);
        X448Field.mul(pointAffine.f9378y, pointProjective.f9380y, iArr7);
        X448Field.mul(iArr6, iArr7, iArr8);
        X448Field.mul(iArr8, C_d, iArr8);
        X448Field.add(iArr5, iArr8, iArr3);
        X448Field.sub(iArr5, iArr8, iArr4);
        X448Field.add(pointProjective.f9380y, pointProjective.f9379x, iArr8);
        X448Field.mul(iArr11, iArr8, iArr11);
        X448Field.add(iArr7, iArr6, iArr);
        X448Field.sub(iArr7, iArr6, iArr2);
        X448Field.carry(iArr);
        X448Field.sub(iArr11, iArr5, iArr11);
        X448Field.mul(iArr11, pointProjective.f9381z, iArr11);
        X448Field.mul(iArr8, pointProjective.f9381z, iArr8);
        X448Field.mul(iArr9, iArr11, pointProjective.f9379x);
        X448Field.mul(iArr8, iArr10, pointProjective.f9380y);
        X448Field.mul(iArr9, iArr10, pointProjective.f9381z);
    }

    private static void pointAddVar(boolean z2, PointProjective pointProjective, PointProjective pointProjective2, PointTemp pointTemp) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = pointTemp.r0;
        int[] iArr6 = pointTemp.r1;
        int[] iArr7 = pointTemp.r2;
        int[] iArr8 = pointTemp.r3;
        int[] iArr9 = pointTemp.r4;
        int[] iArr10 = pointTemp.r5;
        int[] iArr11 = pointTemp.r6;
        int[] iArr12 = pointTemp.r7;
        if (z2) {
            X448Field.sub(pointProjective.f9380y, pointProjective.f9379x, iArr12);
            iArr2 = iArr6;
            iArr = iArr9;
            iArr4 = iArr10;
            iArr3 = iArr11;
        } else {
            X448Field.add(pointProjective.f9380y, pointProjective.f9379x, iArr12);
            iArr = iArr6;
            iArr2 = iArr9;
            iArr3 = iArr10;
            iArr4 = iArr11;
        }
        X448Field.mul(pointProjective.f9381z, pointProjective2.f9381z, iArr5);
        X448Field.sqr(iArr5, iArr6);
        X448Field.mul(pointProjective.f9379x, pointProjective2.f9379x, iArr7);
        X448Field.mul(pointProjective.f9380y, pointProjective2.f9380y, iArr8);
        X448Field.mul(iArr7, iArr8, iArr9);
        X448Field.mul(iArr9, C_d, iArr9);
        X448Field.add(iArr6, iArr9, iArr3);
        X448Field.sub(iArr6, iArr9, iArr4);
        X448Field.add(pointProjective2.f9380y, pointProjective2.f9379x, iArr9);
        X448Field.mul(iArr12, iArr9, iArr12);
        X448Field.add(iArr8, iArr7, iArr);
        X448Field.sub(iArr8, iArr7, iArr2);
        X448Field.carry(iArr);
        X448Field.sub(iArr12, iArr6, iArr12);
        X448Field.mul(iArr12, iArr5, iArr12);
        X448Field.mul(iArr9, iArr5, iArr9);
        X448Field.mul(iArr10, iArr12, pointProjective2.f9379x);
        X448Field.mul(iArr9, iArr11, pointProjective2.f9380y);
        X448Field.mul(iArr10, iArr11, pointProjective2.f9381z);
    }

    private static void pointCopy(PointAffine pointAffine, PointProjective pointProjective) {
        X448Field.copy(pointAffine.f9377x, 0, pointProjective.f9379x, 0);
        X448Field.copy(pointAffine.f9378y, 0, pointProjective.f9380y, 0);
        X448Field.one(pointProjective.f9381z);
    }

    private static void pointCopy(PointProjective pointProjective, PointProjective pointProjective2) {
        X448Field.copy(pointProjective.f9379x, 0, pointProjective2.f9379x, 0);
        X448Field.copy(pointProjective.f9380y, 0, pointProjective2.f9380y, 0);
        X448Field.copy(pointProjective.f9381z, 0, pointProjective2.f9381z, 0);
    }

    private static void pointDouble(PointProjective pointProjective, PointTemp pointTemp) {
        int[] iArr = pointTemp.r1;
        int[] iArr2 = pointTemp.r2;
        int[] iArr3 = pointTemp.r3;
        int[] iArr4 = pointTemp.r4;
        int[] iArr5 = pointTemp.r7;
        int[] iArr6 = pointTemp.r0;
        X448Field.add(pointProjective.f9379x, pointProjective.f9380y, iArr);
        X448Field.sqr(iArr, iArr);
        X448Field.sqr(pointProjective.f9379x, iArr2);
        X448Field.sqr(pointProjective.f9380y, iArr3);
        X448Field.add(iArr2, iArr3, iArr4);
        X448Field.carry(iArr4);
        X448Field.sqr(pointProjective.f9381z, iArr5);
        X448Field.add(iArr5, iArr5, iArr5);
        X448Field.carry(iArr5);
        X448Field.sub(iArr4, iArr5, iArr6);
        X448Field.sub(iArr, iArr4, iArr);
        X448Field.sub(iArr2, iArr3, iArr2);
        X448Field.mul(iArr, iArr6, pointProjective.f9379x);
        X448Field.mul(iArr4, iArr2, pointProjective.f9380y);
        X448Field.mul(iArr4, iArr6, pointProjective.f9381z);
    }

    private static void pointLookup(int i2, int i3, PointAffine pointAffine) {
        int i4 = i2 * 512;
        for (int i5 = 0; i5 < 16; i5++) {
            int i6 = ((i5 ^ i3) - 1) >> 31;
            X448Field.cmov(i6, PRECOMP_BASE_COMB, i4, pointAffine.f9377x, 0);
            X448Field.cmov(i6, PRECOMP_BASE_COMB, i4 + 16, pointAffine.f9378y, 0);
            i4 += 32;
        }
    }

    private static void pointLookup(int[] iArr, int i2, int[] iArr2, PointProjective pointProjective) {
        int window4 = getWindow4(iArr, i2);
        int i3 = (window4 >>> 3) ^ 1;
        int i4 = (window4 ^ (-i3)) & 7;
        int i5 = 0;
        for (int i6 = 0; i6 < 8; i6++) {
            int i7 = ((i6 ^ i4) - 1) >> 31;
            X448Field.cmov(i7, iArr2, i5, pointProjective.f9379x, 0);
            X448Field.cmov(i7, iArr2, i5 + 16, pointProjective.f9380y, 0);
            X448Field.cmov(i7, iArr2, i5 + 32, pointProjective.f9381z, 0);
            i5 += 48;
        }
        X448Field.cnegate(i3, pointProjective.f9379x);
    }

    private static void pointLookup15(int[] iArr, PointProjective pointProjective) {
        X448Field.copy(iArr, 336, pointProjective.f9379x, 0);
        X448Field.copy(iArr, 352, pointProjective.f9380y, 0);
        X448Field.copy(iArr, 368, pointProjective.f9381z, 0);
    }

    private static void pointPrecompute(PointAffine pointAffine, PointProjective[] pointProjectiveArr, int i2, int i3, PointTemp pointTemp) {
        PointProjective pointProjective = new PointProjective();
        pointCopy(pointAffine, pointProjective);
        pointDouble(pointProjective, pointTemp);
        PointProjective pointProjective2 = new PointProjective();
        pointProjectiveArr[i2] = pointProjective2;
        pointCopy(pointAffine, pointProjective2);
        for (int i4 = 1; i4 < i3; i4++) {
            int i5 = i2 + i4;
            PointProjective pointProjective3 = new PointProjective();
            pointProjectiveArr[i5] = pointProjective3;
            pointCopy(pointProjectiveArr[i5 - 1], pointProjective3);
            pointAdd(pointProjective, pointProjectiveArr[i5], pointTemp);
        }
    }

    private static int[] pointPrecompute(PointProjective pointProjective, int i2, PointTemp pointTemp) {
        PointProjective pointProjective2 = new PointProjective();
        pointCopy(pointProjective, pointProjective2);
        PointProjective pointProjective3 = new PointProjective();
        pointCopy(pointProjective, pointProjective3);
        pointDouble(pointProjective3, pointTemp);
        int[] iArrCreateTable = X448Field.createTable(i2 * 3);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            X448Field.copy(pointProjective2.f9379x, 0, iArrCreateTable, i3);
            X448Field.copy(pointProjective2.f9380y, 0, iArrCreateTable, i3 + 16);
            X448Field.copy(pointProjective2.f9381z, 0, iArrCreateTable, i3 + 32);
            i3 += 48;
            i4++;
            if (i4 == i2) {
                return iArrCreateTable;
            }
            pointAdd(pointProjective3, pointProjective2, pointTemp);
        }
    }

    private static void pointSetNeutral(PointProjective pointProjective) {
        X448Field.zero(pointProjective.f9379x);
        X448Field.one(pointProjective.f9380y);
        X448Field.one(pointProjective.f9381z);
    }

    public static void precompute() {
        int i2;
        synchronized (PRECOMP_LOCK) {
            try {
                if (PRECOMP_BASE_COMB == null) {
                    PointProjective[] pointProjectiveArr = new PointProjective[144];
                    PointTemp pointTemp = new PointTemp();
                    PointAffine pointAffine = new PointAffine();
                    X448Field.copy(B_x, 0, pointAffine.f9377x, 0);
                    X448Field.copy(B_y, 0, pointAffine.f9378y, 0);
                    pointPrecompute(pointAffine, pointProjectiveArr, 0, 32, pointTemp);
                    PointAffine pointAffine2 = new PointAffine();
                    X448Field.copy(B225_x, 0, pointAffine2.f9377x, 0);
                    X448Field.copy(B225_y, 0, pointAffine2.f9378y, 0);
                    pointPrecompute(pointAffine2, pointProjectiveArr, 32, 32, pointTemp);
                    PointProjective pointProjective = new PointProjective();
                    pointCopy(pointAffine, pointProjective);
                    int i3 = 5;
                    PointProjective[] pointProjectiveArr2 = new PointProjective[5];
                    for (int i4 = 0; i4 < 5; i4++) {
                        pointProjectiveArr2[i4] = new PointProjective();
                    }
                    int i5 = 0;
                    int i6 = 64;
                    while (i5 < i3) {
                        int i7 = i6 + 1;
                        PointProjective pointProjective2 = new PointProjective();
                        pointProjectiveArr[i6] = pointProjective2;
                        int i8 = 0;
                        while (true) {
                            i2 = 1;
                            if (i8 >= i3) {
                                break;
                            }
                            if (i8 == 0) {
                                pointCopy(pointProjective, pointProjective2);
                            } else {
                                pointAdd(pointProjective, pointProjective2, pointTemp);
                            }
                            pointDouble(pointProjective, pointTemp);
                            pointCopy(pointProjective, pointProjectiveArr2[i8]);
                            if (i5 + i8 != 8) {
                                while (i2 < 18) {
                                    pointDouble(pointProjective, pointTemp);
                                    i2++;
                                }
                            }
                            i8++;
                            i3 = 5;
                        }
                        int[] iArr = pointProjective2.f9379x;
                        X448Field.negate(iArr, iArr);
                        int i9 = 0;
                        i6 = i7;
                        while (i9 < 4) {
                            int i10 = i2 << i9;
                            int i11 = 0;
                            while (i11 < i10) {
                                PointProjective pointProjective3 = new PointProjective();
                                pointProjectiveArr[i6] = pointProjective3;
                                pointCopy(pointProjectiveArr[i6 - i10], pointProjective3);
                                pointAdd(pointProjectiveArr2[i9], pointProjectiveArr[i6], pointTemp);
                                i11++;
                                i6++;
                            }
                            i9++;
                            i2 = 1;
                        }
                        i5++;
                        i3 = 5;
                    }
                    invertZs(pointProjectiveArr);
                    PRECOMP_BASE_WNAF = new PointAffine[32];
                    for (int i12 = 0; i12 < 32; i12++) {
                        PointProjective pointProjective4 = pointProjectiveArr[i12];
                        PointAffine[] pointAffineArr = PRECOMP_BASE_WNAF;
                        PointAffine pointAffine3 = new PointAffine();
                        pointAffineArr[i12] = pointAffine3;
                        X448Field.mul(pointProjective4.f9379x, pointProjective4.f9381z, pointAffine3.f9377x);
                        X448Field.normalize(pointAffine3.f9377x);
                        X448Field.mul(pointProjective4.f9380y, pointProjective4.f9381z, pointAffine3.f9378y);
                        X448Field.normalize(pointAffine3.f9378y);
                    }
                    PRECOMP_BASE225_WNAF = new PointAffine[32];
                    for (int i13 = 0; i13 < 32; i13++) {
                        PointProjective pointProjective5 = pointProjectiveArr[32 + i13];
                        PointAffine[] pointAffineArr2 = PRECOMP_BASE225_WNAF;
                        PointAffine pointAffine4 = new PointAffine();
                        pointAffineArr2[i13] = pointAffine4;
                        X448Field.mul(pointProjective5.f9379x, pointProjective5.f9381z, pointAffine4.f9377x);
                        X448Field.normalize(pointAffine4.f9377x);
                        X448Field.mul(pointProjective5.f9380y, pointProjective5.f9381z, pointAffine4.f9378y);
                        X448Field.normalize(pointAffine4.f9378y);
                    }
                    PRECOMP_BASE_COMB = X448Field.createTable(160);
                    int i14 = 0;
                    for (int i15 = 64; i15 < 144; i15++) {
                        PointProjective pointProjective6 = pointProjectiveArr[i15];
                        int[] iArr2 = pointProjective6.f9379x;
                        X448Field.mul(iArr2, pointProjective6.f9381z, iArr2);
                        X448Field.normalize(pointProjective6.f9379x);
                        int[] iArr3 = pointProjective6.f9380y;
                        X448Field.mul(iArr3, pointProjective6.f9381z, iArr3);
                        X448Field.normalize(pointProjective6.f9380y);
                        X448Field.copy(pointProjective6.f9379x, 0, PRECOMP_BASE_COMB, i14);
                        X448Field.copy(pointProjective6.f9380y, 0, PRECOMP_BASE_COMB, i14 + 16);
                        i14 += 32;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i2, byte[] bArr2) {
        System.arraycopy(bArr, i2, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    private static void scalarMult(byte[] bArr, PointProjective pointProjective, PointProjective pointProjective2) {
        int[] iArr = new int[15];
        Scalar448.decode(bArr, iArr);
        Scalar448.toSignedDigits(449, iArr, iArr);
        PointProjective pointProjective3 = new PointProjective();
        PointTemp pointTemp = new PointTemp();
        int[] iArrPointPrecompute = pointPrecompute(pointProjective, 8, pointTemp);
        pointLookup15(iArrPointPrecompute, pointProjective2);
        pointAdd(pointProjective, pointProjective2, pointTemp);
        int i2 = 111;
        while (true) {
            pointLookup(iArr, i2, iArrPointPrecompute, pointProjective3);
            pointAdd(pointProjective3, pointProjective2, pointTemp);
            i2--;
            if (i2 < 0) {
                return;
            }
            for (int i3 = 0; i3 < 4; i3++) {
                pointDouble(pointProjective2, pointTemp);
            }
        }
    }

    private static void scalarMultBase(byte[] bArr, PointProjective pointProjective) {
        precompute();
        int[] iArr = new int[15];
        Scalar448.decode(bArr, iArr);
        Scalar448.toSignedDigits(450, iArr, iArr);
        PointAffine pointAffine = new PointAffine();
        PointTemp pointTemp = new PointTemp();
        pointSetNeutral(pointProjective);
        int i2 = 17;
        while (true) {
            int i3 = i2;
            for (int i4 = 0; i4 < 5; i4++) {
                int i5 = 0;
                for (int i6 = 0; i6 < 5; i6++) {
                    i5 = (i5 & (~(1 << i6))) ^ ((iArr[i3 >>> 5] >>> (i3 & 31)) << i6);
                    i3 += 18;
                }
                int i7 = (i5 >>> 4) & 1;
                pointLookup(i4, ((-i7) ^ i5) & 15, pointAffine);
                X448Field.cnegate(i7, pointAffine.f9377x);
                pointAdd(pointAffine, pointProjective, pointTemp);
            }
            i2--;
            if (i2 < 0) {
                return;
            } else {
                pointDouble(pointProjective, pointTemp);
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i2) {
        PointProjective pointProjective = new PointProjective();
        scalarMultBase(bArr, pointProjective);
        if (encodeResult(pointProjective, bArr2, i2) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void scalarMultBaseXY(X448.Friend friend, byte[] bArr, int i2, int[] iArr, int[] iArr2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by X448");
        }
        byte[] bArr2 = new byte[57];
        pruneScalar(bArr, i2, bArr2);
        PointProjective pointProjective = new PointProjective();
        scalarMultBase(bArr2, pointProjective);
        if (checkPoint(pointProjective) == 0) {
            throw new IllegalStateException();
        }
        X448Field.copy(pointProjective.f9379x, 0, iArr, 0);
        X448Field.copy(pointProjective.f9380y, 0, iArr2, 0);
    }

    private static void scalarMultOrderVar(PointAffine pointAffine, PointProjective pointProjective) {
        byte[] bArr = new byte[447];
        Scalar448.getOrderWnafVar(5, bArr);
        PointProjective[] pointProjectiveArr = new PointProjective[8];
        PointTemp pointTemp = new PointTemp();
        pointPrecompute(pointAffine, pointProjectiveArr, 0, 8, pointTemp);
        pointSetNeutral(pointProjective);
        int i2 = 446;
        while (true) {
            byte b2 = bArr[i2];
            if (b2 != 0) {
                pointAddVar(b2 < 0, pointProjectiveArr[(b2 >> 1) ^ (b2 >> Ascii.US)], pointProjective, pointTemp);
            }
            i2--;
            if (i2 < 0) {
                return;
            } else {
                pointDouble(pointProjective, pointTemp);
            }
        }
    }

    private static void scalarMultStraus225Var(int[] iArr, int[] iArr2, PointAffine pointAffine, int[] iArr3, PointAffine pointAffine2, PointProjective pointProjective) {
        int i2;
        precompute();
        byte[] bArr = new byte[450];
        int i3 = 225;
        byte[] bArr2 = new byte[225];
        byte[] bArr3 = new byte[225];
        Wnaf.getSignedVar(iArr, 7, bArr);
        Wnaf.getSignedVar(iArr2, 5, bArr2);
        Wnaf.getSignedVar(iArr3, 5, bArr3);
        PointProjective[] pointProjectiveArr = new PointProjective[8];
        PointProjective[] pointProjectiveArr2 = new PointProjective[8];
        PointTemp pointTemp = new PointTemp();
        pointPrecompute(pointAffine, pointProjectiveArr, 0, 8, pointTemp);
        pointPrecompute(pointAffine2, pointProjectiveArr2, 0, 8, pointTemp);
        pointSetNeutral(pointProjective);
        while (true) {
            i2 = i3 - 1;
            if (i2 < 0 || (bArr[i2] | bArr[i3 + 224] | bArr2[i2] | bArr3[i2]) != 0) {
                break;
            } else {
                i3 = i2;
            }
        }
        while (i2 >= 0) {
            byte b2 = bArr[i2];
            if (b2 != 0) {
                pointAddVar(b2 < 0, PRECOMP_BASE_WNAF[(b2 >> 1) ^ (b2 >> Ascii.US)], pointProjective, pointTemp);
            }
            byte b3 = bArr[i2 + 225];
            if (b3 != 0) {
                pointAddVar(b3 < 0, PRECOMP_BASE225_WNAF[(b3 >> 1) ^ (b3 >> Ascii.US)], pointProjective, pointTemp);
            }
            byte b4 = bArr2[i2];
            if (b4 != 0) {
                pointAddVar(b4 < 0, pointProjectiveArr[(b4 >> 1) ^ (b4 >> Ascii.US)], pointProjective, pointTemp);
            }
            byte b5 = bArr3[i2];
            if (b5 != 0) {
                pointAddVar(b5 < 0, pointProjectiveArr2[(b5 >> 1) ^ (b5 >> Ascii.US)], pointProjective, pointTemp);
            }
            pointDouble(pointProjective, pointTemp);
            i2--;
        }
        pointDouble(pointProjective, pointTemp);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, int i5, byte[] bArr5, int i6) {
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 0, bArr4, i4, i5, bArr5, i6);
    }

    public static void sign(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        implSign(bArr, i2, bArr2, (byte) 0, bArr3, i3, i4, bArr4, i5);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, Xof xof, byte[] bArr4, int i4) {
        byte[] bArr5 = new byte[64];
        if (64 != xof.doFinal(bArr5, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i4);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, i4, 64, bArr5, i5);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, Xof xof, byte[] bArr3, int i3) {
        byte[] bArr4 = new byte[64];
        if (64 != xof.doFinal(bArr4, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i2, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i3);
    }

    public static void signPrehash(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i2, bArr2, (byte) 1, bArr3, i3, 64, bArr4, i4);
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 57);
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
        byte[] bArrCopy = copy(bArr, i2, 57);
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
        byte[] bArrCopy = copy(bArr, i2, 57);
        if (checkPointFullVar(bArrCopy)) {
            return decodePointVar(bArrCopy, false, new PointAffine());
        }
        return false;
    }

    public static PublicPoint validatePublicKeyPartialExport(byte[] bArr, int i2) {
        byte[] bArrCopy = copy(bArr, i2, 57);
        if (!checkPointFullVar(bArrCopy)) {
            return null;
        }
        PointAffine pointAffine = new PointAffine();
        if (decodePointVar(bArrCopy, false, pointAffine)) {
            return exportPoint(pointAffine);
        }
        return null;
    }

    public static boolean verify(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte[] bArr3, int i3, int i4) {
        return implVerify(bArr, i2, publicPoint, bArr2, (byte) 0, bArr3, i3, i4);
    }

    public static boolean verify(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4, int i5) {
        return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 0, bArr4, i4, i5);
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, Xof xof) {
        byte[] bArr3 = new byte[64];
        if (64 == xof.doFinal(bArr3, 0, 64)) {
            return implVerify(bArr, i2, publicPoint, bArr2, (byte) 1, bArr3, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, PublicPoint publicPoint, byte[] bArr2, byte[] bArr3, int i3) {
        return implVerify(bArr, i2, publicPoint, bArr2, (byte) 1, bArr3, i3, 64);
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, Xof xof) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i4) {
        return implVerify(bArr, i2, bArr2, i3, bArr3, (byte) 1, bArr4, i4, 64);
    }
}
