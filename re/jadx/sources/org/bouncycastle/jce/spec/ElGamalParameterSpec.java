package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes21.dex */
public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f9299g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9300p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f9300p = bigInteger;
        this.f9299g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f9299g;
    }

    public BigInteger getP() {
        return this.f9300p;
    }
}
