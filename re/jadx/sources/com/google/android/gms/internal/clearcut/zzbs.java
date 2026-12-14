package com.google.android.gms.internal.clearcut;

import com.google.protobuf.ExtensionRegistry;

/* JADX INFO: loaded from: classes8.dex */
public final class zzbs {
    private static final Class<?> zzgl = zzak();

    private static Class<?> zzak() {
        try {
            int i2 = ExtensionRegistry.$r8$clinit;
            return ExtensionRegistry.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzbt zzal() {
        Class<?> cls = zzgl;
        if (cls != null) {
            try {
                return (zzbt) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
            } catch (Exception unused) {
            }
        }
        return zzbt.zzgo;
    }
}
