package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzay extends zzam {
    public final /* synthetic */ zzba zza;
    public final Object zzb;
    public int zzc;

    public zzay(zzba zzbaVar, int i2) {
        this.zza = zzbaVar;
        this.zzb = zzba.zzg(zzbaVar, i2);
        this.zzc = i2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzba zzbaVar = this.zza;
        Map mapZzl = zzbaVar.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return zzba.zzj(zzbaVar, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzam, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzba zzbaVar = this.zza;
        Map mapZzl = zzbaVar.zzl();
        Object obj2 = this.zzb;
        if (mapZzl != null) {
            return mapZzl.put(obj2, obj);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            zzbaVar.put(obj2, obj);
            return null;
        }
        Object objZzj = zzba.zzj(zzbaVar, i2);
        zzba.zzn(zzbaVar, this.zzc, obj);
        return objZzj;
    }

    public final void zza() {
        int i2 = this.zzc;
        Object obj = this.zzb;
        zzba zzbaVar = this.zza;
        if (i2 == -1 || i2 >= zzbaVar.size() || !zzw.zza(obj, zzba.zzg(zzbaVar, this.zzc))) {
            this.zzc = zzbaVar.zzw(obj);
        }
    }
}
