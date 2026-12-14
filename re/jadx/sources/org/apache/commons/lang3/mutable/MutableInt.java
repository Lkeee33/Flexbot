package org.apache.commons.lang3.mutable;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes20.dex */
public class MutableInt extends Number implements Comparable<MutableInt> {
    private static final long serialVersionUID = 512176391864L;
    public int value;

    public MutableInt() {
    }

    public MutableInt(int i2) {
        this.value = 1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(MutableInt mutableInt) {
        return NumberUtils.compare(this.value, mutableInt.value);
    }

    public final int decrementAndGet() {
        int i2 = this.value - 1;
        this.value = i2;
        return i2;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.value == ((MutableInt) obj).value;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value;
    }

    public final void increment() {
        this.value++;
    }

    @Override // java.lang.Number
    public final int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public final long longValue() {
        return this.value;
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
