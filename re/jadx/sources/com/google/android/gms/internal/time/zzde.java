package com.google.android.gms.internal.time;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzde extends zzet {
    public Object[] zza = new Object[8];
    public int zzb = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i2 = 0; i2 < this.zzb; i2++) {
            sb.append(" '");
            sb.append(zzb(i2));
            sb.append("': ");
            sb.append(zzd(i2));
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final zzdq zzb(int i2) {
        if (i2 < this.zzb) {
            return (zzdq) this.zza[i2 + i2];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final Object zzc(zzdq zzdqVar) {
        int iZzh = zzh(zzdqVar);
        if (iZzh == -1) {
            return null;
        }
        return zzdqVar.zzb.cast(this.zza[iZzh + iZzh + 1]);
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final Object zzd(int i2) {
        if (i2 < this.zzb) {
            return this.zza[i2 + i2 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    public final void zze(zzdq zzdqVar, Object obj) {
        int iZzh;
        if (!zzdqVar.zzc && (iZzh = zzh(zzdqVar)) != -1) {
            zzhf.zza(obj, "metadata value");
            this.zza[iZzh + iZzh + 1] = obj;
            return;
        }
        int i2 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i2 + i2 > length) {
            this.zza = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.zza;
        int i3 = this.zzb;
        zzhf.zza(zzdqVar, "metadata key");
        objArr2[i3 + i3] = zzdqVar;
        Object[] objArr3 = this.zza;
        int i4 = this.zzb;
        zzhf.zza(obj, "metadata value");
        objArr3[i4 + i4 + 1] = obj;
        this.zzb++;
    }

    public final int zzh(zzdq zzdqVar) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            if (this.zza[i2 + i2].equals(zzdqVar)) {
                return i2;
            }
        }
        return -1;
    }
}
