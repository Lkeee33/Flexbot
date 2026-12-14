package com.google.android.gms.internal.vision;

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

/* JADX INFO: loaded from: classes10.dex */
public class zzhz<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public final int zzaae;
    public List<zzig> zzaaf = Collections.EMPTY_LIST;
    public Map<K, V> zzaag;
    public volatile zzii zzaah;
    public Map<K, V> zzaai;
    public volatile zzic zzaaj;
    public boolean zztn;

    public zzhz(int i2) {
        this.zzaae = i2;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.zzaag = map;
        this.zzaai = map;
    }

    public static <FieldDescriptorType extends zzfr<FieldDescriptorType>> zzhz<FieldDescriptorType, Object> zzbo(int i2) {
        return new zzia(i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzgx();
        if (!this.zzaaf.isEmpty()) {
            this.zzaaf.clear();
        }
        if (this.zzaag.isEmpty()) {
            return;
        }
        this.zzaag.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzaag.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.zzaah == null) {
            this.zzaah = new zzii(this);
        }
        return this.zzaah;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhz)) {
            return super.equals(obj);
        }
        zzhz zzhzVar = (zzhz) obj;
        int size = size();
        if (size == zzhzVar.size()) {
            int size2 = this.zzaaf.size();
            if (size2 != zzhzVar.zzaaf.size()) {
                return ((AbstractSet) entrySet()).equals(zzhzVar.entrySet());
            }
            for (int i2 = 0; i2 < size2; i2++) {
                if (zzbp(i2).equals(zzhzVar.zzbp(i2))) {
                }
            }
            if (size2 != size) {
                return this.zzaag.equals(zzhzVar.zzaag);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        return iZza >= 0 ? (V) this.zzaaf.get(iZza).value : this.zzaag.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.zzaaf.size();
        int iHashCode = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode += this.zzaaf.get(i2).hashCode();
        }
        return this.zzaag.size() > 0 ? this.zzaag.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzgx();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzbq(iZza);
        }
        if (this.zzaag.isEmpty()) {
            return null;
        }
        return this.zzaag.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzaag.size() + this.zzaaf.size();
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
        int size = this.zzaaf.size();
        int i5 = size - 1;
        if (i5 < 0) {
            i2 = 0;
            while (i2 <= i5) {
                i4 = (i2 + i5) / 2;
                iCompareTo = k2.compareTo(this.zzaaf.get(i4).zzaao);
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
            int iCompareTo2 = k2.compareTo(this.zzaaf.get(i5).zzaao);
            if (iCompareTo2 > 0) {
                i3 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i5;
                }
                i2 = 0;
                while (i2 <= i5) {
                    i4 = (i2 + i5) / 2;
                    iCompareTo = k2.compareTo(this.zzaaf.get(i4).zzaao);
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
        zzgx();
        int iZza = zza(k2);
        if (iZza >= 0) {
            return (V) this.zzaaf.get(iZza).setValue(v2);
        }
        zzgx();
        boolean zIsEmpty = this.zzaaf.isEmpty();
        int i2 = this.zzaae;
        if (zIsEmpty && !(this.zzaaf instanceof ArrayList)) {
            this.zzaaf = new ArrayList(i2);
        }
        int i3 = -(iZza + 1);
        if (i3 >= i2) {
            return zzgy().put(k2, v2);
        }
        if (this.zzaaf.size() == i2) {
            zzig zzigVarRemove = this.zzaaf.remove(i2 - 1);
            zzgy().put(zzigVarRemove.zzaao, zzigVarRemove.value);
        }
        this.zzaaf.add(i3, new zzig(this, k2, v2));
        return null;
    }

    public final Map.Entry<K, V> zzbp(int i2) {
        return this.zzaaf.get(i2);
    }

    public final V zzbq(int i2) {
        zzgx();
        V v2 = (V) this.zzaaf.remove(i2).value;
        if (!this.zzaag.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzgy().entrySet().iterator();
            List<zzig> list = this.zzaaf;
            Map.Entry<K, V> next = it.next();
            list.add(new zzig(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v2;
    }

    public void zzci() {
        if (this.zztn) {
            return;
        }
        this.zzaag = this.zzaag.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.zzaag);
        this.zzaai = this.zzaai.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.zzaai);
        this.zztn = true;
    }

    public final Iterable<Map.Entry<K, V>> zzgv() {
        return this.zzaag.isEmpty() ? zzid.zzha() : this.zzaag.entrySet();
    }

    public final void zzgx() {
        if (this.zztn) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap<K, V> zzgy() {
        zzgx();
        if (this.zzaag.isEmpty() && !(this.zzaag instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzaag = treeMap;
            this.zzaai = treeMap.descendingMap();
        }
        return (SortedMap) this.zzaag;
    }
}
