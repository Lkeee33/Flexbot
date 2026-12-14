package com.scandit.datacapture.core.internal.module.utils;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt__ArraysJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c extends ConcurrentHashMap {
    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof c) && hashCode() == ((c) obj).hashCode();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iHashCode;
        Set<Map.Entry> setEntrySet = entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        int i2 = 0;
        for (Map.Entry entry : setEntrySet) {
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iHashCode2 = ((i2 * 31) + (key != null ? key.hashCode() : 0)) * 31;
            if (value instanceof Object[]) {
                iHashCode = ArraysKt__ArraysJVMKt.contentDeepHashCode((Object[]) value);
            } else if (value instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) value);
            } else {
                iHashCode = value != null ? value.hashCode() : 0;
            }
            i2 = iHashCode2 + iHashCode;
        }
        return i2;
    }
}
