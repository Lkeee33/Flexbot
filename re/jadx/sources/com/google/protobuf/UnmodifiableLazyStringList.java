package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes15.dex */
public final class UnmodifiableLazyStringList extends AbstractList<String> implements LazyStringList, RandomAccess {
    public final LazyStringArrayList list;

    /* JADX INFO: renamed from: com.google.protobuf.UnmodifiableLazyStringList$1, reason: invalid class name */
    public class AnonymousClass1 implements ListIterator<String> {
        public ListIterator<String> iter;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.iter.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.iter.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.iter.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.iter.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.iter.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.UnmodifiableLazyStringList$2, reason: invalid class name */
    public class AnonymousClass2 implements Iterator<String> {
        public Iterator<String> iter;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.iter.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.iter.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList(LazyStringArrayList lazyStringArrayList) {
        this.list = lazyStringArrayList;
    }

    @Override // com.google.protobuf.LazyStringList
    public final void add(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return this.list.get(i2);
    }

    @Override // com.google.protobuf.LazyStringList
    public final ByteString getByteString(int i2) {
        return this.list.getByteString(i2);
    }

    @Override // com.google.protobuf.LazyStringList
    public final Object getRaw(int i2) {
        return this.list.list.get(i2);
    }

    @Override // com.google.protobuf.LazyStringList
    public final List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.list.list);
    }

    @Override // com.google.protobuf.LazyStringList
    public final LazyStringList getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.iter = this.list.iterator();
        return anonymousClass2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.iter = this.list.listIterator(i2);
        return anonymousClass1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.list.size();
    }
}
