package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdi extends zzjn<zzdi> {
    public int[] zzoe = zzjw.zzzb;

    public zzdi() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                break;
            }
            if (iZzdq != 8) {
                if (iZzdq != 10) {
                    if (!zza(zzjkVar, iZzdq)) {
                        break;
                    }
                } else {
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt < 0) {
                        throw zzjs.zzhu();
                    }
                    int i2 = zzjkVar.zzadc;
                    int i3 = iZzdt + i2;
                    int i4 = zzjkVar.zzso;
                    if (i3 > i4) {
                        throw zzjs.zzht();
                    }
                    zzjkVar.zzso = i3;
                    int i5 = zzjkVar.zzadb + zzjkVar.zzsl;
                    zzjkVar.zzadb = i5;
                    if (i5 > i3) {
                        int i6 = i5 - i3;
                        zzjkVar.zzsl = i6;
                        zzjkVar.zzadb = i5 - i6;
                    } else {
                        zzjkVar.zzsl = 0;
                    }
                    int i7 = 0;
                    while (true) {
                        int i8 = zzjkVar.zzso;
                        if ((i8 == Integer.MAX_VALUE ? -1 : i8 - zzjkVar.zzadc) <= 0) {
                            break;
                        }
                        try {
                            zzeb.zzx(zzjkVar.zzdt());
                            i7++;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (i7 != 0) {
                        zzjkVar.zzbt(i2);
                        int[] iArr = this.zzoe;
                        int length = iArr == null ? 0 : iArr.length;
                        int[] iArr2 = new int[i7 + length];
                        if (length != 0) {
                            System.arraycopy(iArr, 0, iArr2, 0, length);
                        }
                        while (true) {
                            int i9 = zzjkVar.zzso;
                            if ((i9 == Integer.MAX_VALUE ? -1 : i9 - zzjkVar.zzadc) <= 0) {
                                break;
                            }
                            int i10 = zzjkVar.zzadc;
                            try {
                                iArr2[length] = zzeb.zzx(zzjkVar.zzdt());
                                length++;
                            } catch (IllegalArgumentException unused2) {
                                zzjkVar.zzbt(i10);
                                zza(zzjkVar, 8);
                            }
                        }
                        this.zzoe = iArr2;
                    }
                    zzjkVar.zzso = i4;
                    int i11 = zzjkVar.zzadb + zzjkVar.zzsl;
                    zzjkVar.zzadb = i11;
                    if (i11 > i4) {
                        int i12 = i11 - i4;
                        zzjkVar.zzsl = i12;
                        zzjkVar.zzadb = i11 - i12;
                    } else {
                        zzjkVar.zzsl = 0;
                    }
                }
            } else {
                int iZzb = zzjw.zzb(zzjkVar, 8);
                int[] iArr3 = new int[iZzb];
                int i13 = 0;
                for (int i14 = 0; i14 < iZzb; i14++) {
                    if (i14 != 0) {
                        zzjkVar.zzdq();
                    }
                    int i15 = zzjkVar.zzadc;
                    try {
                        iArr3[i13] = zzeb.zzx(zzjkVar.zzdt());
                        i13++;
                    } catch (IllegalArgumentException unused3) {
                        zzjkVar.zzbt(i15);
                        zza(zzjkVar, iZzdq);
                    }
                }
                if (i13 != 0) {
                    int[] iArr4 = this.zzoe;
                    int length2 = iArr4 == null ? 0 : iArr4.length;
                    if (length2 == 0 && i13 == iZzb) {
                        this.zzoe = iArr3;
                    } else {
                        int[] iArr5 = new int[length2 + i13];
                        if (length2 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
                        }
                        System.arraycopy(iArr3, 0, iArr5, length2, i13);
                        this.zzoe = iArr5;
                    }
                }
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        int[] iArr = this.zzoe;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.zzoe;
                if (i2 >= iArr2.length) {
                    break;
                }
                zzjlVar.zze(1, iArr2[i2]);
                i2++;
            }
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final int zzt() {
        int iZzt = super.zzt();
        int[] iArr = this.zzoe;
        if (iArr == null || iArr.length <= 0) {
            return iZzt;
        }
        int i2 = 0;
        int iZzaw = 0;
        while (true) {
            int[] iArr2 = this.zzoe;
            if (i2 >= iArr2.length) {
                return iZzt + iZzaw + iArr2.length;
            }
            iZzaw += zzjl.zzaw(iArr2[i2]);
            i2++;
        }
    }
}
