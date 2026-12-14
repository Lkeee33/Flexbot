package com.amazon.identity.auth.device;

import androidx.collection.SieveCacheKt;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class o5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HashMap<String, n2> f2165g = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureRandom f2166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2171f;

    public o5(int i2, int i3) {
        this(i2, i3, 0);
    }

    public o5(int i2, int i3, int i4) {
        this.f2166a = new SecureRandom();
        this.f2167b = i2;
        this.f2168c = i3;
        this.f2169d = 0;
        this.f2170e = 1;
        this.f2171f = 30;
        if (i2 <= 0) {
            this.f2167b = 10;
            o7.c("ExponentialBackoffHelper", "ExponentialBackoffHelper: was constructed with a first retry interval value less than or equal to zero. It has been set to a default value (%d ms)", 10);
        }
        if (this.f2171f <= 0) {
            this.f2171f = 10;
            o7.c("ExponentialBackoffHelper", "ExponentialBackoffHelper: was constructed with a jitter percent range less than or equal to zero. It has been set to a default value (%d percent)", 10);
        }
    }

    public static int a(long j2, int i2, SecureRandom secureRandom) {
        int iMin = (int) Math.min(SieveCacheKt.NodeLinkMask, ((((long) i2) * 2) * j2) / 100);
        if (iMin == 0) {
            return (int) j2;
        }
        return (int) ((j2 - ((long) (iMin / 2))) + ((long) secureRandom.nextInt(iMin)));
    }

    public static n2 a(URL url) {
        n2 n2Var;
        String str = url.getHost() + url.getPath();
        HashMap<String, n2> map = f2165g;
        synchronized (map) {
            try {
                n2 n2Var2 = map.get(str);
                n2Var = n2Var2 == null ? new n2(url) : n2Var2.a(url);
                map.put(str, n2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return n2Var;
    }

    public static void a(int i2, URL url) {
        if (i2 < 500 || i2 > 599) {
            HashMap<String, n2> map = f2165g;
            synchronized (map) {
                map.remove(url.getHost() + url.getPath());
            }
            return;
        }
        Locale locale = Locale.ENGLISH;
        o7.a("ExponentialBackoffHelper", "MAP received " + i2 + " response from server, so updating the backoff info");
        a(url);
    }

    public static n2 b(URL url) {
        n2 n2Var;
        HashMap<String, n2> map = f2165g;
        synchronized (map) {
            n2Var = map.get(url.getHost() + url.getPath());
        }
        return n2Var;
    }

    public final int a() {
        this.f2169d++;
        int i2 = this.f2167b;
        int i3 = this.f2170e;
        int i4 = i2 * i3;
        if (i4 * 2 <= this.f2168c) {
            this.f2170e = i3 * 2;
        }
        return a(i4, this.f2171f, this.f2166a);
    }

    public final int b() {
        return this.f2169d;
    }
}
