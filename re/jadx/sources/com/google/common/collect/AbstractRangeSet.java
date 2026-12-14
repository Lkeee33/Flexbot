package com.google.common.collect;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractRangeSet<C extends Comparable> implements RangeSet<C> {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RangeSet) {
            return asRanges().equals(((RangeSet) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.RangeSet
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public final String toString() {
        return asRanges().toString();
    }
}
