package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdj extends zzjn<zzdj> {
    public String value = null;
    public Integer zzof;
    public Integer zzog;

    public zzdj() {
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
                try {
                    this.zzof = Integer.valueOf(zzeb.zzx(zzjkVar.zzdt()));
                } catch (IllegalArgumentException unused) {
                    zzjkVar.zzbt(i2);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                int i3 = zzjkVar.zzadc;
                try {
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt <= 0 || iZzdt > 12) {
                        StringBuilder sb = new StringBuilder(50);
                        sb.append(iZzdt);
                        sb.append(" is not a valid enum BarcodeValueFormat");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.zzog = Integer.valueOf(iZzdt);
                } catch (IllegalArgumentException unused2) {
                    zzjkVar.zzbt(i3);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 26) {
                this.value = zzjkVar.readString();
            } else if (!zza(zzjkVar, iZzdq)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Integer num = this.zzof;
        if (num != null) {
            zzjlVar.zze(1, num.intValue());
        }
        Integer num2 = this.zzog;
        if (num2 != null) {
            zzjlVar.zze(2, num2.intValue());
        }
        String str = this.value;
        if (str != null) {
            zzjlVar.zza(3, str);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        Integer num = this.zzof;
        if (num != null) {
            iZzt += zzjl.zzi(1, num.intValue());
        }
        Integer num2 = this.zzog;
        if (num2 != null) {
            iZzt += zzjl.zzi(2, num2.intValue());
        }
        String str = this.value;
        return str != null ? zzjl.zzb(3, str) + iZzt : iZzt;
    }
}
