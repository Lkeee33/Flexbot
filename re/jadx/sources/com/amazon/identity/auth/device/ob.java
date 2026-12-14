package com.amazon.identity.auth.device;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2175a = UUID.randomUUID().toString().replace("-", "");

    public abstract String a();

    public abstract long b();

    public abstract void c();

    public abstract String d();

    public final String e() {
        String strD;
        try {
            strD = d();
        } catch (Exception e2) {
            o7.a("SSODeviceInfo", "Exception when trying to get DSN", e2);
            strD = null;
        }
        if (!TextUtils.isEmpty(strD)) {
            return strD;
        }
        o7.a("SSODeviceInfo", "Cannot get DSN, use randomly generated: " + f2175a);
        return f2175a;
    }

    public abstract String f();

    public abstract void g();
}
