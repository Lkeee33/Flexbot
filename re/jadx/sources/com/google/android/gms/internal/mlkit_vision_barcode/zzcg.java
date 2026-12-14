package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzcg extends zzbs {
    public final /* synthetic */ zzci zza;
    public final Object zzb;
    public int zzc;

    public zzcg(zzci zzciVar, int i2) {
        this.zza = zzciVar;
        this.zzb = zzci.zzg(zzciVar, i2);
        this.zzc = i2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzci zzciVar = this.zza;
        Map mapZzl = zzciVar.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return zzci.zzj(zzciVar, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbs, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzci zzciVar = this.zza;
        Map mapZzl = zzciVar.zzl();
        Object obj2 = this.zzb;
        if (mapZzl != null) {
            return mapZzl.put(obj2, obj);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            zzciVar.put(obj2, obj);
            return null;
        }
        Object objZzj = zzci.zzj(zzciVar, i2);
        zzci.zzn(zzciVar, this.zzc, obj);
        return objZzj;
    }

    public final void zza() {
        int i2 = this.zzc;
        Object obj = this.zzb;
        zzci zzciVar = this.zza;
        if (i2 == -1 || i2 >= zzciVar.size() || !zzax.zza(obj, zzci.zzg(zzciVar, this.zzc))) {
            this.zzc = zzciVar.zzw(obj);
        }
    }
}
