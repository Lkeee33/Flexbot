package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2124c;

    public n6(String str, String str2) {
        this.f2122a = com.amazon.identity.auth.device.storage.u.a(str, str2);
        this.f2123b = str;
        this.f2124c = str2;
    }

    private n6(String str, String str2, String str3) {
        this.f2122a = str;
        this.f2123b = str2;
        this.f2124c = str3;
    }

    public static n6 a(String str) {
        String strSubstring;
        String str2;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            str2 = null;
            strSubstring = str;
        } else {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            str2 = strSubstring2;
        }
        return new n6(str, str2, strSubstring);
    }

    public final String a() {
        return this.f2124c;
    }

    public final String b() {
        return this.f2123b;
    }

    public final n6 c() {
        return new n6(null, this.f2124c);
    }

    public final String d() {
        return this.f2122a;
    }
}
