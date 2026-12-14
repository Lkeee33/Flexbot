package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzdc extends zzdq {
    @Override // com.google.android.gms.internal.time.zzdq
    public final void zzb(Object obj, zzem zzemVar) {
        zzgs zzgsVar = (zzgs) obj;
        if (zzgsVar == null) {
            return;
        }
        zzgp zzgpVar = zzgsVar.zzc.zzd;
        zzgpVar.getClass();
        int i2 = 0;
        while (true) {
            if (!(i2 < zzgpVar.zza() - zzgpVar.zzb())) {
                return;
            }
            if (i2 >= zzgpVar.zza() - zzgpVar.zzb()) {
                throw new NoSuchElementException();
            }
            Object obj2 = zzgpVar.zzb.zzb[zzgpVar.zzb() + i2];
            i2++;
            Map.Entry entry = (Map.Entry) obj2;
            if (((Set) entry.getValue()).isEmpty()) {
                zzemVar.zza(null, (String) entry.getKey());
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    zzemVar.zza(it.next(), (String) entry.getKey());
                }
            }
        }
    }
}
