package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdq extends zzjn<zzdq> {
    public zzcz$zzf$zzb zzpl;
    public Long zzpm = null;
    public Long zzpn = null;
    public Long zzpo = null;
    public Long zzpp = null;

    public zzdq() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                break;
            }
            if (iZzdq == 8) {
                int i2 = zzjkVar.zzadc;
                int iZzdt = zzjkVar.zzdt();
                if (iZzdt == 0 || iZzdt == 1 || iZzdt == 2 || iZzdt == 3) {
                    this.zzpl = zzcz$zzf$zzb.zzu(iZzdt);
                } else {
                    zzjkVar.zzbt(i2);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                this.zzpm = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 24) {
                this.zzpn = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 32) {
                this.zzpp = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 40) {
                this.zzpo = Long.valueOf(zzjkVar.zzdu());
            } else if (!zza(zzjkVar, iZzdq)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzcz$zzf$zzb zzcz_zzf_zzb = this.zzpl;
        if (zzcz_zzf_zzb != null && zzcz_zzf_zzb != null) {
            zzjlVar.zze(1, zzcz_zzf_zzb.zzr());
        }
        Long l2 = this.zzpm;
        if (l2 != null) {
            zzjlVar.zzi(2, l2.longValue());
        }
        Long l3 = this.zzpn;
        if (l3 != null) {
            zzjlVar.zzi(3, l3.longValue());
        }
        Long l4 = this.zzpp;
        if (l4 != null) {
            zzjlVar.zzi(4, l4.longValue());
        }
        Long l5 = this.zzpo;
        if (l5 != null) {
            zzjlVar.zzi(5, l5.longValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        zzcz$zzf$zzb zzcz_zzf_zzb = this.zzpl;
        if (zzcz_zzf_zzb != null && zzcz_zzf_zzb != null) {
            iZzt += zzjl.zzi(1, zzcz_zzf_zzb.zzr());
        }
        Long l2 = this.zzpm;
        if (l2 != null) {
            iZzt += zzjl.zzd(2, l2.longValue());
        }
        Long l3 = this.zzpn;
        if (l3 != null) {
            iZzt += zzjl.zzd(3, l3.longValue());
        }
        Long l4 = this.zzpp;
        if (l4 != null) {
            iZzt += zzjl.zzd(4, l4.longValue());
        }
        Long l5 = this.zzpo;
        return l5 != null ? zzjl.zzd(5, l5.longValue()) + iZzt : iZzt;
    }
}
