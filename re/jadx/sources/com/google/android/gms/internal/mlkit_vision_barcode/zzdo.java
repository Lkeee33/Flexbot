package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzdo extends zzcs {
    public final transient Object[] zza;
    public final transient int zzb;
    public final transient int zzc = 1;

    public zzdo(Object[] objArr, int i2) {
        this.zza = objArr;
        this.zzb = i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzaz.zza(i2, this.zzc, "index");
        Object obj = this.zza[i2 + i2 + this.zzb];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
