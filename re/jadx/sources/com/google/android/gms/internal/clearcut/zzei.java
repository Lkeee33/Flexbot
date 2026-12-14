package com.google.android.gms.internal.clearcut;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public class zzei<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public boolean zzgu;
    public final int zzol;
    public List<zzep> zzom = Collections.EMPTY_LIST;
    public Map<K, V> zzon;
    public volatile zzer zzoo;
    public Map<K, V> zzop;
    public volatile zzel zzoq;

    public zzei(int i2) {
        this.zzol = i2;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.zzon = map;
        this.zzop = map;
    }

    public static <FieldDescriptorType extends zzca<FieldDescriptorType>> zzei<FieldDescriptorType, Object> zzaj(int i2) {
        return new zzej(i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzdu();
        if (!this.zzom.isEmpty()) {
            this.zzom.clear();
        }
        if (this.zzon.isEmpty()) {
            return;
        }
        this.zzon.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzon.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.zzoo == null) {
            this.zzoo = new zzer(this);
        }
        return this.zzoo;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzei)) {
            return super.equals(obj);
        }
        zzei zzeiVar = (zzei) obj;
        int size = size();
        if (size == zzeiVar.size()) {
            int size2 = this.zzom.size();
            if (size2 != zzeiVar.zzom.size()) {
                return ((AbstractSet) entrySet()).equals(zzeiVar.entrySet());
            }
            for (int i2 = 0; i2 < size2; i2++) {
                if (zzak(i2).equals(zzeiVar.zzak(i2))) {
                }
            }
            if (size2 != size) {
                return this.zzon.equals(zzeiVar.zzon);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        return iZza >= 0 ? (V) this.zzom.get(iZza).value : this.zzon.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.zzom.size();
        int iHashCode = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode += this.zzom.get(i2).hashCode();
        }
        return this.zzon.size() > 0 ? this.zzon.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzdu();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzal(iZza);
        }
        if (this.zzon.isEmpty()) {
            return null;
        }
        return this.zzon.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzon.size() + this.zzom.size();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    public final int zza(K k2) {
        int i2;
        int i3;
        int i4;
        int iCompareTo;
        int size = this.zzom.size();
        int i5 = size - 1;
        if (i5 < 0) {
            i2 = 0;
            while (i2 <= i5) {
                i4 = (i2 + i5) / 2;
                iCompareTo = k2.compareTo(this.zzom.get(i4).zzov);
                if (iCompareTo < 0) {
                    i5 = i4 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i4;
                    }
                    i2 = i4 + 1;
                }
            }
            i3 = i2 + 1;
        } else {
            int iCompareTo2 = k2.compareTo(this.zzom.get(i5).zzov);
            if (iCompareTo2 > 0) {
                i3 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i5;
                }
                i2 = 0;
                while (i2 <= i5) {
                    i4 = (i2 + i5) / 2;
                    iCompareTo = k2.compareTo(this.zzom.get(i4).zzov);
                    if (iCompareTo < 0) {
                        i5 = i4 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i4;
                        }
                        i2 = i4 + 1;
                    }
                }
                i3 = i2 + 1;
            }
        }
        return -i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final V put(K k2, V v2) {
        zzdu();
        int iZza = zza(k2);
        if (iZza >= 0) {
            return (V) this.zzom.get(iZza).setValue(v2);
        }
        zzdu();
        boolean zIsEmpty = this.zzom.isEmpty();
        int i2 = this.zzol;
        if (zIsEmpty && !(this.zzom instanceof ArrayList)) {
            this.zzom = new ArrayList(i2);
        }
        int i3 = -(iZza + 1);
        if (i3 >= i2) {
            return zzdv().put(k2, v2);
        }
        if (this.zzom.size() == i2) {
            zzep zzepVarRemove = this.zzom.remove(i2 - 1);
            zzdv().put(zzepVarRemove.zzov, zzepVarRemove.value);
        }
        this.zzom.add(i3, new zzep(this, k2, v2));
        return null;
    }

    public final Map.Entry<K, V> zzak(int i2) {
        return this.zzom.get(i2);
    }

    public final V zzal(int i2) {
        zzdu();
        V v2 = (V) this.zzom.remove(i2).value;
        if (!this.zzon.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzdv().entrySet().iterator();
            List<zzep> list = this.zzom;
            Map.Entry<K, V> next = it.next();
            list.add(new zzep(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v2;
    }

    public final Iterable<Map.Entry<K, V>> zzds() {
        return this.zzon.isEmpty() ? zzem.zzdx() : this.zzon.entrySet();
    }

    public final void zzdu() {
        if (this.zzgu) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap<K, V> zzdv() {
        zzdu();
        if (this.zzon.isEmpty() && !(this.zzon instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzon = treeMap;
            this.zzop = treeMap.descendingMap();
        }
        return (SortedMap) this.zzon;
    }

    public void zzv() {
        if (this.zzgu) {
            return;
        }
        this.zzon = this.zzon.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.zzon);
        this.zzop = this.zzop.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.zzop);
        this.zzgu = true;
    }
}
