package com.google.android.gms.internal.time;

import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzew {
    private static final zzez zza = new zzeu();
    private static final zzey zzb = new zzev();
    public final zzez zze;
    public final HashMap zzc = new HashMap();
    public final HashMap zzd = new HashMap();
    public zzey zzf = null;

    public final void zzg(zzdq zzdqVar) {
        zzhf.zza(zzdqVar, "key");
        boolean z2 = zzdqVar.zzc;
        HashMap map = this.zzd;
        HashMap map2 = this.zzc;
        if (!z2) {
            zzez zzezVar = zza;
            zzhf.zza(zzdqVar, "key");
            map.remove(zzdqVar);
            map2.put(zzdqVar, zzezVar);
            return;
        }
        zzey zzeyVar = zzb;
        zzhf.zza(zzdqVar, "key");
        zzhf.zzc(zzdqVar.zzc, "key must be repeating");
        map2.remove(zzdqVar);
        map.put(zzdqVar, zzeyVar);
    }
}
