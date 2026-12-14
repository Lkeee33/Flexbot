package com.amazon.ion.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes24.dex */
public final class _Private_RecyclingStack<T> implements Iterable<T> {
    private final ElementFactory<T> elementFactory;
    private final List<T> elements;
    public Iterator stackIterator;
    private int currentIndex = -1;
    private T top = null;

    public interface ElementFactory<T> {
        T newElement();
    }

    @FunctionalInterface
    public interface Recycler<T> {
        void recycle(T t2);
    }

    public _Private_RecyclingStack(int i2, ElementFactory<T> elementFactory) {
        this.elements = new ArrayList(i2);
        this.elementFactory = elementFactory;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

    @Override // java.lang.Iterable
    public ListIterator<T> iterator() {
        Iterator iterator = this.stackIterator;
        if (iterator != null) {
            ((_Private_RecyclingStack$$Iterator) iterator).cursor = this.currentIndex;
        } else {
            this.stackIterator = new _Private_RecyclingStack$$Iterator(this);
        }
        return this.stackIterator;
    }

    public T peek() {
        return this.top;
    }

    public T pop() {
        T t2 = this.top;
        int i2 = this.currentIndex - 1;
        this.currentIndex = i2;
        if (i2 >= 0) {
            this.top = this.elements.get(i2);
            return t2;
        }
        this.top = null;
        this.currentIndex = -1;
        return t2;
    }

    public T push(Recycler<T> recycler) {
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
        return this.top;
    }

    public int size() {
        return this.currentIndex + 1;
    }
}
