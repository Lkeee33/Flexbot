package com.amazon.ion.impl;

import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes24.dex */
public class _Private_RecyclingStack$$Iterator<T> implements ListIterator<T> {
    private int cursor;
    final /* synthetic */ _Private_RecyclingStack this$0;

    private _Private_RecyclingStack$$Iterator(_Private_RecyclingStack _private_recyclingstack) {
        this.this$0 = _private_recyclingstack;
    }

    @Override // java.util.ListIterator
    public void add(T t2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.cursor >= 0;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.cursor + 1 <= this.this$0.currentIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        List list = this.this$0.elements;
        int i2 = this.cursor;
        this.cursor = i2 - 1;
        return (T) list.get(i2);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.cursor;
    }

    @Override // java.util.ListIterator
    public T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        List list = this.this$0.elements;
        int i2 = this.cursor + 1;
        this.cursor = i2;
        return (T) list.get(i2);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.cursor + 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void set(T t2) {
        throw new UnsupportedOperationException();
    }
}
