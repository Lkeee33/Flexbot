package com.amazon.identity.auth.device.utils;

import android.app.ActivityManager;
import android.text.TextUtils;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.fd;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.x5;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ReflectionHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f2861a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f2862b = new ConcurrentHashMap();

    /* JADX INFO: compiled from: DCP */
    public static class CannotCallMethodException extends Exception {
        private static final long serialVersionUID = 1;

        public CannotCallMethodException(String str) {
            super(str);
        }

        public CannotCallMethodException(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f2863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class[] f2865c;

        public a(Class<?> cls, String str, Class... clsArr) {
            this.f2863a = cls;
            this.f2864b = str;
            this.f2865c = clsArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.f2864b, aVar.f2864b) && Arrays.equals(this.f2865c, aVar.f2865c) && x5.a(this.f2863a, aVar.f2863a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Class cls = this.f2863a;
            int iHashCode = ((cls == null ? 0 : cls.hashCode()) + 31) * 31;
            String str = this.f2864b;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f2865c);
        }
    }

    private static Object a(String str, Class cls, Object obj, Class[] clsArr, Object... objArr) throws CannotCallMethodException {
        try {
            Method methodA = a(cls, str, clsArr);
            if (methodA != null) {
                return methodA.invoke(obj, objArr);
            }
            throw new CannotCallMethodException("Method " + str + " cannot be found or accessed!");
        } catch (IllegalAccessException e2) {
            throw new CannotCallMethodException("IllegalAccessException calling method", e2);
        } catch (IllegalArgumentException e3) {
            throw new CannotCallMethodException("IllegalArguemntException calling method", e3);
        } catch (SecurityException e4) {
            throw new CannotCallMethodException(e4.getMessage(), e4);
        } catch (InvocationTargetException e5) {
            o7.a("ReflectionHelper", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Exception thrown while calling method ", str), e5.getCause());
            throw new CannotCallMethodException("Exception calling method", e5);
        }
    }

    public static Object a(String str, Object obj, Class[] clsArr, Object... objArr) throws CannotCallMethodException {
        return a(str, obj.getClass(), obj, clsArr, objArr);
    }

    public static Object a(String str, String str2, Class[] clsArr, Object... objArr) throws CannotCallMethodException {
        Class<?> cls;
        Class cls2;
        if (TextUtils.isEmpty(str2)) {
            cls2 = null;
        } else {
            fd fdVar = (fd) f2861a.get(str2);
            if (fdVar == null) {
                try {
                    cls = Class.forName(str2);
                } catch (ClassNotFoundException unused) {
                    o7.d("ReflectionHelper", "Failed to locate class named " + str2 + ". If this is not a Kindle device, you can ignore this warning.");
                    cls = null;
                }
                fd fdVar2 = new fd(cls);
                f2861a.put(str2, fdVar2);
                fdVar = fdVar2;
            }
            cls2 = (Class) fdVar.b();
        }
        if (cls2 != null) {
            return a(str, cls2, null, clsArr, objArr);
        }
        String strConcat = "Cannot find class ".concat(str2);
        o7.a("ReflectionHelper", strConcat);
        throw new CannotCallMethodException(strConcat);
    }

    public static Object a(Class[] clsArr, Object... objArr) throws CannotCallMethodException {
        return a("getCurrentUser", ActivityManager.class, null, clsArr, objArr);
    }

    private static Method a(Class cls, String str, Class[] clsArr) {
        Method method;
        a aVar = new a(cls, str, clsArr);
        fd fdVar = (fd) f2862b.get(aVar);
        if (fdVar == null) {
            try {
                method = cls.getMethod(str, clsArr);
            } catch (IllegalArgumentException unused) {
                o7.a("ReflectionHelper", "IllegalArguemntException calling method");
                method = null;
            } catch (NoSuchMethodException unused2) {
                o7.a("ReflectionHelper", "Method cannot be found. Are you sure it is public?");
                method = null;
            } catch (SecurityException e2) {
                o7.a("ReflectionHelper", "Security Exception! Error: " + e2.getMessage());
                method = null;
            }
            fdVar = new fd(method);
            f2862b.put(aVar, fdVar);
        }
        return (Method) fdVar.b();
    }
}
