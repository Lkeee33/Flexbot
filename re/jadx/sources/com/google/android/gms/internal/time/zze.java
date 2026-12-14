package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zze extends zzef {
    public static final zzdq zza = zzf.zza;
    public int zzc;

    public final zzec zza(Level level) {
        if (!this.zza.zzc(level)) {
            return zzef.zzb;
        }
        int i2 = this.zzc != -1 ? 0 : 326;
        this.zzc = -1;
        zzd zzdVar = new zzd(this, level);
        zzdq zzdqVar = zza;
        zzhf.zza(zzdqVar, "metadata key");
        zzdVar.zzk(zzdqVar, i2);
        return zzdVar;
    }
}
