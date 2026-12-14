package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzba extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();
    public transient int[] zza;
    public transient Object[] zzb;
    public transient Object[] zzc;
    public transient Object zze;
    public transient int zzf = zzcq.zza(3, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    public transient int zzg;
    public transient zzax zzh;
    public transient zzau zzi;
    public transient zzaz zzj;

    public zzba() {
    }

    public zzba(int i2) {
    }

    public static /* synthetic */ Object zzg(zzba zzbaVar, int i2) {
        return zzbaVar.zzB()[i2];
    }

    public static /* synthetic */ Object zzi(zzba zzbaVar) {
        Object obj = zzbaVar.zze;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static /* synthetic */ Object zzj(zzba zzbaVar, int i2) {
        return zzbaVar.zzC()[i2];
    }

    public static /* synthetic */ void zzn(zzba zzbaVar, int i2, Object obj) {
        zzbaVar.zzC()[i2] = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr()) {
            return;
        }
        this.zzf += 32;
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = zzcq.zza(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(zzB(), 0, this.zzg, (Object) null);
        Arrays.fill(zzC(), 0, this.zzg, (Object) null);
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(zzA(), 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsKey(obj);
        }
        return zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.zzg; i2++) {
            if (zzw.zza(obj, zzC()[i2])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzau zzauVar = this.zzi;
        if (zzauVar != null) {
            return zzauVar;
        }
        zzau zzauVar2 = new zzau(this);
        this.zzi = zzauVar2;
        return zzauVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzw = zzw(obj);
        if (iZzw == -1) {
            return null;
        }
        return zzC()[iZzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzax zzaxVar = this.zzh;
        if (zzaxVar != null) {
            return zzaxVar;
        }
        zzax zzaxVar2 = new zzax(this);
        this.zzh = zzaxVar2;
        return zzaxVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i2;
        int i3 = -1;
        if (zzr()) {
            zzx.zzd(zzr(), "Arrays already allocated");
            int i4 = this.zzf;
            int iMax = Math.max(i4 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzbb.zzd(iMax2);
            this.zzf = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.zzf & (-32));
            this.zza = new int[i4];
            this.zzb = new Object[i4];
            this.zzc = new Object[i4];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int i5 = this.zzg;
        int i6 = i5 + 1;
        int iZza = zzbc.zza(obj);
        int iZzv = zzv();
        int i7 = iZza & iZzv;
        Object obj3 = this.zze;
        Objects.requireNonNull(obj3);
        int iZzc = zzbb.zzc(obj3, i7);
        if (iZzc == 0) {
            if (i6 > iZzv) {
                iZzv = zzx(iZzv, zzbb.zza(iZzv), iZza, i5);
            } else {
                Object obj4 = this.zze;
                Objects.requireNonNull(obj4);
                zzbb.zze(obj4, i7, i6);
            }
            i2 = 1;
        } else {
            int i8 = ~iZzv;
            int i9 = iZza & i8;
            int i10 = 0;
            while (true) {
                int i11 = iZzc + i3;
                int i12 = iArrZzA[i11];
                int i13 = i12 & i8;
                i2 = 1;
                if (i13 == i9 && zzw.zza(obj, objArrZzB[i11])) {
                    Object obj5 = objArrZzC[i11];
                    objArrZzC[i11] = obj2;
                    return obj5;
                }
                int i14 = i12 & iZzv;
                int i15 = i10 + 1;
                if (i14 == 0) {
                    if (i15 < 9) {
                        if (i6 <= iZzv) {
                            iArrZzA[i11] = i13 | (i6 & iZzv);
                            break;
                        }
                        iZzv = zzx(iZzv, zzbb.zza(iZzv), iZza, i5);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                    int i16 = isEmpty() ? -1 : 0;
                    while (i16 >= 0) {
                        linkedHashMap.put(zzB()[i16], zzC()[i16]);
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
        int length = zzA().length;
        if (i6 > length) {
            int i18 = i2;
            int iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(i18, length >>> 1) + length) | i18);
            if (iMin != length) {
                this.zza = Arrays.copyOf(zzA(), iMin);
                this.zzb = Arrays.copyOf(zzB(), iMin);
                this.zzc = Arrays.copyOf(zzC(), iMin);
            }
        }
        zzA()[i5] = (~iZzv) & iZza;
        zzB()[i5] = obj;
        zzC()[i5] = obj2;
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
        Object objZzy = zzy(obj);
        if (objZzy == zzd) {
            return null;
        }
        return objZzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        zzaz zzazVar = this.zzj;
        if (zzazVar != null) {
            return zzazVar;
        }
        zzaz zzazVar2 = new zzaz(this);
        this.zzj = zzazVar2;
        return zzazVar2;
    }

    public final int[] zzA() {
        int[] iArr = this.zza;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzq(int i2, int i3) {
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrZzB[i2] = null;
            objArrZzC[i2] = null;
            iArrZzA[i2] = 0;
            return;
        }
        int i5 = i2 + 1;
        Object obj2 = objArrZzB[i4];
        objArrZzB[i2] = obj2;
        objArrZzC[i2] = objArrZzC[i4];
        objArrZzB[i4] = null;
        objArrZzC[i4] = null;
        iArrZzA[i2] = iArrZzA[i4];
        iArrZzA[i4] = 0;
        int iZza = zzbc.zza(obj2) & i3;
        int iZzc = zzbb.zzc(obj, iZza);
        if (iZzc == size) {
            zzbb.zze(obj, iZza, i5);
            return;
        }
        while (true) {
            int i6 = iZzc - 1;
            int i7 = iArrZzA[i6];
            int i8 = i7 & i3;
            if (i8 == size) {
                iArrZzA[i6] = ((~i3) & i7) | (i5 & i3);
                return;
            }
            iZzc = i8;
        }
    }

    public final boolean zzr() {
        return this.zze == null;
    }

    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    public final int zzw(Object obj) {
        if (zzr()) {
            return -1;
        }
        int iZza = zzbc.zza(obj);
        int iZzv = zzv();
        Object obj2 = this.zze;
        Objects.requireNonNull(obj2);
        int iZzc = zzbb.zzc(obj2, iZza & iZzv);
        if (iZzc != 0) {
            int i2 = ~iZzv;
            int i3 = iZza & i2;
            do {
                int i4 = iZzc - 1;
                int i5 = zzA()[i4];
                if ((i5 & i2) == i3 && zzw.zza(obj, zzB()[i4])) {
                    return i4;
                }
                iZzc = i5 & iZzv;
            } while (iZzc != 0);
        }
        return -1;
    }

    public final int zzx(int i2, int i3, int i4, int i5) {
        int i6 = i3 - 1;
        Object objZzd = zzbb.zzd(i3);
        if (i5 != 0) {
            zzbb.zze(objZzd, i4 & i6, i5 + 1);
        }
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iZzc = zzbb.zzc(obj, i7);
            while (iZzc != 0) {
                int i8 = iZzc - 1;
                int i9 = iArrZzA[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iZzc2 = zzbb.zzc(objZzd, i11);
                zzbb.zze(objZzd, i11, iZzc);
                iArrZzA[i8] = ((~i6) & i10) | (iZzc2 & i6);
                iZzc = i9 & i2;
            }
        }
        this.zze = objZzd;
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i6)) & 31) | (this.zzf & (-32));
        return i6;
    }

    public final Object zzy(Object obj) {
        if (!zzr()) {
            int iZzv = zzv();
            Object obj2 = this.zze;
            Objects.requireNonNull(obj2);
            int iZzb = zzbb.zzb(obj, null, iZzv, obj2, zzA(), zzB(), null);
            if (iZzb != -1) {
                Object obj3 = zzC()[iZzb];
                zzq(iZzb, iZzv);
                this.zzg--;
                this.zzf += 32;
                return obj3;
            }
        }
        return zzd;
    }
}
