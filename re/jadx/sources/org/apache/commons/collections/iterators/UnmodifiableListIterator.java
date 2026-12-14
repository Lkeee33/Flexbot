package org.apache.commons.collections.iterators;

import java.util.ListIterator;
import org.apache.commons.collections.Unmodifiable;

/* JADX INFO: loaded from: classes20.dex */
public final class UnmodifiableListIterator implements ListIterator, Unmodifiable {
    public ListIterator iterator;

    public static ListIterator decorate(ListIterator listIterator) {
        if (listIterator == null) {
            throw new IllegalArgumentException("ListIterator must not be null");
        }
        if (listIterator instanceof Unmodifiable) {
            return listIterator;
        }
        UnmodifiableListIterator unmodifiableListIterator = new UnmodifiableListIterator();
        unmodifiableListIterator.iterator = listIterator;
        return unmodifiableListIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("add() is not supported");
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
    public final void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("set() is not supported");
    }
}
