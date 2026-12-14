package com.amazon.identity.auth.device;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakHashMap<Class<?>, Method> f2984a = new WeakHashMap<>();

    public static <T> T a(T t2) throws CloneNotSupportedException {
        T t3;
        if (t2 == null) {
            return null;
        }
        if (t2 instanceof pa) {
            return (T) ((pa) t2).a();
        }
        if ((t2 instanceof String) || (t2 instanceof Integer)) {
            return t2;
        }
        if (!(t2 instanceof Cloneable)) {
            throw new CloneNotSupportedException(DefaultGainProvider$$ExternalSyntheticLambda0.m(t2, "Clone not supported on type "));
        }
        Cloneable cloneable = (Cloneable) t2;
        synchronized (x5.class) {
            try {
                try {
                    Class<?> cls = cloneable.getClass();
                    WeakHashMap<Class<?>, Method> weakHashMap = f2984a;
                    Method method = weakHashMap.get(cls);
                    if (method == null) {
                        method = cls.getMethod("clone", null);
                        method.setAccessible(true);
                        weakHashMap.put(cls, method);
                    }
                    t3 = (T) method.invoke(cloneable, null);
                } catch (Exception e2) {
                    String strConcat = "Clone method failed on the object of type ".concat(cloneable.getClass().getName());
                    o7.a("GenericUtils", strConcat, e2);
                    throw new CloneNotSupportedException(strConcat);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t3;
    }

    public static HashMap a(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            pa paVar = (pa) entry.getValue();
            map2.put((String) entry.getKey(), paVar == null ? null : paVar.a());
        }
        return map2;
    }

    public static boolean a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (webView == null || TextUtils.equals(webView.getUrl(), sslError.getUrl())) {
            return true;
        }
        if (sslErrorHandler == null) {
            return false;
        }
        sslErrorHandler.cancel();
        return false;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 == null || obj2.getClass() != obj2.getClass()) {
            return false;
        }
        return obj.equals(obj2);
    }
}
