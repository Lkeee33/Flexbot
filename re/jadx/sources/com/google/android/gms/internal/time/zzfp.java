package com.google.android.gms.internal.time;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzfp {
    private static String zza = "com.google.android.gms.internal.time.zzfv";
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = {"com.google.android.gms.internal.time.zzfv", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzhh.zza();
    }

    public static long zzb() {
        zzfn.zza.getClass();
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public static zzep zzd(String str) {
        return zzfn.zza.zze(str);
    }

    public static zzet zzf() {
        return zzi().zza();
    }

    public static zzfo zzg() {
        return zzfn.zza.zzh();
    }

    public static zzgg zzi() {
        return zzfn.zza.zzj();
    }

    public static zzgs zzk() {
        return zzi().zzc();
    }

    public static String zzl() {
        zzfn.zza.getClass();
        return "platform: Android";
    }

    public static boolean zzn(String str, Level level, boolean z2) {
        zzi().zzd(str, level, z2);
        return false;
    }

    public abstract zzep zze(String str);

    public abstract zzfo zzh();

    public zzgg zzj() {
        return zzgg.zze();
    }
}
