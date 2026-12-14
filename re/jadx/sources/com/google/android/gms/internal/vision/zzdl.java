package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdl extends zzjn<zzdl> {
    public zzcz$zzc$zzb zzoj;
    public String url = null;
    public Boolean zzoi = null;
    public Long zzok = null;
    public Long zzol = null;
    public Long zzom = null;
    public String zzon = null;

    public zzdl() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                break;
            }
            if (iZzdq != 10) {
                if (iZzdq == 16) {
                    this.zzoi = Boolean.valueOf(zzjkVar.zzdt() != 0);
                } else if (iZzdq == 24) {
                    int i2 = zzjkVar.zzadc;
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt == 0 || iZzdt == 1 || iZzdt == 2 || iZzdt == 3) {
                        this.zzoj = zzcz$zzc$zzb.zzs(iZzdt);
                    } else {
                        zzjkVar.zzbt(i2);
                        zza(zzjkVar, iZzdq);
                    }
                } else if (iZzdq == 32) {
                    this.zzok = Long.valueOf(zzjkVar.zzdu());
                } else if (iZzdq == 40) {
                    this.zzol = Long.valueOf(zzjkVar.zzdu());
                } else if (iZzdq == 48) {
                    this.zzom = Long.valueOf(zzjkVar.zzdu());
                } else if (iZzdq == 58) {
                    this.zzon = zzjkVar.readString();
                } else if (!zza(zzjkVar, iZzdq)) {
                    break;
                }
            } else {
                this.url = zzjkVar.readString();
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        String str = this.url;
        if (str != null) {
            zzjlVar.zza(1, str);
        }
        Boolean bool = this.zzoi;
        if (bool != null) {
            zzjlVar.zzb(2, bool.booleanValue());
        }
        zzcz$zzc$zzb zzcz_zzc_zzb = this.zzoj;
        if (zzcz_zzc_zzb != null && zzcz_zzc_zzb != null) {
            zzjlVar.zze(3, zzcz_zzc_zzb.zzr());
        }
        Long l2 = this.zzok;
        if (l2 != null) {
            zzjlVar.zzi(4, l2.longValue());
        }
        Long l3 = this.zzol;
        if (l3 != null) {
            zzjlVar.zzi(5, l3.longValue());
        }
        Long l4 = this.zzom;
        if (l4 != null) {
            zzjlVar.zzi(6, l4.longValue());
        }
        String str2 = this.zzon;
        if (str2 != null) {
            zzjlVar.zza(7, str2);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        String str = this.url;
        if (str != null) {
            iZzt += zzjl.zzb(1, str);
        }
        Boolean bool = this.zzoi;
        if (bool != null) {
            bool.getClass();
            iZzt += zzjl.zzav(2) + 1;
        }
        zzcz$zzc$zzb zzcz_zzc_zzb = this.zzoj;
        if (zzcz_zzc_zzb != null && zzcz_zzc_zzb != null) {
            iZzt += zzjl.zzi(3, zzcz_zzc_zzb.zzr());
        }
        Long l2 = this.zzok;
        if (l2 != null) {
            iZzt += zzjl.zzd(4, l2.longValue());
        }
        Long l3 = this.zzol;
        if (l3 != null) {
            iZzt += zzjl.zzd(5, l3.longValue());
        }
        Long l4 = this.zzom;
        if (l4 != null) {
            iZzt += zzjl.zzd(6, l4.longValue());
        }
        String str2 = this.zzon;
        return str2 != null ? zzjl.zzb(7, str2) + iZzt : iZzt;
    }
}
