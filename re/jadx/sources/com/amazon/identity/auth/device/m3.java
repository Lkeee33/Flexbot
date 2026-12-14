package com.amazon.identity.auth.device;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class m3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SecureRandom f2082d = new SecureRandom();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2085c;

    private m3() {
    }

    public static m3 e() {
        return new m3();
    }

    public final void a() {
        try {
            byte[] bArr = new byte[32];
            f2082d.nextBytes(bArr);
            String strEncodeToString = Base64.encodeToString(bArr, 11);
            this.f2083a = strEncodeToString;
            this.f2084b = "SHA-256";
            this.f2085c = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(strEncodeToString.getBytes()), 11);
            o7.b("CodeChallengeUtil");
        } catch (NoSuchAlgorithmException e2) {
            o7.a("CodeChallengeUtil", "Your JRE does not support the required SHA-256 algorithm.", e2);
        }
    }

    public final String b() {
        return this.f2085c;
    }

    public final String c() {
        return this.f2084b;
    }

    public final String d() {
        return this.f2083a;
    }
}
