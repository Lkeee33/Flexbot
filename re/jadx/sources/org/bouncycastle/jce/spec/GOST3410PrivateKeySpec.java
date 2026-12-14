package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes21.dex */
public class GOST3410PrivateKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f9303a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f9305q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f9306x;

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f9306x = bigInteger;
        this.f9304p = bigInteger2;
        this.f9305q = bigInteger3;
        this.f9303a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f9303a;
    }

    public BigInteger getP() {
        return this.f9304p;
    }

    public BigInteger getQ() {
        return this.f9305q;
    }

    public BigInteger getX() {
        return this.f9306x;
    }
}
