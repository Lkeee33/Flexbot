package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzad extends zzv {
    public final zzaf zza;

    public zzad(zzaf zzafVar, int i2) {
        super(zzafVar.size(), i2);
        this.zza = zzafVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzv
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
