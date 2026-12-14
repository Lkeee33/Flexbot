package com.amazon.identity.auth.device;

import android.content.Context;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class v4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile v4 f2872c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z0 f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u4 f2874b;

    private v4(Context context) {
        boolean zA = ca.a(context, q4.f2245d);
        if (zA && ca.l(context)) {
            this.f2873a = new z0(context);
            this.f2874b = new w4(new q4(ub.a(context)), context);
            return;
        }
        if (ca.k(context)) {
            c cVarA = c.a(context, zA);
            this.f2873a = cVarA.a();
            this.f2874b = cVarA;
        } else if (ca.d(context)) {
            this.f2873a = new b1.a(context);
            this.f2874b = s4.b(context);
        } else {
            this.f2873a = new z0(context);
            this.f2874b = s4.b(context);
        }
    }

    public static void a(Context context) {
        f2872c = new v4(context);
    }

    public static u4 b(Context context) {
        if (f2872c == null) {
            synchronized (v4.class) {
                try {
                    if (f2872c == null) {
                        a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2872c.f2874b;
    }

    public static z0 c(Context context) {
        if (f2872c == null) {
            synchronized (v4.class) {
                try {
                    if (f2872c == null) {
                        a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2872c.f2873a;
    }
}
