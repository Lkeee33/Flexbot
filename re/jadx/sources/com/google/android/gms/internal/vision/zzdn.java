package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdn extends zzjn<zzdn> {
    public Integer zzow;
    public Integer zzox;
    public Integer zzoy;
    public Boolean zzoz = null;
    public Boolean zzpa = null;
    public Float zzpb = null;

    public zzdn() {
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
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt < 0 || iZzdt > 3) {
                        StringBuilder sb = new StringBuilder(36);
                        sb.append(iZzdt);
                        sb.append(" is not a valid enum Mode");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.zzow = Integer.valueOf(iZzdt);
                } catch (IllegalArgumentException unused) {
                    zzjkVar.zzbt(i2);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                int i3 = zzjkVar.zzadc;
                try {
                    int iZzdt2 = zzjkVar.zzdt();
                    if (iZzdt2 < 0 || iZzdt2 > 3) {
                        StringBuilder sb2 = new StringBuilder(40);
                        sb2.append(iZzdt2);
                        sb2.append(" is not a valid enum Landmark");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.zzox = Integer.valueOf(iZzdt2);
                } catch (IllegalArgumentException unused2) {
                    zzjkVar.zzbt(i3);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq != 24) {
                if (iZzdq == 32) {
                    this.zzoz = Boolean.valueOf(zzjkVar.zzdt() != 0);
                } else if (iZzdq == 40) {
                    this.zzpa = Boolean.valueOf(zzjkVar.zzdt() != 0);
                } else if (iZzdq == 53) {
                    this.zzpb = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
                } else if (!zza(zzjkVar, iZzdq)) {
                    break;
                }
            } else {
                int i4 = zzjkVar.zzadc;
                try {
                    int iZzdt3 = zzjkVar.zzdt();
                    if (iZzdt3 < 0 || iZzdt3 > 2) {
                        StringBuilder sb3 = new StringBuilder(46);
                        sb3.append(iZzdt3);
                        sb3.append(" is not a valid enum Classification");
                        throw new IllegalArgumentException(sb3.toString());
                    }
                    this.zzoy = Integer.valueOf(iZzdt3);
                } catch (IllegalArgumentException unused3) {
                    zzjkVar.zzbt(i4);
                    zza(zzjkVar, iZzdq);
                }
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Integer num = this.zzow;
        if (num != null) {
            zzjlVar.zze(1, num.intValue());
        }
        Integer num2 = this.zzox;
        if (num2 != null) {
            zzjlVar.zze(2, num2.intValue());
        }
        Integer num3 = this.zzoy;
        if (num3 != null) {
            zzjlVar.zze(3, num3.intValue());
        }
        Boolean bool = this.zzoz;
        if (bool != null) {
            zzjlVar.zzb(4, bool.booleanValue());
        }
        Boolean bool2 = this.zzpa;
        if (bool2 != null) {
            zzjlVar.zzb(5, bool2.booleanValue());
        }
        Float f2 = this.zzpb;
        if (f2 != null) {
            zzjlVar.zza(f2.floatValue(), 6);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        Integer num = this.zzow;
        if (num != null) {
            iZzt += zzjl.zzi(1, num.intValue());
        }
        Integer num2 = this.zzox;
        if (num2 != null) {
            iZzt += zzjl.zzi(2, num2.intValue());
        }
        Integer num3 = this.zzoy;
        if (num3 != null) {
            iZzt += zzjl.zzi(3, num3.intValue());
        }
        Boolean bool = this.zzoz;
        if (bool != null) {
            bool.getClass();
            iZzt += zzjl.zzav(4) + 1;
        }
        Boolean bool2 = this.zzpa;
        if (bool2 != null) {
            bool2.getClass();
            iZzt += zzjl.zzav(5) + 1;
        }
        Float f2 = this.zzpb;
        if (f2 == null) {
            return iZzt;
        }
        f2.getClass();
        return zzjl.zzav(6) + 4 + iZzt;
    }
}
