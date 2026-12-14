package com.amazon.identity.auth.device;

import android.content.Context;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z0 f2983a;

    public static void a(Context context) {
        f2983a = v4.c(context);
    }

    public static synchronized z0 b(Context context) {
        try {
            if (f2983a == null) {
                f2983a = v4.c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2983a;
    }
}
