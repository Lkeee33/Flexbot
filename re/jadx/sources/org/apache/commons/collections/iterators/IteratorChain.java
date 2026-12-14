package org.apache.commons.collections.iterators;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes20.dex */
public class IteratorChain implements Iterator {
    public final ArrayList iteratorChain = new ArrayList();
    public int currentIteratorIndex = 0;
    public Iterator currentIterator = null;
    public Iterator lastUsedIterator = null;
    public boolean isLocked = false;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.isLocked) {
            this.isLocked = true;
        }
        updateCurrentIterator();
        Iterator it = this.currentIterator;
        this.lastUsedIterator = it;
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.isLocked) {
            this.isLocked = true;
        }
        updateCurrentIterator();
        Iterator it = this.currentIterator;
        this.lastUsedIterator = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.isLocked) {
            this.isLocked = true;
        }
        if (this.currentIterator == null) {
            updateCurrentIterator();
        }
        this.lastUsedIterator.remove();
    }

    public final void updateCurrentIterator() {
        Iterator it = this.currentIterator;
        ArrayList arrayList = this.iteratorChain;
        if (it == null) {
            if (arrayList.isEmpty()) {
                this.currentIterator = EmptyIterator.INSTANCE;
            } else {
                this.currentIterator = (Iterator) arrayList.get(0);
            }
            this.lastUsedIterator = this.currentIterator;
        }
        while (!this.currentIterator.hasNext() && this.currentIteratorIndex < arrayList.size() - 1) {
            int i2 = this.currentIteratorIndex + 1;
            this.currentIteratorIndex = i2;
            this.currentIterator = (Iterator) arrayList.get(i2);
        }
    }
}
