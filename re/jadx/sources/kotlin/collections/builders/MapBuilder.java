package kotlin.collections.builders;

import androidx.exifinterface.media.ExifInterface;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.RangesKt___RangesKt;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \b*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\u0006\b\t\n\u000b\f\rB\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final MapBuilder Empty;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;
    public MapBuilderEntries<K, V> entriesView;
    public int[] hashArray;
    public int hashShift;
    public boolean isReadOnly;
    public K[] keysArray;
    public MapBuilderKeys<K> keysView;
    public int length;
    public int maxProbeDistance;
    public int modCount;
    public int[] presenceArray;
    public int size;
    public V[] valuesArray;
    public MapBuilderValues<V> valuesView;

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "", "MAGIC", "I", "INITIAL_CAPACITY", "INITIAL_MAX_PROBE_DISTANCE", "TOMBSTONE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final int access$computeHashSize(Companion companion, int i2) {
            companion.getClass();
            return Integer.highestOneBit(RangesKt___RangesKt.coerceAtLeast(i2, 1) * 3);
        }

        public static final int access$computeShift(Companion companion, int i2) {
            companion.getClass();
            return Integer.numberOfLeadingZeros(i2) + 1;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        @Override // java.util.Iterator
        public final Object next() {
            checkForComodification$kotlin_stdlib();
            int i2 = this.index;
            MapBuilder<K, V> mapBuilder = this.map;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i3 = this.index;
            this.index = i3 + 1;
            this.lastIndex = i3;
            EntryRef entryRef = new EntryRef(mapBuilder, i3);
            initNext$kotlin_stdlib();
            return entryRef;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {
        public final int expectedModCount;
        public final int index;
        public final MapBuilder<K, V> map;

        public EntryRef(MapBuilder<K, V> map, int i2) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.index = i2;
            this.expectedModCount = map.modCount;
        }

        public final void checkForComodification$3() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            checkForComodification$3();
            return (K) this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            checkForComodification$3();
            Object[] objArr = this.map.valuesArray;
            Intrinsics.checkNotNull(objArr);
            return (V) objArr[this.index];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            checkForComodification$3();
            MapBuilder<K, V> mapBuilder = this.map;
            mapBuilder.checkIsMutable$kotlin_stdlib();
            Object[] objArrAccess$allocateValuesArray = MapBuilder.access$allocateValuesArray(mapBuilder);
            int i2 = this.index;
            V v3 = (V) objArrAccess$allocateValuesArray[i2];
            objArrAccess$allocateValuesArray[i2] = v2;
            return v3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static class Itr<K, V> {
        public int expectedModCount;
        public int index;
        public int lastIndex;
        public final MapBuilder<K, V> map;

        public Itr(MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = map.modCount;
            initNext$kotlin_stdlib();
        }

        public final void checkForComodification$kotlin_stdlib() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        public final void initNext$kotlin_stdlib() {
            while (true) {
                int i2 = this.index;
                MapBuilder<K, V> mapBuilder = this.map;
                if (i2 >= mapBuilder.length) {
                    return;
                }
                int[] iArr = mapBuilder.presenceArray;
                int i3 = this.index;
                if (iArr[i3] >= 0) {
                    return;
                } else {
                    this.index = i3 + 1;
                }
            }
        }

        public final void remove() {
            checkForComodification$kotlin_stdlib();
            if (this.lastIndex == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            MapBuilder<K, V> mapBuilder = this.map;
            mapBuilder.checkIsMutable$kotlin_stdlib();
            mapBuilder.removeEntryAt(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = mapBuilder.modCount;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        @Override // java.util.Iterator
        public final K next() {
            checkForComodification$kotlin_stdlib();
            int i2 = this.index;
            MapBuilder<K, V> mapBuilder = this.map;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i3 = this.index;
            this.index = i3 + 1;
            this.lastIndex = i3;
            K k2 = (K) mapBuilder.keysArray[this.lastIndex];
            initNext$kotlin_stdlib();
            return k2;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        @Override // java.util.Iterator
        public final V next() {
            checkForComodification$kotlin_stdlib();
            int i2 = this.index;
            MapBuilder<K, V> mapBuilder = this.map;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i3 = this.index;
            this.index = i3 + 1;
            this.lastIndex = i3;
            Object[] objArr = mapBuilder.valuesArray;
            Intrinsics.checkNotNull(objArr);
            V v2 = (V) objArr[this.lastIndex];
            initNext$kotlin_stdlib();
            return v2;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        Empty = mapBuilder;
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i2) {
        K[] kArr = (K[]) ListBuilderKt.arrayOfUninitializedElements(i2);
        int[] iArr = new int[i2];
        Companion companion = INSTANCE;
        int iAccess$computeHashSize = Companion.access$computeHashSize(companion, i2);
        this.keysArray = kArr;
        this.valuesArray = null;
        this.presenceArray = iArr;
        this.hashArray = new int[iAccess$computeHashSize];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Companion.access$computeShift(companion, iAccess$computeHashSize);
    }

    public static final Object[] access$allocateValuesArray(MapBuilder mapBuilder) {
        V[] vArr = mapBuilder.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) ListBuilderKt.arrayOfUninitializedElements(mapBuilder.keysArray.length);
        mapBuilder.valuesArray = vArr2;
        return vArr2;
    }

    public final int addKey$kotlin_stdlib(K k2) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iHash = hash(k2);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.maxProbeDistance * 2, this.hashArray.length / 2);
            int i2 = 0;
            while (true) {
                int[] iArr = this.hashArray;
                int i3 = iArr[iHash];
                if (i3 == 0) {
                    int i4 = this.length;
                    K[] kArr = this.keysArray;
                    if (i4 >= kArr.length) {
                        ensureExtraCapacity$1(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.length = i5;
                    kArr[i4] = k2;
                    this.presenceArray[i4] = iHash;
                    iArr[iHash] = i5;
                    this.size++;
                    this.modCount++;
                    if (i2 > this.maxProbeDistance) {
                        this.maxProbeDistance = i2;
                    }
                    return i4;
                }
                if (Intrinsics.areEqual(this.keysArray[i3 - 1], k2)) {
                    return -i3;
                }
                i2++;
                if (i2 > iCoerceAtMost) {
                    rehash(this.hashArray.length * 2);
                    break;
                }
                iHash = iHash == 0 ? this.hashArray.length - 1 : iHash - 1;
            }
        }
    }

    public final MapBuilder build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (this.size > 0) {
            return this;
        }
        MapBuilder mapBuilder = Empty;
        Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        checkIsMutable$kotlin_stdlib();
        int i2 = this.length - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    this.hashArray[i4] = 0;
                    iArr[i3] = -1;
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        ListBuilderKt.resetRange(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            ListBuilderKt.resetRange(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.modCount++;
    }

    public final void compact(boolean z2) {
        int i2;
        V[] vArr = this.valuesArray;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = this.length;
            if (i3 >= i2) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i5 = iArr[i3];
            if (i5 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i4] = kArr[i3];
                if (vArr != null) {
                    vArr[i4] = vArr[i3];
                }
                if (z2) {
                    iArr[i4] = i5;
                    this.hashArray[i5] = i4 + 1;
                }
                i4++;
            }
            i3++;
        }
        ListBuilderKt.resetRange(this.keysArray, i4, i2);
        if (vArr != null) {
            ListBuilderKt.resetRange(vArr, i4, this.length);
        }
        this.length = i4;
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
        for (Object obj : m2) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iFindKey = findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        return Intrinsics.areEqual(vArr[iFindKey], entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return findKey(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return findValue(obj) >= 0;
    }

    public final void ensureExtraCapacity$1(int i2) {
        K[] kArr = this.keysArray;
        int length = kArr.length;
        int i3 = this.length;
        int i4 = length - i3;
        int i5 = i3 - this.size;
        if (i4 < i2 && i4 + i5 >= i2 && i5 >= kArr.length / 4) {
            compact(true);
            return;
        }
        int i6 = i3 + i2;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        if (i6 > kArr.length) {
            AbstractList.Companion companion = AbstractList.INSTANCE;
            int length2 = kArr.length;
            companion.getClass();
            int iNewCapacity$kotlin_stdlib = AbstractList.Companion.newCapacity$kotlin_stdlib(length2, i6);
            this.keysArray = (K[]) ListBuilderKt.copyOfUninitializedElements(this.keysArray, iNewCapacity$kotlin_stdlib);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) ListBuilderKt.copyOfUninitializedElements(vArr, iNewCapacity$kotlin_stdlib) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iNewCapacity$kotlin_stdlib);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iAccess$computeHashSize = Companion.access$computeHashSize(INSTANCE, iNewCapacity$kotlin_stdlib);
            if (iAccess$computeHashSize > this.hashArray.length) {
                rehash(iAccess$computeHashSize);
            }
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        MapBuilderEntries<K, V> mapBuilderEntries = this.entriesView;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries<K, V> mapBuilderEntries2 = new MapBuilderEntries<>(this);
        this.entriesView = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.size == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet());
    }

    public final int findKey(K k2) {
        int iHash = hash(k2);
        int i2 = this.maxProbeDistance;
        while (true) {
            int i3 = this.hashArray[iHash];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (Intrinsics.areEqual(this.keysArray[i4], k2)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            iHash = iHash == 0 ? this.hashArray.length - 1 : iHash - 1;
        }
    }

    public final int findValue(V v2) {
        int i2 = this.length;
        while (true) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
            if (this.presenceArray[i2] >= 0) {
                V[] vArr = this.valuesArray;
                Intrinsics.checkNotNull(vArr);
                if (Intrinsics.areEqual(vArr[i2], v2)) {
                    return i2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V get(Object obj) {
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        return vArr[iFindKey];
    }

    public final int hash(K k2) {
        return ((k2 != null ? k2.hashCode() : 0) * MAGIC) >>> this.hashShift;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "map");
        EntriesItr entriesItr = new EntriesItr(this);
        int i2 = 0;
        while (entriesItr.hasNext()) {
            int i3 = entriesItr.index;
            MapBuilder<K, V> mapBuilder = entriesItr.map;
            if (i3 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i4 = entriesItr.index;
            entriesItr.index = i4 + 1;
            entriesItr.lastIndex = i4;
            Object obj = mapBuilder.keysArray[entriesItr.lastIndex];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mapBuilder.valuesArray;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[entriesItr.lastIndex];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            entriesItr.initNext$kotlin_stdlib();
            i2 += iHashCode ^ iHashCode2;
        }
        return i2;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        MapBuilderKeys<K> mapBuilderKeys = this.keysView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys<K> mapBuilderKeys2 = new MapBuilderKeys<>(this);
        this.keysView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    @Override // java.util.Map
    public final V put(K k2, V v2) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(k2);
        V[] vArr = this.valuesArray;
        if (vArr == null) {
            vArr = (V[]) ListBuilderKt.arrayOfUninitializedElements(this.keysArray.length);
            this.valuesArray = vArr;
        }
        if (iAddKey$kotlin_stdlib >= 0) {
            vArr[iAddKey$kotlin_stdlib] = v2;
            return null;
        }
        int i2 = (-iAddKey$kotlin_stdlib) - 1;
        V v3 = vArr[i2];
        vArr[i2] = v2;
        return v3;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        checkIsMutable$kotlin_stdlib();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        ensureExtraCapacity$1(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
            V[] vArr = this.valuesArray;
            if (vArr == null) {
                vArr = (V[]) ListBuilderKt.arrayOfUninitializedElements(this.keysArray.length);
                this.valuesArray = vArr;
            }
            if (iAddKey$kotlin_stdlib >= 0) {
                vArr[iAddKey$kotlin_stdlib] = entry.getValue();
            } else {
                int i2 = (-iAddKey$kotlin_stdlib) - 1;
                if (!Intrinsics.areEqual(entry.getValue(), vArr[i2])) {
                    vArr[i2] = entry.getValue();
                }
            }
        }
    }

    public final void rehash(int i2) {
        int[] iArr;
        this.modCount++;
        int i3 = 0;
        if (this.length > this.size) {
            compact(false);
        }
        this.hashArray = new int[i2];
        this.hashShift = Companion.access$computeShift(INSTANCE, i2);
        while (i3 < this.length) {
            int i4 = i3 + 1;
            int iHash = hash(this.keysArray[i3]);
            int i5 = this.maxProbeDistance;
            while (true) {
                iArr = this.hashArray;
                if (iArr[iHash] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iHash = iHash == 0 ? iArr.length - 1 : iHash - 1;
            }
            iArr[iHash] = i4;
            this.presenceArray[i3] = iHash;
            i3 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        V v2 = vArr[iFindKey];
        removeEntryAt(iFindKey);
        return v2;
    }

    public final void removeEntryAt(int i2) {
        int i3;
        int i4;
        int iHash;
        int[] iArr;
        ListBuilderKt.resetAt(this.keysArray, i2);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            ListBuilderKt.resetAt(vArr, i2);
        }
        int length = this.presenceArray[i2];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.hashArray.length - 1 : length - 1;
                int[] iArr2 = this.hashArray;
                i3 = iArr2[length];
                i6++;
                if (i6 > this.maxProbeDistance) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i3 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i4 = i3 - 1;
                    iHash = hash(this.keysArray[i4]) - length;
                    iArr = this.hashArray;
                }
            } while ((iHash & (iArr.length - 1)) < i6);
            iArr[i5] = i3;
            this.presenceArray[i4] = i5;
        }
        this.presenceArray[i2] = -1;
        this.size--;
        this.modCount++;
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.size * 3) + 2);
        sb.append(VectorFormat.DEFAULT_PREFIX);
        Intrinsics.checkNotNullParameter(this, "map");
        EntriesItr entriesItr = new EntriesItr(this);
        int i2 = 0;
        while (entriesItr.hasNext()) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb, "sb");
            int i3 = entriesItr.index;
            MapBuilder<K, V> mapBuilder = entriesItr.map;
            if (i3 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i4 = entriesItr.index;
            entriesItr.index = i4 + 1;
            entriesItr.lastIndex = i4;
            Object obj = mapBuilder.keysArray[entriesItr.lastIndex];
            if (obj == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = mapBuilder.valuesArray;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[entriesItr.lastIndex];
            if (obj2 == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            entriesItr.initNext$kotlin_stdlib();
            i2++;
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        MapBuilderValues<V> mapBuilderValues = this.valuesView;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues<V> mapBuilderValues2 = new MapBuilderValues<>(this);
        this.valuesView = mapBuilderValues2;
        return mapBuilderValues2;
    }
}
