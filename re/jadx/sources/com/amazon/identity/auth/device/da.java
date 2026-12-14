package com.amazon.identity.auth.device;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1504a;

    public da(Context context) {
        this.f1504a = context;
    }

    public final boolean a() {
        return ca.b(this.f1504a);
    }

    public final boolean b() {
        return z2.c(this.f1504a);
    }

    public final boolean c() {
        return ca.f(this.f1504a);
    }

    public final boolean d() {
        Context context = this.f1504a;
        int i2 = ca.f1411o;
        return z2.c(context);
    }

    public final boolean e() {
        return j8.a(this.f1504a, "com.amazon.canary") && ca.e(this.f1504a);
    }

    public final boolean f() {
        return j8.a(this.f1504a, "com.amazon.canary") && z2.e(this.f1504a);
    }

    public final boolean g() {
        return ca.h(this.f1504a);
    }

    public final boolean h() {
        return ca.i(this.f1504a);
    }

    public final boolean i() {
        return j8.a(this.f1504a, "com.amazon.fv") && ca.e(this.f1504a);
    }

    public final boolean j() {
        return j8.a(this.f1504a, "com.amazon.fv") && z2.e(this.f1504a);
    }

    public final boolean k() {
        return "com.amazon.imp".equals(this.f1504a.getApplicationContext().getPackageName());
    }

    @TargetApi(24)
    public final boolean l() {
        if (!u()) {
            return false;
        }
        UserManager userManager = (UserManager) this.f1504a.getSystemService("user");
        if (userManager == null) {
            o7.a("PlatformWrapper", "Cannot get UserManager while the OS supports direct boot!");
            return false;
        }
        boolean z2 = !userManager.isUserUnlocked();
        o7.b("PlatformWrapper");
        return z2;
    }

    public final boolean m() {
        return ca.l(this.f1504a);
    }

    public final boolean n() {
        Context context = this.f1504a;
        int i2 = ca.f1411o;
        String strA = f1.a(context);
        return strA != null && strA.startsWith("D01E") && Build.MODEL.toLowerCase(Locale.US).equals("kindle fire");
    }

    public final boolean o() {
        return ca.l(this.f1504a);
    }

    public final boolean p() {
        return ca.m(this.f1504a);
    }

    public final boolean q() {
        return z2.f(this.f1504a);
    }

    public final boolean r() {
        return ca.p(this.f1504a);
    }

    public final boolean s() {
        return !z2.d(this.f1504a);
    }

    public final boolean t() {
        return ca.b(this.f1504a);
    }

    public final boolean u() {
        return ca.h(this.f1504a);
    }

    public final boolean v() {
        return ca.w(this.f1504a);
    }
}
