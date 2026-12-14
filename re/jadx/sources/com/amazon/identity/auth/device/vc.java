package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static vc f2909a;

    private vc() {
    }

    public static synchronized vc a() {
        try {
            if (f2909a == null) {
                f2909a = new vc();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2909a;
    }
}
