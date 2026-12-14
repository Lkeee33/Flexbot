package com.google.android.gms.internal.time;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzex extends zzfb {
    public final HashMap zza;
    public final HashMap zzb;
    public final zzez zzc;
    public final zzey zzd;

    public /* synthetic */ zzex(zzew zzewVar) {
        HashMap map = new HashMap();
        this.zza = map;
        HashMap map2 = new HashMap();
        this.zzb = map2;
        map.putAll(zzewVar.zzc);
        map2.putAll(zzewVar.zzd);
        this.zzc = zzewVar.zze;
        this.zzd = zzewVar.zzf;
    }

    @Override // com.google.android.gms.internal.time.zzfb
    public final void zza(zzdq zzdqVar, Object obj, zzem zzemVar) {
        zzez zzezVar = (zzez) this.zza.get(zzdqVar);
        if (zzezVar != null) {
            zzezVar.zza(zzdqVar, obj, zzemVar);
        } else {
            this.zzc.zza(zzdqVar, obj, zzemVar);
        }
    }

    @Override // com.google.android.gms.internal.time.zzfb
    public final void zzb(zzdq zzdqVar, Iterator it, zzem zzemVar) {
        zzey zzeyVar = (zzey) this.zzb.get(zzdqVar);
        if (zzeyVar != null) {
            zzeyVar.zza(zzdqVar, it, zzemVar);
            return;
        }
        zzey zzeyVar2 = this.zzd;
        if (zzeyVar2 != null && !this.zza.containsKey(zzdqVar)) {
            zzeyVar2.zza(zzdqVar, it, zzemVar);
        } else {
            while (it.hasNext()) {
                zza(zzdqVar, it.next(), zzemVar);
            }
        }
    }
}
