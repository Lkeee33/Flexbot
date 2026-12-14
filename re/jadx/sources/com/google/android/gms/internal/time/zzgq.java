package com.google.android.gms.internal.time;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgq extends AbstractMap {
    private static final Comparator zza = new zzgn();
    public final Object[] zzb;
    public final int[] zzc;
    public final zzgp zzd;
    public Integer zze;
    public String zzf;

    public zzgq() {
        List list = Collections.EMPTY_LIST;
        this.zzd = new zzgp(this, -1);
        this.zze = null;
        this.zzf = null;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            zzgm.zza((zzgm) it.next());
            throw null;
        }
        int size = list.size();
        Object[] objArr = new Object[size];
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            zzgm.zza((zzgm) it2.next());
            throw null;
        }
        int[] iArr = {0};
        this.zzb = zzg(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
        this.zzc = iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.time.zzgq, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.time.zzgq] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public zzgq(zzgq zzgqVar, zzgq zzgqVar2) {
        int i2;
        Object objZzc;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.zzd = new zzgp(abstractMap, -1);
        abstractMap.zze = null;
        abstractMap.zzf = null;
        int size = zzgqVar2.size() + zzgqVar.size();
        int i3 = zzgqVar.zzc[zzgqVar.size()] + zzgqVar2.zzc[zzgqVar2.size()];
        int i4 = size + 1;
        Object[] objArr2 = new Object[i3];
        int[] iArr = new int[i4];
        int i5 = 0;
        iArr[0] = size;
        Map.Entry entryZze = zzgqVar.zze(0);
        Map.Entry entryZze2 = zzgqVar2.zze(0);
        int i6 = 0;
        int i7 = 0;
        int iZzd = size;
        int i8 = 0;
        while (true) {
            if (entryZze == null && entryZze2 == null) {
                break;
            }
            i8++;
            if (entryZze != null) {
                if (entryZze2 != null) {
                    int iCompareTo = ((String) entryZze.getKey()).compareTo((String) entryZze2.getKey());
                    if (iCompareTo == 0) {
                        int i9 = i6 + 1;
                        int i10 = i7 + 1;
                        objArr2[i8] = new AbstractMap.SimpleImmutableEntry((String) entryZze.getKey(), new zzgp(abstractMap, i8));
                        zzgp zzgpVar = (zzgp) entryZze.getValue();
                        zzgp zzgpVar2 = (zzgp) entryZze2.getValue();
                        int i11 = 0;
                        int i12 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            if (i11 >= zzgpVar.zza() - zzgpVar.zzb() && i12 >= zzgpVar2.zza() - zzgpVar2.zzb()) {
                                break;
                            }
                            int iCompare = i11 == zzgpVar.zza() - zzgpVar.zzb() ? 1 : i12 == zzgpVar2.zza() - zzgpVar2.zzb() ? -1 : 0;
                            iCompare = iCompare == 0 ? zzgs.zza.compare(zzgpVar.zzc(i11), zzgpVar2.zzc(i12)) : iCompare;
                            if (iCompare < 0) {
                                i2 = i11 + 1;
                                objZzc = zzgpVar.zzc(i11);
                            } else {
                                int i13 = i12 + 1;
                                Object objZzc2 = zzgpVar2.zzc(i12);
                                i12 = i13;
                                i2 = iCompare == 0 ? i11 + 1 : i11;
                                objZzc = objZzc2;
                            }
                            objArr2[iZzd] = objZzc;
                            i11 = i2;
                            iZzd++;
                            abstractMap = this;
                        }
                        iArr[i8] = iZzd;
                        entryZze = zzgqVar.zze(i10);
                        entryZze2 = zzgqVar2.zze(i9);
                        i7 = i10;
                        i6 = i9;
                        i5 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i5 = 0;
                        abstractMap = this;
                    }
                }
                i7++;
                iZzd = zzd(entryZze, i8, iZzd, objArr2, iArr);
                entryZze = zzgqVar.zze(i7);
                i5 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryZze;
            i6++;
            int iZzd2 = zzd(entryZze2, i8, iZzd, objArr2, iArr);
            entryZze2 = zzgqVar2.zze(i6);
            iZzd = iZzd2;
            entryZze = entry;
            i5 = 0;
            abstractMap = this;
        }
        int i14 = iArr[i5];
        int i15 = i14 - i8;
        if (i15 != 0) {
            for (int i16 = i5; i16 <= i8; i16++) {
                iArr[i16] = iArr[i16] - i15;
            }
            int i17 = iArr[i8];
            int i18 = i17 - i8;
            if (zzg(i3, i17)) {
                objArr = new Object[i17];
                System.arraycopy(objArr2, i5, objArr, i5, i8);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i14, objArr, i8, i18);
            objArr2 = objArr;
        }
        abstractMap.zzb = objArr2;
        int i19 = iArr[i5] + 1;
        abstractMap.zzc = zzg(i4, i19) ? Arrays.copyOf(iArr, i19) : iArr;
    }

    private static boolean zzg(int i2, int i3) {
        return i2 > 16 && i2 * 9 > i3 * 10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zze == null) {
            this.zze = Integer.valueOf(super.hashCode());
        }
        return this.zze.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.zzf == null) {
            this.zzf = super.toString();
        }
        return this.zzf;
    }

    public final int zzd(Map.Entry entry, int i2, int i3, Object[] objArr, int[] iArr) {
        zzgp zzgpVar = (zzgp) entry.getValue();
        int iZza = zzgpVar.zza() - zzgpVar.zzb();
        System.arraycopy(zzgpVar.zzb.zzb, zzgpVar.zzb(), objArr, i3, iZza);
        objArr[i2] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new zzgp(this, i2));
        int i4 = i3 + iZza;
        iArr[i2 + 1] = i4;
        return i4;
    }

    public final Map.Entry zze(int i2) {
        if (i2 < this.zzc[0]) {
            return (Map.Entry) this.zzb[i2];
        }
        return null;
    }
}
