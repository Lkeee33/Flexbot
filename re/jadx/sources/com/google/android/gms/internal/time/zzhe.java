package com.google.android.gms.internal.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzhe {
    private static final String[] zza = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    private static final zzhi zzb;

    static {
        zzhi zzhjVar;
        for (int i2 = 0; i2 < 2; i2++) {
            zzhjVar = null;
            try {
                zzhjVar = (zzhi) Class.forName(zza[i2]).asSubclass(zzhi.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (zzhjVar != null) {
                zzb = zzhjVar;
            }
        }
        zzhjVar = new zzhj();
        zzb = zzhjVar;
    }

    public static StackTraceElement zza(Class cls, int i2) {
        zzhf.zza(cls, TypedValues.AttributesType.S_TARGET);
        return zzb.zza(cls);
    }

    public static StackTraceElement[] zzb(Class cls, int i2, int i3) {
        if (i2 > 0 || i2 == -1) {
            return zzb.zzb(cls, i2);
        }
        throw new IllegalArgumentException("invalid maximum depth: 0");
    }
}
