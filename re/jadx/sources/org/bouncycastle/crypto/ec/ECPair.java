package org.bouncycastle.crypto.ec;

import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes28.dex */
public class ECPair {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ECPoint f9133x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ECPoint f9134y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f9133x = eCPoint;
        this.f9134y = eCPoint2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f9133x;
    }

    public ECPoint getY() {
        return this.f9134y;
    }

    public int hashCode() {
        return (this.f9134y.hashCode() * 37) + this.f9133x.hashCode();
    }
}
