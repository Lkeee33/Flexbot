package com.google.common.collect;

import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public interface RangeSet<C extends Comparable> {
    Set<Range<C>> asRanges();

    boolean encloses(Range<C> range);

    boolean isEmpty();
}
