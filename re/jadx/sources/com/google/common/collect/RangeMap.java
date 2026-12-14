package com.google.common.collect;

import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public interface RangeMap<K extends Comparable, V> {
    Map<Range<K>, V> asMapOfRanges();
}
