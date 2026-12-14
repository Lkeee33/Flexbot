package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzds extends zzdw {
    public final /* synthetic */ zzdw zza;
    public final /* synthetic */ zzdw zzb;

    public zzds(zzdw zzdwVar, zzdw zzdwVar2) {
        this.zza = zzdwVar;
        this.zzb = zzdwVar2;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        zzdw zzdwVar = this.zzb;
        try {
            this.zza.zzb();
        } finally {
            zzdwVar.zzb();
        }
    }
}
