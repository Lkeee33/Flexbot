package com.amazon.identity.auth.device;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.amazon.identity.auth.device.utils.ReflectionHelper;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReflectionHelper f2104a = new ReflectionHelper();

    @TargetApi(17)
    public final String a(Context context, String str) {
        if (!ca.g()) {
            return a(str);
        }
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        o7.b("SystemPropertiesWrapper");
        return Settings.Global.getString(context.getContentResolver(), str);
    }

    public final String a(String str) {
        Object objA;
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        o7.b("SystemPropertiesWrapper");
        Class[] clsArr = {String.class};
        Object[] objArr = {str};
        try {
            this.f2104a.getClass();
            objA = ReflectionHelper.a("get", "android.os.SystemProperties", clsArr, objArr);
        } catch (ReflectionHelper.CannotCallMethodException unused) {
            Locale locale = Locale.US;
            o7.a("SystemPropertiesWrapper", "Cannot call such method get in SystemProperties in Android " + Build.VERSION.SDK_INT);
            objA = null;
        }
        return (String) objA;
    }
}
