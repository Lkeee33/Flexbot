package com.amazon.identity.auth.device;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f1982a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f1983b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f1984c = 200;

    public final String a() {
        return (String) this.f1982a.get("content-type".toLowerCase(Locale.US));
    }

    public final void a(long j2) {
        this.f1984c = j2;
    }

    public final void a(String str, String str2) {
        if (str == null || str2 == null) {
            o7.a("WebResponseHeaders", "WebResponseHeaders: addHeader: Header cannot be added. Name or value was null.");
        } else {
            this.f1983b.add(str);
            this.f1982a.put(str.toLowerCase(Locale.US), str2);
        }
    }

    public final long b() {
        return this.f1984c;
    }
}
