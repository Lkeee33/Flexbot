package com.amazon.identity.auth.device;

import java.net.URL;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f2112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f2113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f2114h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f2115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SecureRandom f2118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2119e;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f2112f = timeUnit.toMillis(1L);
        f2113g = timeUnit.toMillis(60L);
        f2114h = timeUnit.toMillis(78L);
    }

    public n2(int i2, URL url, long j2) {
        this.f2119e = 0;
        this.f2115a = url;
        this.f2118d = new SecureRandom();
        long jA = a(j2);
        this.f2116b = jA;
        this.f2117c = System.currentTimeMillis() + jA;
        this.f2119e = i2;
    }

    public n2(URL url) {
        this(url, f2112f);
    }

    public n2(URL url, long j2) {
        this(1, url, j2);
    }

    private long a(long j2) {
        long j3 = f2112f;
        if (j2 > j3) {
            return Math.min(j2, f2114h);
        }
        Locale locale = Locale.ENGLISH;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j3, "Backoff interval cannot be less than ", " ms, set interval to ");
        sbM.append(j3);
        sbM.append(" ms");
        o7.b("BackoffInfo", sbM.toString());
        return o5.a(j2, 30, this.f2118d);
    }

    public final long a() {
        return this.f2117c;
    }

    public final n2 a(URL url) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f2117c;
        boolean z2 = jCurrentTimeMillis < j2;
        boolean z3 = j2 - jCurrentTimeMillis < f2114h;
        if (z2 && z3) {
            return this;
        }
        int iMin = (int) Math.min(this.f2116b * 2, f2113g);
        Locale locale = Locale.ENGLISH;
        o7.b("BackoffInfo", "Last backoff interval is " + this.f2116b + " ms, updating backoff info...");
        int i2 = this.f2119e + 1;
        this.f2119e = i2;
        return new n2(i2, url, o5.a(iMin, 30, this.f2118d));
    }

    public final int b() {
        return this.f2119e;
    }

    public final boolean c() {
        long jCurrentTimeMillis = this.f2117c - System.currentTimeMillis();
        long j2 = f2114h;
        if (jCurrentTimeMillis > j2) {
            o7.b("BackoffInfo", "System clock is set to past, correcting backoff info...");
            o5.a(this.f2115a);
            jCurrentTimeMillis = j2;
        }
        return jCurrentTimeMillis > 0;
    }
}
