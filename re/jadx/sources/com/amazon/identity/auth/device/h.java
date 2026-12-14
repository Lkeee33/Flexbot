package com.amazon.identity.auth.device;

import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f1843a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PrivateKey f1844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1845c;

    public abstract b a();

    public final PrivateKey b() {
        PrivateKey privateKey;
        synchronized (this.f1843a) {
            if (this.f1844b == null) {
                try {
                    this.f1844b = m6.b(a().a());
                } catch (InvalidKeySpecException e2) {
                    o7.a("ITokenAuthProvider", "parseKey: Could not parse private key because it was invalid. Error: " + e2.getMessage());
                }
                privateKey = this.f1844b;
            } else {
                privateKey = this.f1844b;
            }
            throw th;
        }
        return privateKey;
    }

    public final String c() {
        String str = this.f1845c;
        if (str != null) {
            return str;
        }
        String strA = a().a();
        if (strA == null) {
            this.f1845c = null;
        } else if (strA.contains("-----BEGIN EC PRIVATE KEY-----")) {
            this.f1845c = "SHA256withECDSA";
        } else {
            this.f1845c = "SHA256WithRSA";
        }
        return this.f1845c;
    }

    public abstract boolean d();
}
