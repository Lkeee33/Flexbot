package com.amazon.identity.auth.device;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.amazon.identity.platform.setting.PlatformSettings;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, Boolean> f1802a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile long f1803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f1804c;

    static {
        new HashMap();
        f1803b = 60000L;
        f1804c = false;
    }

    public static void a(Context context) {
        f1804c = PlatformSettings.a(context).a(false, "persist.enable.debugging.logs").booleanValue();
        f1803b = Long.parseLong(PlatformSettings.a(context).a("persist.map.usage.report.interval", String.valueOf(f1803b)));
    }

    public static void a(String str) {
        if (f1804c) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(stackTraceString.getBytes());
                Boolean boolPut = f1802a.put(Base64.encodeToString(messageDigest.digest(), 0), Boolean.TRUE);
                o7.b("MAP_OUT_BINDER");
                if (boolPut == null || !boolPut.booleanValue()) {
                    o7.c("HASH_STACK_TRACE");
                }
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }
}
