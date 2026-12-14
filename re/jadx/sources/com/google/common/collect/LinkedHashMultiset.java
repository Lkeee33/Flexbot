package com.google.common.collect;

/* JADX INFO: loaded from: classes12.dex */
public final class LinkedHashMultiset<E> extends AbstractMapBasedMultiset<E> {
    public static <E> LinkedHashMultiset<E> create() {
        return create(3);
    }

    public static <E> LinkedHashMultiset<E> create(int i2) {
        LinkedHashMultiset<E> linkedHashMultiset = new LinkedHashMultiset<>();
        linkedHashMultiset.backingMap = new ObjectCountLinkedHashMap(i2);
        return linkedHashMultiset;
    }

    public static <E> LinkedHashMultiset<E> create(Iterable<? extends E> iterable) {
        LinkedHashMultiset<E> linkedHashMultisetCreate = create(Multisets.inferDistinctElements(iterable));
        Iterables.addAll(linkedHashMultisetCreate, iterable);
        return linkedHashMultisetCreate;
    }
}
