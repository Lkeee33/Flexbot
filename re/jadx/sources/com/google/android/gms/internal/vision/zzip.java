package com.google.android.gms.internal.vision;

import com.amazon.rabbit.android.error.ErrorCode;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class zzip {
    private static final zzip zzaas = new zzip(0, new int[0], new Object[0], false);
    public int count;
    public int[] zzaat;
    public boolean zzrl;
    public int zzwk;
    public Object[] zzze;

    private zzip() {
        this(0, new int[8], new Object[8], true);
    }

    public zzip(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.zzwk = -1;
        this.count = i2;
        this.zzaat = iArr;
        this.zzze = objArr;
        this.zzrl = z2;
    }

    public static zzip zza(zzip zzipVar, zzip zzipVar2) {
        int i2 = zzipVar.count + zzipVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzipVar.zzaat, i2);
        System.arraycopy(zzipVar2.zzaat, 0, iArrCopyOf, zzipVar.count, zzipVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzipVar.zzze, i2);
        System.arraycopy(zzipVar2.zzze, 0, objArrCopyOf, zzipVar.count, zzipVar2.count);
        return new zzip(i2, iArrCopyOf, objArrCopyOf, true);
    }

    private static void zzb(int i2, Object obj, zzjj zzjjVar) throws IOException {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            ((zzfg) zzjjVar).zzi(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 1) {
            ((zzfg) zzjjVar).zzc(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 2) {
            ((zzfg) zzjjVar).zza(i3, (zzeo) obj);
            return;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new RuntimeException(zzgf.zzfm());
            }
            ((zzfg) zzjjVar).zzh(i3, ((Integer) obj).intValue());
            return;
        }
        zzfg zzfgVar = (zzfg) zzjjVar;
        zzfgVar.getClass();
        zzfgVar.zzsd.zzd(i3, 3);
        ((zzip) obj).zzb(zzjjVar);
        zzfgVar.zzsd.zzd(i3, 4);
    }

    public static zzip zzhe() {
        return zzaas;
    }

    public static zzip zzhf() {
        return new zzip();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzip)) {
            return false;
        }
        zzip zzipVar = (zzip) obj;
        int i2 = this.count;
        if (i2 == zzipVar.count) {
            int[] iArr = this.zzaat;
            int[] iArr2 = zzipVar.zzaat;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.zzze;
            Object[] objArr2 = zzipVar.zzze;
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
        int[] iArr = this.zzaat;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.zzze;
        int i7 = this.count;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    public final void zzb(int i2, Object obj) {
        if (!this.zzrl) {
            throw new UnsupportedOperationException();
        }
        int i3 = this.count;
        int[] iArr = this.zzaat;
        if (i3 == iArr.length) {
            int i4 = i3 + (i3 < 4 ? 8 : i3 >> 1);
            this.zzaat = Arrays.copyOf(iArr, i4);
            this.zzze = Arrays.copyOf(this.zzze, i4);
        }
        int[] iArr2 = this.zzaat;
        int i5 = this.count;
        iArr2[i5] = i2;
        this.zzze[i5] = obj;
        this.count = i5 + 1;
    }

    public final void zzb(zzjj zzjjVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        ((zzfg) zzjjVar).getClass();
        for (int i2 = 0; i2 < this.count; i2++) {
            zzb(this.zzaat[i2], this.zzze[i2], zzjjVar);
        }
    }

    public final int zzeq() {
        int iZze;
        int i2 = this.zzwk;
        if (i2 != -1) {
            return i2;
        }
        int iZzeq = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.zzaat[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzfe.zze(i5, ((Long) this.zzze[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzfe.zzg(i5, ((Long) this.zzze[i3]).longValue());
            } else if (i6 != 2) {
                if (i6 == 3) {
                    iZzeq = ((zzip) this.zzze[i3]).zzeq() + (zzfe.zzav(i5) << 1) + iZzeq;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzgf.zzfm());
                    }
                    iZze = zzfe.zzl(i5, ((Integer) this.zzze[i3]).intValue());
                }
            } else {
                iZze = zzfe.zzc(i5, (zzeo) this.zzze[i3]);
            }
            iZzeq = iZze + iZzeq;
        }
        this.zzwk = iZzeq;
        return iZzeq;
    }
}
