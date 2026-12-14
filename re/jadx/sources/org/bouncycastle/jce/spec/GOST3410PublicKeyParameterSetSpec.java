package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes21.dex */
public class GOST3410PublicKeyParameterSetSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f9307a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9308p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f9309q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9308p = bigInteger;
        this.f9309q = bigInteger2;
        this.f9307a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GOST3410PublicKeyParameterSetSpec) {
            GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
            if (this.f9307a.equals(gOST3410PublicKeyParameterSetSpec.f9307a) && this.f9308p.equals(gOST3410PublicKeyParameterSetSpec.f9308p) && this.f9309q.equals(gOST3410PublicKeyParameterSetSpec.f9309q)) {
                return true;
            }
        }
        return false;
    }

    public BigInteger getA() {
        return this.f9307a;
    }

    public BigInteger getP() {
        return this.f9308p;
    }

    public BigInteger getQ() {
        return this.f9309q;
    }

    public int hashCode() {
        return this.f9309q.hashCode() ^ (this.f9307a.hashCode() ^ this.f9308p.hashCode());
    }
}
