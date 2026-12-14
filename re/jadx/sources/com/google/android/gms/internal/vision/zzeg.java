package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzeg {
    private static final Class<?> zzrm = zzk("libcore.io.Memory");
    private static final boolean zzrn;

    static {
        zzrn = zzk("org.robolectric.Robolectric") != null;
    }

    public static boolean zzck() {
        return (zzrm == null || zzrn) ? false : true;
    }

    public static Class<?> zzcl() {
        return zzrm;
    }

    private static <T> Class<T> zzk(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
