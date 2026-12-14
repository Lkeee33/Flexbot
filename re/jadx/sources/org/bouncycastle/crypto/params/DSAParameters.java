package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes10.dex */
public class DSAParameters implements CipherParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f9207g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9208p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f9209q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9207g = bigInteger3;
        this.f9208p = bigInteger;
        this.f9209q = bigInteger2;
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f9207g = bigInteger3;
        this.f9208p = bigInteger;
        this.f9209q = bigInteger2;
        this.validation = dSAValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f9208p) && dSAParameters.getQ().equals(this.f9209q) && dSAParameters.getG().equals(this.f9207g);
    }

    public BigInteger getG() {
        return this.f9207g;
    }

    public BigInteger getP() {
        return this.f9208p;
    }

    public BigInteger getQ() {
        return this.f9209q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return getG().hashCode() ^ (getP().hashCode() ^ getQ().hashCode());
    }
}
