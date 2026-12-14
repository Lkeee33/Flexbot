package com.amazon.identity.auth.device;

import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class wc {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f2962h = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v7.b f2965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2969g;

    private wc(String str) {
        this(str, c(), Binder.getCallingUid());
    }

    private wc(String str, int i2, int i3) {
        this(str, i2, i3, null, null);
    }

    private wc(String str, int i2, int i3, String str2, String str3) {
        this.f2968f = System.nanoTime();
        this.f2969g = false;
        this.f2964b = i2;
        this.f2963a = str;
        this.f2967e = i3;
        o7.a("Tracer created. Tracer Id : %s API Name : %s", Integer.valueOf(i2), str);
        v7.b<?> bVarA = t7.a();
        this.f2965c = bVarA;
        bVarA.a(str);
        if (!TextUtils.isEmpty(str2)) {
            bVarA.d(str2);
        }
        if (TextUtils.isEmpty(str3)) {
            bVarA.g(o7.a());
            this.f2966d = o7.a();
        } else {
            bVarA.g(str3);
            this.f2966d = str3;
        }
    }

    public static wc a(Intent intent, String str) {
        if (intent == null) {
            return new wc(str);
        }
        int intExtra = intent.getIntExtra("traceId", c());
        String stringExtra = intent.getStringExtra("apiName");
        int intExtra2 = intent.getIntExtra("callingUid", -1);
        String stringExtra2 = intent.getStringExtra("counters");
        String stringExtra3 = intent.getStringExtra("callingPackage");
        if (TextUtils.isEmpty(stringExtra)) {
            o7.b("Tracer");
            return new wc(str, intExtra, intExtra2, stringExtra2, stringExtra3);
        }
        o7.b("Tracer");
        return new wc(stringExtra, intExtra, intExtra2, stringExtra2, stringExtra3);
    }

    public static wc a(String str) {
        return new wc(str);
    }

    public static wc a(String str, Bundle bundle) {
        if (bundle == null) {
            return new wc(str);
        }
        int i2 = bundle.getInt("traceId", c());
        String string = bundle.getString("apiName");
        int i3 = bundle.getInt("callingUid", -1);
        String string2 = bundle.getString("counters");
        String string3 = bundle.getString("callingPackage");
        return TextUtils.isEmpty(string) ? new wc(str, i2, i3, string2, string3) : new wc(string, i2, i3, string2, string3);
    }

    private static int c() {
        return (Process.myPid() * 1000) + (f2962h.incrementAndGet() % 1000);
    }

    public final String a(ub ubVar) {
        String[] packagesForUid;
        try {
            return (this.f2967e == -1 || (packagesForUid = ubVar.getPackageManager().getPackagesForUid(this.f2967e)) == null) ? "unknown" : Arrays.toString(packagesForUid);
        } catch (Exception e2) {
            o7.d("Tracer", "Couldn't get packages for the calling uid.Error Message : " + e2.getMessage());
            return "unknown";
        }
    }

    public final void a() {
        if (this.f2969g || TextUtils.isEmpty(this.f2965c.a())) {
            return;
        }
        this.f2969g = true;
        this.f2965c.a(qb.f2278b).a(Double.valueOf(Long.valueOf((System.nanoTime() - this.f2968f) / 1000000).doubleValue())).build().e();
    }

    public final void a(Intent intent) {
        if (intent == null) {
            return;
        }
        intent.putExtra("traceId", this.f2964b);
        intent.putExtra("apiName", this.f2963a);
        intent.putExtra("counters", this.f2965c.a());
        intent.putExtra("callingPackage", this.f2966d);
    }

    public final void a(Bundle bundle) {
        bundle.putInt("traceId", this.f2964b);
        bundle.putString("apiName", this.f2963a);
        bundle.putString("counters", this.f2965c.a());
        bundle.putString("callingPackage", this.f2966d);
    }

    public final void a(String str, double d2) {
        this.f2965c.a(str, Double.valueOf(d2));
    }

    public final void a(boolean z2) {
        this.f2965c.a(Boolean.valueOf(z2));
    }

    public final String b() {
        return this.f2963a;
    }

    public final void b(String str) {
        a(str, 1.0d);
    }

    public final void c(String str) {
        this.f2965c.a(str, Double.valueOf(1.0d));
    }

    public final void d(String str) {
        this.f2965c.b(str);
    }

    public final ba e(String str) {
        return t7.b(this.f2963a, str);
    }
}
