package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzn extends zzh {
    public final zzp zza;

    public zzn(zzp zzpVar, int i2) {
        super(zzpVar.size(), i2);
        this.zza = zzpVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzh
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
