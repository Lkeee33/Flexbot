package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.identity.auth.device.framework.RemoteMAPException;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f2173a = "Unknown";

    public static String a() {
        return f2173a;
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder(), f2173a, "");
        }
        return f2173a + '/' + str + "";
    }

    public static void a(wc wcVar, String str, String str2, String str3) {
        Log.e(a(str), str2);
        if (wcVar != null) {
            wcVar.a(str3, 1.0d);
        } else {
            t7.a(str3);
        }
    }

    public static void a(String str, RemoteMAPException remoteMAPException) {
        Log.i(a("RemoteAmazonDataStorage"), str, remoteMAPException);
    }

    public static void a(String str, wc wcVar, String str2, String str3, Exception exc) {
        Log.e(a(str), str2, exc);
        if (wcVar != null) {
            wcVar.a(str3, 1.0d);
        } else {
            t7.a(str3);
        }
    }

    public static void a(String str, String str2) {
        Log.e(a(str), str2);
    }

    public static void a(String str, String str2, Exception exc, String str3) {
        Log.e(a(str), str2, exc);
        t7.a(str3);
    }

    public static void a(String str, String str2, String str3) {
        Log.e(a(str), str2);
        t7.a(str3);
    }

    public static void a(String str, String str2, Throwable th) {
        Log.e(a(str), str2, th);
    }

    public static void a(String str, String str2, Set set) {
        StringBuilder sb = new StringBuilder("Account not registered: ");
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append("***");
            sb.append(str2.substring(str2.length() - Math.min(2, str2.length())));
        }
        if (set != null) {
            sb.append(". Registered accounts are:");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                sb.append(" ***");
                sb.append(str3.substring(str3.length() - Math.min(2, str3.length())));
            }
        }
        Log.e(a(str), sb.toString(), new IllegalArgumentException());
    }

    public static void a(String str, String str2, Object... objArr) {
        Log.e(a(str), String.format(str2, objArr));
    }

    public static void a(String str, GeneralSecurityException generalSecurityException) {
        Log.w(a("LocalDataStorageV2RSAKeyPairManager"), str, generalSecurityException);
        t7.a("LocalDataStorageV2RSAKeyPairManager:RSAKeyPairGenerationRetryAttempt");
    }

    public static void a(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        int i2 = 0;
        while (i2 < str2.length()) {
            int i3 = i2 + 1000;
            str2.substring(i2, i3 > str2.length() ? str2.length() : i3);
            h4.c();
            i2 = i3;
        }
    }

    public static void b(String str) {
        a(str);
        h4.a();
    }

    public static void b(String str, String str2) {
        Log.i(a(str), str2);
    }

    public static void b(String str, String str2, String str3) {
        Log.i(a(str), str2);
        t7.a(str3);
    }

    public static void b(String str, String str2, Throwable th) {
        Log.w(a(str), str2, th);
    }

    public static void b(String str, String str2, Object... objArr) {
        Log.i(a(str), String.format(str2, objArr));
    }

    public static void c(String str) {
        a(str);
        h4.b();
    }

    public static void c(String str, String str2) {
        a(str);
        h4.a();
        t7.a(str2);
    }

    public static void c(String str, String str2, String str3) {
        Log.w(a(str), str2);
        t7.a(str3);
    }

    public static void c(String str, String str2, Throwable th) {
        Log.wtf(a(str), str2, th);
    }

    public static void c(String str, String str2, Object... objArr) {
        Log.w(a(str), String.format(str2, objArr));
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "No directedId";
        }
        return "***" + str.substring(str.length() - Math.min(2, str.length()));
    }

    public static void d(String str, String str2) {
        Log.w(a(str), str2);
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "EmptyData";
        }
        if (str.length() < 5) {
            Log.w(a("MAPLog"), "Not masking data as length to keep is longer than the original data.");
            return str;
        }
        return str.substring(0, 5) + "***";
    }

    public static void f(String str) {
        f2173a = str;
    }
}
