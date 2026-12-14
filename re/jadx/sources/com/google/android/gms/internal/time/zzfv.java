package com.google.android.gms.internal.time;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfv extends zzfp {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzfo zzc;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
    public final class zza {
        public static boolean zza() {
            return zzfv.zzt();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z2 = true;
        if (str != null && !"robolectric".equals(str)) {
            z2 = false;
        }
        zzb = z2;
        zzc = new zzfo() { // from class: com.google.android.gms.internal.time.zzfv.1
            @Override // com.google.android.gms.internal.time.zzfo
            public final zzdh zza() {
                return zzdh.zza;
            }
        };
    }

    public static Class<?> zzp() {
        return VMStack.getStackClass2();
    }

    public static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zzt() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public final zzep zze(String str) {
        return zzga.zze(str);
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public final zzfo zzh() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public final zzgg zzj() {
        return zzgb.zzb();
    }
}
