package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdo extends zzjn<zzdo> {
    public Float zzpc = null;
    public Float zzpd = null;
    public Float zzpe = null;
    public Float zzpf = null;
    public Float zzpg = null;
    public Float zzph = null;

    public zzdo() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                break;
            }
            if (iZzdq == 13) {
                this.zzpc = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 21) {
                this.zzpd = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 29) {
                this.zzpe = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 37) {
                this.zzpf = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 45) {
                this.zzpg = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 53) {
                this.zzph = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (!zza(zzjkVar, iZzdq)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Float f2 = this.zzpc;
        if (f2 != null) {
            zzjlVar.zza(f2.floatValue(), 1);
        }
        Float f3 = this.zzpd;
        if (f3 != null) {
            zzjlVar.zza(f3.floatValue(), 2);
        }
        Float f4 = this.zzpe;
        if (f4 != null) {
            zzjlVar.zza(f4.floatValue(), 3);
        }
        Float f5 = this.zzpf;
        if (f5 != null) {
            zzjlVar.zza(f5.floatValue(), 4);
        }
        Float f6 = this.zzpg;
        if (f6 != null) {
            zzjlVar.zza(f6.floatValue(), 5);
        }
        Float f7 = this.zzph;
        if (f7 != null) {
            zzjlVar.zza(f7.floatValue(), 6);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        Float f2 = this.zzpc;
        if (f2 != null) {
            f2.getClass();
            iZzt += zzjl.zzav(1) + 4;
        }
        Float f3 = this.zzpd;
        if (f3 != null) {
            f3.getClass();
            iZzt += zzjl.zzav(2) + 4;
        }
        Float f4 = this.zzpe;
        if (f4 != null) {
            f4.getClass();
            iZzt += zzjl.zzav(3) + 4;
        }
        Float f5 = this.zzpf;
        if (f5 != null) {
            f5.getClass();
            iZzt += zzjl.zzav(4) + 4;
        }
        Float f6 = this.zzpg;
        if (f6 != null) {
            f6.getClass();
            iZzt += zzjl.zzav(5) + 4;
        }
        Float f7 = this.zzph;
        if (f7 == null) {
            return iZzt;
        }
        f7.getClass();
        return zzjl.zzav(6) + 4 + iZzt;
    }
}
