package com.amazon.identity.auth.device;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f2821a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<r3> f2822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f2824d;

    public u3(List<r3> list) {
        if (list != null) {
            this.f2822b = list;
        } else {
            this.f2822b = new ArrayList();
        }
        this.f2824d = new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x002e A[Catch: IllegalArgumentException -> 0x0013, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x0013, blocks: (B:3:0x0003, B:5:0x000d, B:15:0x002e, B:8:0x0015, B:10:0x0022, B:12:0x0029), top: B:19:0x0003 }] */
    private static String a(String str) {
        String str2;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit.length >= 1) {
                String[] strArrSplit2 = strArrSplit[0].split("=");
                if (strArrSplit2.length != 2) {
                    o7.a("CookieJar", "Cookie name/value pair does not seem to be in a valid format");
                } else {
                    str2 = strArrSplit2[1];
                }
                if (str2 != null) {
                    return str2;
                }
                o7.a("CookieJar", "Found no x-main cookie in RegisterDeviceResponse");
                return null;
            }
            o7.a("CookieJar", "Cookie does not seem to be in a valid format");
            str2 = null;
            if (str2 != null) {
                return str2;
            }
            o7.a("CookieJar", "Found no x-main cookie in RegisterDeviceResponse");
        } catch (IllegalArgumentException e2) {
            o7.a("CookieJar", "Caught exception parsing the cookie value out of RegisterDeviceResponse" + e2.getMessage());
        }
        return null;
    }

    private void a() {
        if (this.f2821a.getAndSet(true)) {
            return;
        }
        for (r3 r3Var : this.f2822b) {
            try {
                String strB = r3Var.b();
                if (strB != null) {
                    if (strB.startsWith("x-main")) {
                        this.f2823c = a(strB);
                    }
                    if (strB.startsWith("x-main") || strB.startsWith("x-acb")) {
                        this.f2824d.put("https://www" + r3Var.a(), r3Var.b());
                    }
                }
            } catch (JSONException e2) {
                o7.a("CookieJar", "Adding JSON value failed", e2);
            }
        }
    }

    public final String b() {
        a();
        return this.f2824d.toString();
    }

    public final String c() {
        a();
        return this.f2823c;
    }
}
