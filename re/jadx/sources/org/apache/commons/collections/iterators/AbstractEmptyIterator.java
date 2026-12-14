package org.apache.commons.collections.iterators;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractEmptyIterator {
    public final Object getValue() {
        throw new IllegalStateException("Iterator contains no elements");
    }

    public final boolean hasNext() {
        return false;
    }

    public final Object next() {
        throw new NoSuchElementException("Iterator contains no elements");
    }

    public final void remove() {
        throw new IllegalStateException("Iterator contains no elements");
    }
}
