package com.google.android.gms.internal.clearcut;

import com.amazon.rabbit.android.error.ErrorCode;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class zzey {
    private static final zzey zzoz = new zzey(0, new int[0], new Object[0], false);
    public int count;
    public boolean zzfa;
    public int zzjq;
    public Object[] zzmj;
    public int[] zzpa;

    private zzey() {
        this(0, new int[8], new Object[8], true);
    }

    public zzey(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.zzjq = -1;
        this.count = i2;
        this.zzpa = iArr;
        this.zzmj = objArr;
        this.zzfa = z2;
    }

    public static zzey zza(zzey zzeyVar, zzey zzeyVar2) {
        int i2 = zzeyVar.count + zzeyVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzeyVar.zzpa, i2);
        System.arraycopy(zzeyVar2.zzpa, 0, iArrCopyOf, zzeyVar.count, zzeyVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzeyVar.zzmj, i2);
        System.arraycopy(zzeyVar2.zzmj, 0, objArrCopyOf, zzeyVar.count, zzeyVar2.count);
        return new zzey(i2, iArrCopyOf, objArrCopyOf, true);
    }

    private static void zzb(int i2, Object obj, zzfr zzfrVar) throws IOException {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            ((zzbp) zzfrVar).zzi(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 1) {
            ((zzbp) zzfrVar).zzc(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 2) {
            ((zzbp) zzfrVar).zza(i3, (zzbb) obj);
            return;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new RuntimeException(zzco.zzbn());
            }
            ((zzbp) zzfrVar).zzf(i3, ((Integer) obj).intValue());
            return;
        }
        zzbp zzbpVar = (zzbp) zzfrVar;
        zzbpVar.getClass();
        zzbpVar.zzfo.zzb(i3, 3);
        ((zzey) obj).zzb(zzfrVar);
        zzbpVar.zzfo.zzb(i3, 4);
    }

    public static zzey zzea() {
        return zzoz;
    }

    public static zzey zzeb() {
        return new zzey();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzey)) {
            return false;
        }
        zzey zzeyVar = (zzey) obj;
        int i2 = this.count;
        if (i2 == zzeyVar.count) {
            int[] iArr = this.zzpa;
            int[] iArr2 = zzeyVar.zzpa;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.zzmj;
            Object[] objArr2 = zzeyVar.zzmj;
            int i4 = this.count;
            for (int i5 = 0; i5 < i4; i5++) {
                if (objArr[i5].equals(objArr2[i5])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.count;
        int i3 = (i2 + ErrorCode.SYNC_EES) * 31;
        int[] iArr = this.zzpa;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.zzmj;
        int i7 = this.count;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    public final int zzas() {
        int iZze;
        int i2 = this.zzjq;
        if (i2 != -1) {
            return i2;
        }
        int iZzas = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.zzpa[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzbn.zze(i5, ((Long) this.zzmj[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzbn.zzg(i5, ((Long) this.zzmj[i3]).longValue());
            } else if (i6 != 2) {
                if (i6 == 3) {
                    iZzas = ((zzey) this.zzmj[i3]).zzas() + (zzbn.zzr(i5) << 1) + iZzas;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzco.zzbn());
                    }
                    iZze = zzbn.zzj(i5, ((Integer) this.zzmj[i3]).intValue());
                }
            } else {
                iZze = zzbn.zzc(i5, (zzbb) this.zzmj[i3]);
            }
            iZzas = iZze + iZzas;
        }
        this.zzjq = iZzas;
        return iZzas;
    }

    public final void zzb(int i2, Object obj) {
        if (!this.zzfa) {
            throw new UnsupportedOperationException();
        }
        int i3 = this.count;
        int[] iArr = this.zzpa;
        if (i3 == iArr.length) {
            int i4 = i3 + (i3 < 4 ? 8 : i3 >> 1);
            this.zzpa = Arrays.copyOf(iArr, i4);
            this.zzmj = Arrays.copyOf(this.zzmj, i4);
        }
        int[] iArr2 = this.zzpa;
        int i5 = this.count;
        iArr2[i5] = i2;
        this.zzmj[i5] = obj;
        this.count = i5 + 1;
    }

    public final void zzb(zzfr zzfrVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        ((zzbp) zzfrVar).getClass();
        for (int i2 = 0; i2 < this.count; i2++) {
            zzb(this.zzpa[i2], this.zzmj[i2], zzfrVar);
        }
    }
}
