package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public interface MapDifference<K, V> {

    public interface ValueDifference<V> {
        V leftValue();

        V rightValue();
    }

    boolean areEqual();

    Map<K, ValueDifference<V>> entriesDiffering();

    Map<K, V> entriesInCommon();

    Map<K, V> entriesOnlyOnLeft();

    Map<K, V> entriesOnlyOnRight();
}
