package com.google.android.gms.internal.time;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzgv {
    public final int zza;
    public final zzek zzb;

    public zzgv(zzek zzekVar, int i2) {
        if (zzekVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid index: "));
        }
        this.zza = i2;
        this.zzb = zzekVar;
    }

    public abstract void zzb(zzei zzeiVar, Object obj);
}
