package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzcq extends zzbd {
    public final zzcs zza;

    public zzcq(zzcs zzcsVar, int i2) {
        super(zzcsVar.size(), i2);
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbd
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
