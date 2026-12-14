package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public final class Platform {
    private Platform() {
    }

    public static <T> T[] copy(Object[] objArr, int i2, int i3, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i2, i3, tArr.getClass());
    }

    public static <E extends Enum<E>> Class<E> getDeclaringClassOrObjectForJ2cl(E e2) {
        return e2.getDeclaringClass();
    }

    public static <T> T[] newArray(T[] tArr, int i2) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i2);
    }

    public static <K, V> Map<K, V> newHashMapWithExpectedSize(int i2) {
        return CompactHashMap.createWithExpectedSize(i2);
    }

    public static <E> Set<E> newHashSetWithExpectedSize(int i2) {
        return CompactHashSet.createWithExpectedSize(i2);
    }

    public static <K, V> Map<K, V> newLinkedHashMapWithExpectedSize(int i2) {
        return CompactLinkedHashMap.createWithExpectedSize(i2);
    }

    public static <E> Set<E> newLinkedHashSetWithExpectedSize(int i2) {
        return CompactLinkedHashSet.createWithExpectedSize(i2);
    }

    public static <E> Set<E> preservesInsertionOrderOnAddsSet() {
        return CompactHashSet.create();
    }

    public static <K, V> Map<K, V> preservesInsertionOrderOnPutsMap() {
        return CompactHashMap.create();
    }

    public static <K, V> Map<K, V> preservesInsertionOrderOnPutsMapWithExpectedSize(int i2) {
        return Maps.newLinkedHashMapWithExpectedSize(i2);
    }

    public static int reduceExponentIfGwt(int i2) {
        return i2;
    }

    public static int reduceIterationsIfGwt(int i2) {
        return i2;
    }

    public static MapMaker tryWeakKeys(MapMaker mapMaker) {
        mapMaker.weakKeys();
        return mapMaker;
    }
}
