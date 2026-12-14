package com.amazon.identity.auth.device;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class t4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile t4 f2589b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f2590a = new ConcurrentHashMap<>();

    private t4() {
    }

    public static synchronized t4 a() {
        try {
            if (f2589b == null) {
                f2589b = new t4();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2589b;
    }

    public final void a(String str, String str2) {
        this.f2590a.put(str, str2);
    }

    public final boolean a(String str) {
        return this.f2590a.containsKey(str);
    }

    public final String b(String str) {
        return this.f2590a.get(str);
    }

    public final void b() {
        o7.b("DeviceDataStoreCache");
        this.f2590a.clear();
    }
}
