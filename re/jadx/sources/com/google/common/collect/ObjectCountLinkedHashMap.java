package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class ObjectCountLinkedHashMap<K> extends ObjectCountHashMap<K> {
    private static final int ENDPOINT = -2;
    public transient int firstEntry;
    public transient int lastEntry;
    public transient long[] links;

    public ObjectCountLinkedHashMap() {
        super(3);
    }

    public static <K> ObjectCountLinkedHashMap<K> create() {
        return new ObjectCountLinkedHashMap<>();
    }

    public static <K> ObjectCountLinkedHashMap<K> createWithExpectedSize(int i2) {
        return new ObjectCountLinkedHashMap<>(i2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final void clear() {
        super.clear();
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final int firstIndex() {
        int i2 = this.firstEntry;
        if (i2 == -2) {
            return -1;
        }
        return i2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final void init(int i2) {
        super.init(i2);
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] jArr = new long[i2];
        this.links = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final void insertEntry(int i2, int i3, int i4, Object obj) {
        super.insertEntry(i2, i3, i4, obj);
        setSucceeds(this.lastEntry, i2);
        setSucceeds(i2, -2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final void moveLastEntry(int i2) {
        int i3 = this.size - 1;
        long j2 = this.links[i2];
        setSucceeds((int) (j2 >>> 32), (int) j2);
        if (i2 < i3) {
            setSucceeds((int) (this.links[i3] >>> 32), i2);
            setSucceeds(i2, (int) this.links[i3]);
        }
        super.moveLastEntry(i2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final int nextIndex(int i2) {
        int i3 = (int) this.links[i2];
        if (i3 == -2) {
            return -1;
        }
        return i3;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final int nextIndexAfterRemove(int i2, int i3) {
        return i2 == this.size ? i3 : i2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public final void resizeEntries(int i2) {
        super.resizeEntries(i2);
        long[] jArr = this.links;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i2);
        this.links = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i2, -1L);
    }

    public final void setSucceeds(int i2, int i3) {
        if (i2 == -2) {
            this.firstEntry = i3;
        } else {
            long[] jArr = this.links;
            jArr[i2] = (jArr[i2] & (-4294967296L)) | (((long) i3) & 4294967295L);
        }
        if (i3 == -2) {
            this.lastEntry = i2;
        } else {
            long[] jArr2 = this.links;
            jArr2[i3] = (4294967295L & jArr2[i3]) | (((long) i2) << 32);
        }
    }
}
