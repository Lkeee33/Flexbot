package org.bouncycastle.pqc.legacy.crypto.mceliece;

import org.bouncycastle.pqc.legacy.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes21.dex */
public class McEliecePublicKeyParameters extends McElieceKeyParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GF2Matrix f9587g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9588n;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9589t;

    public McEliecePublicKeyParameters(int i2, int i3, GF2Matrix gF2Matrix) {
        super(false, null);
        this.f9588n = i2;
        this.f9589t = i3;
        this.f9587g = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getG() {
        return this.f9587g;
    }

    public int getK() {
        return this.f9587g.getNumRows();
    }

    public int getN() {
        return this.f9588n;
    }

    public int getT() {
        return this.f9589t;
    }
}
