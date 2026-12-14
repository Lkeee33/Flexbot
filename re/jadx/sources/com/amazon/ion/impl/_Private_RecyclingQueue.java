package com.amazon.ion.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class _Private_RecyclingQueue<T> {
    private final ElementFactory<T> elementFactory;
    private final List<T> elements;
    private T top;
    private int currentIndex = -1;
    private final _Private_RecyclingQueue<T>.ElementIterator iterator = new ElementIterator();

    public interface ElementFactory<T> {
        T newElement();
    }

    public class ElementIterator implements Iterator<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3107i;

        private ElementIterator() {
            this.f3107i = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3107i <= _Private_RecyclingQueue.this.currentIndex;
        }

        @Override // java.util.Iterator
        public T next() {
            List list = _Private_RecyclingQueue.this.elements;
            int i2 = this.f3107i;
            this.f3107i = i2 + 1;
            return (T) list.get(i2);
        }
    }

    @FunctionalInterface
    public interface Recycler<T> {
        void recycle(T t2);
    }

    public _Private_RecyclingQueue(int i2, ElementFactory<T> elementFactory) {
        this.elements = new ArrayList(i2);
        this.elementFactory = elementFactory;
    }

    public void clear() {
        this.currentIndex = -1;
    }

    public T get(int i2) {
        return this.elements.get(i2);
    }

    public boolean isEmpty() {
        return this.currentIndex < 0;
    }

    public Iterator<T> iterate() {
        _Private_RecyclingQueue<T>.ElementIterator elementIterator = this.iterator;
        elementIterator.f3107i = 0;
        return elementIterator;
    }

    public int push(Recycler<T> recycler) {
        int i2 = this.currentIndex + 1;
        this.currentIndex = i2;
        if (i2 >= this.elements.size()) {
            T tNewElement = this.elementFactory.newElement();
            this.top = tNewElement;
            this.elements.add(tNewElement);
        } else {
            this.top = this.elements.get(this.currentIndex);
        }
        recycler.recycle(this.top);
        return this.currentIndex;
    }

    public void remove() {
        this.currentIndex = Math.max(-1, this.currentIndex - 1);
    }

    public int size() {
        return this.currentIndex + 1;
    }

    public void truncate(int i2) {
        this.currentIndex = i2;
    }
}
