package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfd implements zzey {
    @Override // com.google.android.gms.internal.time.zzey
    public final void zza(zzdq zzdqVar, Iterator it, zzem zzemVar) {
        zzhf.zzd(zzdqVar.zzc, "non repeating key");
        if (!zzdqVar.zzd || zzfp.zza() <= 20) {
            zzdqVar.zza(it, zzemVar);
            return;
        }
        while (it.hasNext()) {
            zzemVar.zza(it.next(), zzdqVar.zza);
        }
    }
}
