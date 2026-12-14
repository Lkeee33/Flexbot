package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcm extends zzck {
    public final zzco zza;

    public zzcm(zzco zzcoVar, int i2) {
        super(zzcoVar.size(), i2);
        this.zza = zzcoVar;
    }

    @Override // com.google.android.gms.internal.time.zzck
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
