package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes10.dex */
public class ElGamalParameters implements CipherParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f9218g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9219l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f9220p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i2) {
        this.f9218g = bigInteger2;
        this.f9220p = bigInteger;
        this.f9219l = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f9220p) && elGamalParameters.getG().equals(this.f9218g) && elGamalParameters.getL() == this.f9219l;
    }

    public BigInteger getG() {
        return this.f9218g;
    }

    public int getL() {
        return this.f9219l;
    }

    public BigInteger getP() {
        return this.f9220p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f9219l;
    }
}
