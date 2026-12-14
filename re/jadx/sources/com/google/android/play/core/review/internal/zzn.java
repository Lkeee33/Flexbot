package com.google.android.play.core.review.internal;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzn extends zzj {
    public final /* synthetic */ zzt zza;

    public zzn(zzt zztVar) {
        this.zza = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        zzt zztVar = this.zza;
        if (zztVar.zzn != null) {
            zztVar.zzc.zzd("Unbind from service.", new Object[0]);
            zztVar.zzb.unbindService(zztVar.zzm);
            zztVar.zzh = false;
            zztVar.zzn = null;
            zztVar.zzm = null;
        }
        zztVar.zzt();
    }
}
