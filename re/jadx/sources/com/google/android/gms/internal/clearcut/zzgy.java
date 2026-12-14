package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgy extends zzfu<zzgy> implements Cloneable {
    public String[] zzbiw;
    public String[] zzbix;
    public int[] zzbiy;
    public long[] zzbiz;
    public long[] zzbja;

    public zzgy() {
        String[] strArr = zzgb.zzsc;
        this.zzbiw = strArr;
        this.zzbix = strArr;
        this.zzbiy = zzgb.zzrx;
        long[] jArr = zzgb.zzry;
        this.zzbiz = jArr;
        this.zzbja = jArr;
        this.zzrj = null;
        this.zzrs = -1;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final Object clone() throws CloneNotSupportedException {
        try {
            zzgy zzgyVar = (zzgy) super.clone();
            String[] strArr = this.zzbiw;
            if (strArr != null && strArr.length > 0) {
                zzgyVar.zzbiw = (String[]) strArr.clone();
            }
            String[] strArr2 = this.zzbix;
            if (strArr2 != null && strArr2.length > 0) {
                zzgyVar.zzbix = (String[]) strArr2.clone();
            }
            int[] iArr = this.zzbiy;
            if (iArr != null && iArr.length > 0) {
                zzgyVar.zzbiy = (int[]) iArr.clone();
            }
            long[] jArr = this.zzbiz;
            if (jArr != null && jArr.length > 0) {
                zzgyVar.zzbiz = (long[]) jArr.clone();
            }
            long[] jArr2 = this.zzbja;
            if (jArr2 != null && jArr2.length > 0) {
                zzgyVar.zzbja = (long[]) jArr2.clone();
            }
            return zzgyVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgy)) {
            return false;
        }
        zzgy zzgyVar = (zzgy) obj;
        return zzfy.equals(this.zzbiw, zzgyVar.zzbiw) && zzfy.equals(this.zzbix, zzgyVar.zzbix) && zzfy.equals(this.zzbiy, zzgyVar.zzbiy) && zzfy.equals(this.zzbiz, zzgyVar.zzbiz) && zzfy.equals(this.zzbja, zzgyVar.zzbja);
    }

    public final int hashCode() {
        return (zzfy.hashCode(this.zzbja) + ((zzfy.hashCode(this.zzbiz) + ((zzfy.hashCode(this.zzbiy) + ((((553293455 + zzfy.hashCode(this.zzbiw)) * 31) + zzfy.hashCode(this.zzbix)) * 31)) * 31)) * 31)) * 31;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final void zza(zzfs zzfsVar) throws IOException {
        String[] strArr = this.zzbiw;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zzbiw;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    zzfsVar.zza(1, str);
                }
                i2++;
            }
        }
        String[] strArr3 = this.zzbix;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.zzbix;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    zzfsVar.zza(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.zzbiy;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.zzbiy;
                if (i4 >= iArr2.length) {
                    break;
                }
                int i5 = iArr2[i4];
                zzfsVar.zzb(3, 0);
                if (i5 >= 0) {
                    zzfsVar.zzap(i5);
                } else {
                    zzfsVar.zzn(i5);
                }
                i4++;
            }
        }
        long[] jArr = this.zzbiz;
        if (jArr != null && jArr.length > 0) {
            int i6 = 0;
            while (true) {
                long[] jArr2 = this.zzbiz;
                if (i6 >= jArr2.length) {
                    break;
                }
                long j2 = jArr2[i6];
                zzfsVar.zzb(4, 0);
                zzfsVar.zzn(j2);
                i6++;
            }
        }
        long[] jArr3 = this.zzbja;
        if (jArr3 != null && jArr3.length > 0) {
            int i7 = 0;
            while (true) {
                long[] jArr4 = this.zzbja;
                if (i7 >= jArr4.length) {
                    break;
                }
                long j3 = jArr4[i7];
                zzfsVar.zzb(5, 0);
                zzfsVar.zzn(j3);
                i7++;
            }
        }
        super.zza(zzfsVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final int zzen() {
        int length;
        long[] jArr;
        int[] iArr;
        super.zzen();
        String[] strArr = this.zzbiw;
        int i2 = 0;
        if (strArr == null || strArr.length <= 0) {
            length = 0;
        } else {
            int i3 = 0;
            int iZzh = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.zzbiw;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    i4++;
                    iZzh += zzfs.zzh(str);
                }
                i3++;
            }
            length = iZzh + i4;
        }
        String[] strArr3 = this.zzbix;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            int iZzh2 = 0;
            int i6 = 0;
            while (true) {
                String[] strArr4 = this.zzbix;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    i6++;
                    iZzh2 += zzfs.zzh(str2);
                }
                i5++;
            }
            length = length + iZzh2 + i6;
        }
        int[] iArr2 = this.zzbiy;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            int iZzs = 0;
            while (true) {
                iArr = this.zzbiy;
                if (i7 >= iArr.length) {
                    break;
                }
                iZzs += zzfs.zzs(iArr[i7]);
                i7++;
            }
            length = length + iZzs + iArr.length;
        }
        long[] jArr2 = this.zzbiz;
        if (jArr2 != null && jArr2.length > 0) {
            int i8 = 0;
            int iZzo = 0;
            while (true) {
                jArr = this.zzbiz;
                if (i8 >= jArr.length) {
                    break;
                }
                iZzo += zzfs.zzo(jArr[i8]);
                i8++;
            }
            length = length + iZzo + jArr.length;
        }
        long[] jArr3 = this.zzbja;
        if (jArr3 == null || jArr3.length <= 0) {
            return length;
        }
        int iZzo2 = 0;
        while (true) {
            long[] jArr4 = this.zzbja;
            if (i2 >= jArr4.length) {
                return length + iZzo2 + jArr4.length;
            }
            iZzo2 += zzfs.zzo(jArr4[i2]);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu
    /* JADX INFO: renamed from: zzeo */
    public final /* synthetic */ zzfu clone() throws CloneNotSupportedException {
        return (zzgy) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public final /* synthetic */ zzfz clone() throws CloneNotSupportedException {
        return (zzgy) clone();
    }
}
