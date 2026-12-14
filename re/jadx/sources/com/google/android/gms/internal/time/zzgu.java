package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgu extends zzgv {
    public final zzgt zza;

    public zzgu(zzgt zzgtVar, zzek zzekVar, int i2) {
        super(zzekVar, i2);
        this.zza = zzgtVar;
        StringBuilder sb = new StringBuilder("%");
        zzekVar.zzh(sb);
        sb.append(true != zzekVar.zzk() ? 't' : 'T');
        sb.append(zzgtVar.zza());
    }

    public static zzgv zza(zzgt zzgtVar, zzek zzekVar, int i2) {
        return new zzgu(zzgtVar, zzekVar, i2);
    }

    @Override // com.google.android.gms.internal.time.zzgv
    public final void zzb(zzei zzeiVar, Object obj) {
        zzeiVar.zze(obj, this.zza, this.zzb);
    }
}
