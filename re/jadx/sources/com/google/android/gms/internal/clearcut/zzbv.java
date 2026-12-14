package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzbv extends zzbu<zzcg.zze> {
    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final zzby<zzcg.zze> zza(Object obj) {
        return ((zzcg.zzd) obj).zzjv;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final void zza(zzfr zzfrVar, Map.Entry<?, ?> entry) throws IOException {
        switch (zzbw.zzgq[((zzcg.zze) entry.getKey()).zzjx.ordinal()]) {
            case 1:
                ((zzbp) zzfrVar).zza(66321687, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((zzbp) zzfrVar).zza(((Float) entry.getValue()).floatValue(), 66321687);
                break;
            case 3:
                ((zzbp) zzfrVar).zzi(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((zzbp) zzfrVar).zza(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((zzbp) zzfrVar).zzc(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((zzbp) zzfrVar).zzc(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((zzbp) zzfrVar).zzf(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((zzbp) zzfrVar).zzb(66321687, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((zzbp) zzfrVar).zzd(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((zzbp) zzfrVar).zzm(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((zzbp) zzfrVar).zzj(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((zzbp) zzfrVar).zze(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((zzbp) zzfrVar).zzb(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((zzbp) zzfrVar).zzc(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((zzbp) zzfrVar).zza(66321687, (zzbb) entry.getValue());
                break;
            case 16:
                ((zzbp) zzfrVar).zzfo.zza(66321687, (String) entry.getValue());
                break;
            case 17:
                ((zzbp) zzfrVar).zzb(66321687, entry.getValue(), zzea.zzcm().zze(entry.getValue().getClass()));
                break;
            case 18:
                ((zzbp) zzfrVar).zza(66321687, entry.getValue(), zzea.zzcm().zze(entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final void zza(Map.Entry entry) {
        ((zzcg.zze) entry.getKey()).getClass();
    }

    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final zzby<zzcg.zze> zzb(Object obj) {
        zzcg.zzd zzdVar = (zzcg.zzd) obj;
        zzby<zzcg.zze> zzbyVar = zzdVar.zzjv;
        if (!zzbyVar.zzgu) {
            return zzbyVar;
        }
        zzby<zzcg.zze> zzbyVar2 = (zzby) zzbyVar.clone();
        zzdVar.zzjv = zzbyVar2;
        return zzbyVar2;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final void zzc(Object obj) {
        zzby<zzcg.zze> zzbyVar = ((zzcg.zzd) obj).zzjv;
        if (zzbyVar.zzgu) {
            return;
        }
        zzbyVar.zzgt.zzv();
        zzbyVar.zzgu = true;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbu
    public final boolean zze(zzdo zzdoVar) {
        return zzdoVar instanceof zzcg.zzd;
    }
}
