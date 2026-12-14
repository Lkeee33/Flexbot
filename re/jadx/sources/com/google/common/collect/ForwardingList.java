package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    public void add(int i2, E e2) {
        delegate();
        Collections.EMPTY_LIST.add(i2, e2);
    }

    public boolean addAll(int i2, Collection<? extends E> collection) {
        delegate();
        return Collections.EMPTY_LIST.addAll(i2, collection);
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public /* bridge */ /* synthetic */ Object delegate() {
        delegate();
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public /* bridge */ /* synthetic */ Collection delegate() {
        delegate();
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public abstract List<E> delegate();

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        delegate();
        return Collections.EMPTY_LIST.equals(obj);
    }

    @Override // java.util.List
    public final E get(int i2) {
        delegate();
        return (E) Collections.EMPTY_LIST.get(i2);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        delegate();
        return Collections.EMPTY_LIST.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        delegate();
        return Collections.EMPTY_LIST.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        delegate();
        return Collections.EMPTY_LIST.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator() {
        delegate();
        return Collections.EMPTY_LIST.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator(int i2) {
        delegate();
        return Collections.EMPTY_LIST.listIterator(i2);
    }

    @Override // java.util.List
    public final E remove(int i2) {
        delegate();
        return (E) Collections.EMPTY_LIST.remove(i2);
    }

    @Override // java.util.List
    public final E set(int i2, E e2) {
        delegate();
        return (E) Collections.EMPTY_LIST.set(i2, e2);
    }

    @Override // java.util.List
    public final List<E> subList(int i2, int i3) {
        delegate();
        return Collections.EMPTY_LIST.subList(i2, i3);
    }
}
