package com.google.android.gms.internal.vision;

import com.google.protobuf.ExtensionRegistry;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfj {
    private static final Class<?> zzte = zzee();

    private static Class<?> zzee() {
        try {
            int i2 = ExtensionRegistry.$r8$clinit;
            return ExtensionRegistry.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzfk zzef() {
        if (zzte != null) {
            try {
                return zzp("newInstance");
            } catch (Exception unused) {
            }
        }
        return new zzfk();
    }

    public static zzfk zzeg() {
        if (zzte != null) {
            try {
                return zzp("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return zzfk.zzti;
    }

    public static zzfk zzeh() {
        zzfk zzfkVarZzp;
        if (zzte != null) {
            try {
                zzfkVarZzp = zzp("loadGeneratedRegistry");
            } catch (Exception unused) {
                zzfkVarZzp = null;
            }
        } else {
            zzfkVarZzp = null;
        }
        if (zzfkVarZzp == null) {
            zzfkVarZzp = zzfk.zzeh();
        }
        return zzfkVarZzp == null ? zzeg() : zzfkVarZzp;
    }

    private static final zzfk zzp(String str) throws Exception {
        return (zzfk) zzte.getDeclaredMethod(str, null).invoke(null, null);
    }
}
