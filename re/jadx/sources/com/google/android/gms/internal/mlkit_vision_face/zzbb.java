package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbb extends zzaq {
    public final /* synthetic */ zzbd zza;
    public final Object zzb;
    public int zzc;

    public zzbb(zzbd zzbdVar, int i2) {
        this.zza = zzbdVar;
        this.zzb = zzbd.zzg(zzbdVar, i2);
        this.zzc = i2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzbd zzbdVar = this.zza;
        Map mapZzl = zzbdVar.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return zzbd.zzj(zzbdVar, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzaq, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzbd zzbdVar = this.zza;
        Map mapZzl = zzbdVar.zzl();
        Object obj2 = this.zzb;
        if (mapZzl != null) {
            return mapZzl.put(obj2, obj);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            zzbdVar.put(obj2, obj);
            return null;
        }
        Object objZzj = zzbd.zzj(zzbdVar, i2);
        zzbd.zzm(zzbdVar, this.zzc, obj);
        return objZzj;
    }

    public final void zza() {
        int i2 = this.zzc;
        Object obj = this.zzb;
        zzbd zzbdVar = this.zza;
        if (i2 == -1 || i2 >= zzbdVar.size() || !zzx.zza(obj, zzbd.zzg(zzbdVar, this.zzc))) {
            this.zzc = zzbdVar.zzv(obj);
        }
    }
}
