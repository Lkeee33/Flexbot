package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private static final int ENDPOINT = -2;
    public transient int firstEntry;
    public transient int lastEntry;
    public transient long[] links;

    public CompactLinkedHashMap() {
        super(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i2) {
        return new CompactLinkedHashMap<>(i2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void accessEntry(int i2) {
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int adjustAfterRemove(int i2, int i3) {
        return i2 >= size() ? i3 : i2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    public final Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final LinkedHashMap createHashFloodingResistantDelegate(int i2) {
        return new LinkedHashMap(i2, 1.0f, false);
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int firstEntryIndex() {
        return this.firstEntry;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int getSuccessor(int i2) {
        return ((int) requireLinks()[i2]) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void init(int i2) {
        super.init(i2);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void insertEntry(int i2, K k2, V v2, int i3, int i4) {
        super.insertEntry(i2, k2, v2, i3, i4);
        setSucceeds(this.lastEntry, i2);
        setSucceeds(i2, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void moveLastEntry(int i2, int i3) {
        int size = size() - 1;
        super.moveLastEntry(i2, i3);
        setSucceeds(((int) (requireLinks()[i2] >>> 32)) - 1, getSuccessor(i2));
        if (i2 < size) {
            setSucceeds(((int) (requireLinks()[size] >>> 32)) - 1, i2);
            setSucceeds(i2, getSuccessor(size));
        }
        requireLinks()[size] = 0;
    }

    public final long[] requireLinks() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void resizeEntries(int i2) {
        super.resizeEntries(i2);
        this.links = Arrays.copyOf(requireLinks(), i2);
    }

    public final void setSucceeds(int i2, int i3) {
        if (i2 == -2) {
            this.firstEntry = i3;
        } else {
            requireLinks()[i2] = (requireLinks()[i2] & (-4294967296L)) | (((long) (i3 + 1)) & 4294967295L);
        }
        if (i3 == -2) {
            this.lastEntry = i2;
        } else {
            requireLinks()[i3] = (4294967295L & requireLinks()[i3]) | (((long) (i2 + 1)) << 32);
        }
    }
}
