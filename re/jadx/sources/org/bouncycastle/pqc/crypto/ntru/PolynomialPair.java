package org.bouncycastle.pqc.crypto.ntru;

import org.bouncycastle.pqc.math.ntru.Polynomial;

/* JADX INFO: loaded from: classes21.dex */
class PolynomialPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Polynomial f9485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Polynomial f9486b;

    public PolynomialPair(Polynomial polynomial, Polynomial polynomial2) {
        this.f9485a = polynomial;
        this.f9486b = polynomial2;
    }

    public Polynomial f() {
        return this.f9485a;
    }

    public Polynomial g() {
        return this.f9486b;
    }

    public Polynomial m() {
        return this.f9486b;
    }

    public Polynomial r() {
        return this.f9485a;
    }
}
