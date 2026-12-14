package org.bouncycastle.pqc.crypto.ntruprime;

import com.amazon.rabbit.android.error.ErrorCode;
import org.bouncycastle.pqc.crypto.KEMParameters;

/* JADX INFO: loaded from: classes21.dex */
public class NTRULPRimeParameters implements KEMParameters {
    private final int delta;
    private final String name;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f9487p;
    private final int privateKeyBytes;
    private final int publicKeyBytes;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f9488q;
    private final int roundedPolynomialBytes;
    private final int sharedKeyBytes;
    private final int tau0;
    private final int tau1;
    private final int tau2;
    private final int tau3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f9489w;
    public static final NTRULPRimeParameters ntrulpr653 = new NTRULPRimeParameters("ntrulpr653", 653, 4621, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, 289, 2175, 113, 2031, ErrorCode.TE_TCS_INITIATE_CHAT, 865, 897, 1125, 32);
    public static final NTRULPRimeParameters ntrulpr761 = new NTRULPRimeParameters("ntrulpr761", 761, 4591, 250, ErrorCode.TE_TCS_DEACTIVATE_CHAT, 2156, 114, 2007, 287, 1007, 1039, 1294, 32);
    public static final NTRULPRimeParameters ntrulpr857 = new NTRULPRimeParameters("ntrulpr857", 857, 5167, ErrorCode.TE_REJECT_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED, 329, 2433, 101, 2265, 324, 1152, 1184, 1463, 32);
    public static final NTRULPRimeParameters ntrulpr953 = new NTRULPRimeParameters("ntrulpr953", 953, 6343, 345, 404, 2997, 82, 2798, 400, 1317, 1349, 1652, 32);
    public static final NTRULPRimeParameters ntrulpr1013 = new NTRULPRimeParameters("ntrulpr1013", 1013, 7177, 392, 450, 3367, 73, 3143, 449, 1423, 1455, 1773, 32);
    public static final NTRULPRimeParameters ntrulpr1277 = new NTRULPRimeParameters("ntrulpr1277", 1277, 7879, 429, 502, 3724, 66, 3469, 496, 1815, 1847, 2231, 32);

    private NTRULPRimeParameters(String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.name = str;
        this.f9487p = i2;
        this.f9488q = i3;
        this.f9489w = i4;
        this.delta = i5;
        this.tau0 = i6;
        this.tau1 = i7;
        this.tau2 = i8;
        this.tau3 = i9;
        this.roundedPolynomialBytes = i10;
        this.publicKeyBytes = i11;
        this.privateKeyBytes = i12;
        this.sharedKeyBytes = i13;
    }

    public int getDelta() {
        return this.delta;
    }

    public String getName() {
        return this.name;
    }

    public int getP() {
        return this.f9487p;
    }

    public int getPrivateKeyBytes() {
        return this.privateKeyBytes;
    }

    public int getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public int getQ() {
        return this.f9488q;
    }

    public int getRoundedPolynomialBytes() {
        return this.roundedPolynomialBytes;
    }

    public int getSessionKeySize() {
        return this.sharedKeyBytes * 8;
    }

    public int getTau0() {
        return this.tau0;
    }

    public int getTau1() {
        return this.tau1;
    }

    public int getTau2() {
        return this.tau2;
    }

    public int getTau3() {
        return this.tau3;
    }

    public int getW() {
        return this.f9489w;
    }
}
