package org.bouncycastle.pqc.crypto.mlkem;

import org.bouncycastle.pqc.crypto.KEMParameters;

/* JADX INFO: loaded from: classes21.dex */
public class MLKEMParameters implements KEMParameters {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9481k;
    private final String name;
    private final int sessionKeySize;
    public static final MLKEMParameters ml_kem_512 = new MLKEMParameters("ML-KEM-512", 2, 256);
    public static final MLKEMParameters ml_kem_768 = new MLKEMParameters("ML-KEM-768", 3, 256);
    public static final MLKEMParameters ml_kem_1024 = new MLKEMParameters("ML-KEM-1024", 4, 256);

    private MLKEMParameters(String str, int i2, int i3) {
        this.name = str;
        this.f9481k = i2;
        this.sessionKeySize = i3;
    }

    public MLKEMEngine getEngine() {
        return new MLKEMEngine(this.f9481k);
    }

    public String getName() {
        return this.name;
    }

    public int getSessionKeySize() {
        return this.sessionKeySize;
    }
}
