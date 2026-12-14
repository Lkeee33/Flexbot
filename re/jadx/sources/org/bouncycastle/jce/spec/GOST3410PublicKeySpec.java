package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes21.dex */
public class GOST3410PublicKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f9310a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f9312q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f9313y;

    public GOST3410PublicKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f9313y = bigInteger;
        this.f9311p = bigInteger2;
        this.f9312q = bigInteger3;
        this.f9310a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f9310a;
    }

    public BigInteger getP() {
        return this.f9311p;
    }

    public BigInteger getQ() {
        return this.f9312q;
    }

    public BigInteger getY() {
        return this.f9313y;
    }
}
