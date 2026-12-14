package org.apache.commons.collections.iterators;

import java.util.Iterator;
import org.apache.commons.collections.Unmodifiable;

/* JADX INFO: loaded from: classes20.dex */
public final class UnmodifiableIterator implements Iterator, Unmodifiable {
    public Iterator iterator;

    public static Iterator decorate(Iterator it) {
        if (it == null) {
            throw new IllegalArgumentException("Iterator must not be null");
        }
        if (it instanceof Unmodifiable) {
            return it;
        }
        UnmodifiableIterator unmodifiableIterator = new UnmodifiableIterator();
        unmodifiableIterator.iterator = it;
        return unmodifiableIterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.iterator.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }
}
