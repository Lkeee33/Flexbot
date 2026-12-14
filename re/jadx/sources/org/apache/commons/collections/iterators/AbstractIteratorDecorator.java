package org.apache.commons.collections.iterators;

import java.util.Iterator;

/* JADX INFO: loaded from: classes20.dex */
public class AbstractIteratorDecorator implements Iterator {
    public final Iterator iterator;

    public AbstractIteratorDecorator(Iterator it) {
        if (it == null) {
            throw new IllegalArgumentException("Iterator must not be null");
        }
        this.iterator = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iterator.remove();
    }
}
