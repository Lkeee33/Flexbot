package com.google.common.collect;

import com.google.common.cache.ReferenceEntry;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
    public T nextOrNull;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractSequentialIterator(ReferenceEntry referenceEntry) {
        this.nextOrNull = referenceEntry;
    }

    public abstract ReferenceEntry computeNext(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t2 = this.nextOrNull;
        if (t2 == null) {
            throw new NoSuchElementException();
        }
        this.nextOrNull = (T) computeNext(t2);
        return t2;
    }
}
