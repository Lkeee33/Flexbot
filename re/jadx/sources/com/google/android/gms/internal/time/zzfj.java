package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfj extends zzfm {
    public final zzet zza;
    public final zzet zzb;
    public final int[] zzc;
    public final int zzd;

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    public zzfj(zzet zzetVar, zzet zzetVar2) {
        this.zza = zzetVar;
        this.zzb = zzetVar2;
        int iZza = zzetVar2.zza();
        zzhf.zzc(iZza <= 28, "metadata size too large");
        int[] iArr = new int[iZza];
        this.zzc = iArr;
        long j2 = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < iZza) {
            zzdq zzdqVarZzi = zzi(i2);
            long j3 = zzdqVarZzi.zze | j2;
            if (j3 == j2) {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    } else if (zzdqVarZzi.equals(zzi(iArr[i4] & 31))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1) {
                    iArr[i4] = zzdqVarZzi.zzc ? iArr[i4] | (1 << (i2 + 4)) : i2;
                } else {
                    iArr[i3] = i2;
                    i3++;
                }
            } else {
                iArr[i3] = i2;
                i3++;
            }
            i2++;
            j2 = j3;
        }
        this.zzd = i3;
    }

    public static Object zzf(zzfj zzfjVar, int i2) {
        zzet zzetVar = zzfjVar.zza;
        int iZza = zzetVar.zza();
        return i2 >= iZza ? zzfjVar.zzb.zzd(i2 - iZza) : zzetVar.zzd(i2);
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final Set zzb() {
        return new zzfh(this);
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final void zzc(zzfb zzfbVar, zzem zzemVar) {
        for (int i2 = 0; i2 < this.zzd; i2++) {
            int i3 = this.zzc[i2];
            zzdq zzdqVarZzi = zzi(i3 & 31);
            if (zzdqVarZzi.zzc) {
                zzfbVar.zzb(zzdqVarZzi, new zzfi(this, zzdqVarZzi, i3), zzemVar);
            } else {
                zzet zzetVar = this.zza;
                int iZza = zzetVar.zza();
                if (i3 >= iZza) {
                    zzetVar = this.zzb;
                    i3 -= iZza;
                }
                zzfbVar.zza(zzdqVarZzi, zzdqVarZzi.zzb.cast(zzetVar.zzd(i3)), zzemVar);
            }
        }
    }

    public final zzdq zzi(int i2) {
        zzet zzetVar = this.zza;
        int iZza = zzetVar.zza();
        return i2 >= iZza ? this.zzb.zzb(i2 - iZza) : zzetVar.zzb(i2);
    }
}
