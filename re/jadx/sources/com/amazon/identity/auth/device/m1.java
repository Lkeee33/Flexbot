package com.amazon.identity.auth.device;

import android.annotation.SuppressLint;
import android.os.UserHandle;
import com.amazon.android.os.MultipleProfileHelper;
import com.amazon.identity.auth.device.utils.ReflectionHelper;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class m1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?> f2078c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UserHandle f2079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2080b;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.UserHandle");
        } catch (ClassNotFoundException unused) {
            o7.a("Cannot find class %s", "android.os.UserHandle");
            cls = null;
        }
        f2078c = cls;
    }

    @SuppressLint({"NewApi"})
    public m1(int i2, Object obj) {
        this.f2080b = i2;
        this.f2079a = (UserHandle) obj;
    }

    public static int a() {
        if (ca.i()) {
            return MultipleProfileHelper.myProfileId();
        }
        if (f2078c == null) {
            return 0;
        }
        try {
            return ((Integer) ReflectionHelper.a("myUserId", "android.os.UserHandle", new Class[0], new Object[0])).intValue();
        } catch (ReflectionHelper.CannotCallMethodException e2) {
            o7.a("AndroidUser", "Cannot get myUserId static field. Error: %s", e2.getMessage());
            return 0;
        }
    }

    public static m1 a(Object obj) {
        if (obj == null || !"android.content.pm.UserInfo".equals(obj.getClass().getName())) {
            o7.a("AndroidUser", "Given Object is not a valid UserInfo class");
            return null;
        }
        try {
            try {
                try {
                    try {
                        int iIntValue = ((Integer) obj.getClass().getField("id").get(obj)).intValue();
                        try {
                            try {
                                try {
                                    try {
                                        ((Integer) obj.getClass().getField("flags").get(obj)).getClass();
                                        return new m1(iIntValue, ReflectionHelper.a("getUserHandle", obj, new Class[0], new Object[0]));
                                    } catch (NoSuchFieldException e2) {
                                        throw new ReflectionHelper.CannotCallMethodException("Field flags cannot be found", e2);
                                    }
                                } catch (IllegalArgumentException e3) {
                                    throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of IllegalArgumentException", e3);
                                }
                            } catch (SecurityException e4) {
                                throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of a security exception", e4);
                            }
                        } catch (IllegalAccessException e5) {
                            throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of IllegalAccessException", e5);
                        }
                    } catch (NoSuchFieldException e6) {
                        throw new ReflectionHelper.CannotCallMethodException("Field id cannot be found", e6);
                    }
                } catch (IllegalArgumentException e7) {
                    throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of IllegalArgumentException", e7);
                }
            } catch (IllegalAccessException e8) {
                throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of IllegalAccessException", e8);
            } catch (SecurityException e9) {
                throw new ReflectionHelper.CannotCallMethodException("Cannot get field because of a security exception", e9);
            }
        } catch (ReflectionHelper.CannotCallMethodException e10) {
            o7.a("AndroidUser", "Cannot construct Android User from User Info", e10);
            return null;
        }
    }

    public final UserHandle b() {
        return this.f2079a;
    }

    public final int c() {
        return this.f2080b;
    }

    public final boolean equals(Object obj) {
        return obj != null && (obj instanceof m1) && this.f2080b == ((m1) obj).f2080b;
    }

    public final int hashCode() {
        return this.f2080b + 31;
    }
}
