package com.amazon.identity.auth.device;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f1981c;

    private jc(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || hc.f(str2) || TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("One or more parameters are null or empty");
        }
        this.f1979a = str;
        this.f1980b = str2;
        this.f1981c = a();
    }

    private jc(String str, String str2, ArrayList arrayList) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || arrayList == null || arrayList.isEmpty()) {
            throw new IllegalArgumentException("One or more parameters are null or empty");
        }
        this.f1979a = str;
        this.f1980b = str2;
        this.f1981c = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public static jc a(String str, String str2, String str3, boolean z2) {
        return new jc(str, str2, str3);
    }

    public static jc a(String str, String str2, ArrayList arrayList) {
        return new jc(str, str2, arrayList);
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.account_pool");
    }

    private List<String> a() {
        return Collections.unmodifiableList(Arrays.asList(b(this.f1979a), f(this.f1979a), e(this.f1979a), d(this.f1979a), c(this.f1979a), g(this.f1979a), k(this.f1979a), a(this.f1979a)));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.adp_token");
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.email");
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.dsn");
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.device_type");
    }

    public static String f(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.private_key");
    }

    public static String g(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.storeAuthCookie");
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.device_name");
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.user_firstname");
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.user_name");
    }

    public static String k(String str) {
        if (str == null) {
            return null;
        }
        return str.concat(".tokens.xmain");
    }
}
