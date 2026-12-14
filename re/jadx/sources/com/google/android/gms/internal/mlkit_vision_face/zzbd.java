package com.google.android.gms.internal.mlkit_vision_face;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbd extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();
    public transient int[] zza;
    public transient Object[] zzb;
    public transient Object[] zzc;
    public transient Object zze;
    public transient int zzf = zzcn.zza(12, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    public transient int zzg;
    public transient zzba zzh;
    public transient zzay zzi;
    public transient zzbc zzj;

    public zzbd() {
    }

    public zzbd(int i2) {
    }

    public static /* synthetic */ int zzb(zzbd zzbdVar) {
        int i2 = zzbdVar.zzg;
        zzbdVar.zzg = i2 - 1;
        return i2;
    }

    public static Object zzg(zzbd zzbdVar, int i2) {
        Object[] objArr = zzbdVar.zzb;
        objArr.getClass();
        return objArr[i2];
    }

    public static Object zzj(zzbd zzbdVar, int i2) {
        Object[] objArr = zzbdVar.zzc;
        objArr.getClass();
        return objArr[i2];
    }

    public static /* synthetic */ Object zzk(zzbd zzbdVar) {
        Object obj = zzbdVar.zze;
        obj.getClass();
        return obj;
    }

    public static void zzm(zzbd zzbdVar, int i2, Object obj) {
        Object[] objArr = zzbdVar.zzc;
        objArr.getClass();
        objArr[i2] = obj;
    }

    public static int[] zzr(zzbd zzbdVar) {
        int[] iArr = zzbdVar.zza;
        iArr.getClass();
        return iArr;
    }

    public static Object[] zzs(zzbd zzbdVar) {
        Object[] objArr = zzbdVar.zzb;
        objArr.getClass();
        return objArr;
    }

    public static Object[] zzt(zzbd zzbdVar) {
        Object[] objArr = zzbdVar.zzc;
        objArr.getClass();
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzq()) {
            return;
        }
        this.zzf += 32;
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = zzcn.zza(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Object[] objArr = this.zzb;
        objArr.getClass();
        Arrays.fill(objArr, 0, this.zzg, (Object) null);
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        Arrays.fill(objArr2, 0, this.zzg, (Object) null);
        Object obj = this.zze;
        obj.getClass();
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Arrays.fill(iArr, 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsKey(obj);
        }
        return zzv(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.zzg; i2++) {
            Object[] objArr = this.zzc;
            objArr.getClass();
            if (zzx.zza(obj, objArr[i2])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzay zzayVar = this.zzi;
        if (zzayVar != null) {
            return zzayVar;
        }
        zzay zzayVar2 = new zzay(this);
        this.zzi = zzayVar2;
        return zzayVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzv = zzv(obj);
        if (iZzv == -1) {
            return null;
        }
        Object[] objArr = this.zzc;
        objArr.getClass();
        return objArr[iZzv];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzba zzbaVar = this.zzh;
        if (zzbaVar != null) {
            return zzbaVar;
        }
        zzba zzbaVar2 = new zzba(this);
        this.zzh = zzbaVar2;
        return zzbaVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i2;
        int i3 = -1;
        if (zzq()) {
            zzab.zzd(zzq(), "Arrays already allocated");
            int i4 = this.zzf;
            int iMax = Math.max(i4 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzbe.zzd(iMax2);
            this.zzf = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.zzf & (-32));
            this.zza = new int[i4];
            this.zzb = new Object[i4];
            this.zzc = new Object[i4];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int i5 = this.zzg;
        int i6 = i5 + 1;
        int iZza = zzbf.zza(obj);
        int iZzu = zzu();
        int i7 = iZza & iZzu;
        Object obj3 = this.zze;
        obj3.getClass();
        int iZzc = zzbe.zzc(obj3, i7);
        if (iZzc == 0) {
            if (i6 > iZzu) {
                iZzu = zzw(iZzu, zzbe.zza(iZzu), iZza, i5);
            } else {
                Object obj4 = this.zze;
                obj4.getClass();
                zzbe.zze(obj4, i7, i6);
            }
            i2 = 1;
        } else {
            int i8 = ~iZzu;
            int i9 = iZza & i8;
            int i10 = 0;
            while (true) {
                int i11 = iZzc + i3;
                int i12 = iArr[i11];
                int i13 = i12 & i8;
                i2 = 1;
                if (i13 == i9 && zzx.zza(obj, objArr[i11])) {
                    Object obj5 = objArr2[i11];
                    objArr2[i11] = obj2;
                    return obj5;
                }
                int i14 = i12 & iZzu;
                int i15 = i10 + 1;
                if (i14 == 0) {
                    if (i15 < 9) {
                        if (i6 <= iZzu) {
                            iArr[i11] = i13 | (i6 & iZzu);
                            break;
                        }
                        iZzu = zzw(iZzu, zzbe.zza(iZzu), iZza, i5);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzu() + 1, 1.0f);
                    int i16 = isEmpty() ? -1 : 0;
                    while (i16 >= 0) {
                        Object[] objArr3 = this.zzb;
                        objArr3.getClass();
                        Object obj6 = objArr3[i16];
                        Object[] objArr4 = this.zzc;
                        objArr4.getClass();
                        linkedHashMap.put(obj6, objArr4[i16]);
                        int i17 = i16 + 1;
                        i16 = i17 < this.zzg ? i17 : -1;
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    this.zzf += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i10 = i15;
                iZzc = i14;
                i3 = -1;
            }
        }
        int[] iArr2 = this.zza;
        iArr2.getClass();
        int length = iArr2.length;
        if (i6 > length) {
            int i18 = i2;
            int iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(i18, length >>> 1) + length) | i18);
            if (iMin != length) {
                int[] iArr3 = this.zza;
                iArr3.getClass();
                this.zza = Arrays.copyOf(iArr3, iMin);
                Object[] objArr5 = this.zzb;
                objArr5.getClass();
                this.zzb = Arrays.copyOf(objArr5, iMin);
                Object[] objArr6 = this.zzc;
                objArr6.getClass();
                this.zzc = Arrays.copyOf(objArr6, iMin);
            }
        }
        int[] iArr4 = this.zza;
        iArr4.getClass();
        iArr4[i5] = (~iZzu) & iZza;
        Object[] objArr7 = this.zzb;
        objArr7.getClass();
        objArr7[i5] = obj;
        Object[] objArr8 = this.zzc;
        objArr8.getClass();
        objArr8[i5] = obj2;
        this.zzg = i6;
        this.zzf += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.remove(obj);
        }
        Object objZzx = zzx(obj);
        if (objZzx == zzd) {
            return null;
        }
        return objZzx;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        zzbc zzbcVar = this.zzj;
        if (zzbcVar != null) {
            return zzbcVar;
        }
        zzbc zzbcVar2 = new zzbc(this);
        this.zzj = zzbcVar2;
        return zzbcVar2;
    }

    public final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzp(int i2, int i3) {
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArr[i2] = null;
            objArr2[i2] = null;
            iArr[i2] = 0;
            return;
        }
        Object obj2 = objArr[i4];
        objArr[i2] = obj2;
        objArr2[i2] = objArr2[i4];
        objArr[i4] = null;
        objArr2[i4] = null;
        iArr[i2] = iArr[i4];
        iArr[i4] = 0;
        int iZza = zzbf.zza(obj2) & i3;
        int iZzc = zzbe.zzc(obj, iZza);
        if (iZzc == size) {
            zzbe.zze(obj, iZza, i2 + 1);
            return;
        }
        while (true) {
            int i5 = iZzc - 1;
            int i6 = iArr[i5];
            int i7 = i6 & i3;
            if (i7 == size) {
                iArr[i5] = ((~i3) & i6) | ((i2 + 1) & i3);
                return;
            }
            iZzc = i7;
        }
    }

    public final boolean zzq() {
        return this.zze == null;
    }

    public final int zzu() {
        return (1 << (this.zzf & 31)) - 1;
    }

    public final int zzv(Object obj) {
        if (zzq()) {
            return -1;
        }
        int iZza = zzbf.zza(obj);
        int iZzu = zzu();
        Object obj2 = this.zze;
        obj2.getClass();
        int iZzc = zzbe.zzc(obj2, iZza & iZzu);
        if (iZzc != 0) {
            int i2 = ~iZzu;
            int i3 = iZza & i2;
            do {
                int i4 = iZzc - 1;
                int[] iArr = this.zza;
                iArr.getClass();
                int i5 = iArr[i4];
                if ((i5 & i2) == i3) {
                    Object[] objArr = this.zzb;
                    objArr.getClass();
                    if (zzx.zza(obj, objArr[i4])) {
                        return i4;
                    }
                }
                iZzc = i5 & iZzu;
            } while (iZzc != 0);
        }
        return -1;
    }

    public final int zzw(int i2, int i3, int i4, int i5) {
        Object objZzd = zzbe.zzd(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            zzbe.zze(objZzd, i4 & i6, i5 + 1);
        }
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iZzc = zzbe.zzc(obj, i7);
            while (iZzc != 0) {
                int i8 = iZzc - 1;
                int i9 = iArr[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iZzc2 = zzbe.zzc(objZzd, i11);
                zzbe.zze(objZzd, i11, iZzc);
                iArr[i8] = ((~i6) & i10) | (iZzc2 & i6);
                iZzc = i9 & i2;
            }
        }
        this.zze = objZzd;
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i6)) & 31) | (this.zzf & (-32));
        return i6;
    }

    public final Object zzx(Object obj) {
        if (zzq()) {
            return zzd;
        }
        int iZzu = zzu();
        Object obj2 = this.zze;
        obj2.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        int iZzb = zzbe.zzb(obj, null, iZzu, obj2, iArr, objArr, null);
        if (iZzb == -1) {
            return zzd;
        }
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        Object obj3 = objArr2[iZzb];
        zzp(iZzb, iZzu);
        this.zzg--;
        this.zzf += 32;
        return obj3;
    }
}
