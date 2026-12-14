package org.apache.commons.collections.iterators;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes20.dex */
public class AbstractListIteratorDecorator implements ListIterator {
    public final ListIterator iterator;

    public AbstractListIteratorDecorator(ListIterator listIterator) {
        if (listIterator == null) {
            throw new IllegalArgumentException("ListIterator must not be null");
        }
        this.iterator = listIterator;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.iterator.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.iterator.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.iterator.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.iterator.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.iterator.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.iterator.remove();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        this.iterator.set(obj);
    }
}
