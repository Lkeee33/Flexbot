package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzah {
    public Object[] zza = new Object[8];
    public int zzb = 0;
    public zzag zzc;

    public final void zza(String str, Feature feature) {
        int i2 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i3 = i2 + i2;
        if (i3 > length) {
            this.zza = Arrays.copyOf(objArr, zzaa.zza(length, i3));
        }
        zzw.zza(str, feature);
        Object[] objArr2 = this.zza;
        int i4 = this.zzb;
        int i5 = i4 + i4;
        objArr2[i5] = str;
        objArr2[i5 + 1] = feature;
        this.zzb = i4 + 1;
    }
}
