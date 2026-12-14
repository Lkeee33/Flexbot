package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes10.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f9194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f9195d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BigInteger f9196h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f9194c = bigInteger;
        this.f9195d = bigInteger2;
        this.f9196h = bigInteger3;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f9194c) && cramerShoupPublicKeyParameters.getD().equals(this.f9195d) && cramerShoupPublicKeyParameters.getH().equals(this.f9196h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f9194c;
    }

    public BigInteger getD() {
        return this.f9195d;
    }

    public BigInteger getH() {
        return this.f9196h;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return super.hashCode() ^ ((this.f9194c.hashCode() ^ this.f9195d.hashCode()) ^ this.f9196h.hashCode());
    }
}
