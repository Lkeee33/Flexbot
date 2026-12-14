package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.BoundedCollection;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;
import org.apache.commons.collections.iterators.UnmodifiableIterator;

/* JADX INFO: loaded from: classes20.dex */
public final class FixedSizeList extends AbstractSerializableListDecorator implements BoundedCollection {
    private static final long serialVersionUID = -2218010673611160319L;

    public static class FixedSizeListIterator extends AbstractListIteratorDecorator {
        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new UnsupportedOperationException("List is fixed size");
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("List is fixed size");
        }
    }

    public static List decorate(List list) {
        return new FixedSizeList(list);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object get(int i2) {
        return ((List) this.collection).get(i2);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final int indexOf(Object obj) {
        return ((List) this.collection).indexOf(obj);
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public final boolean isFull() {
        return true;
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return UnmodifiableIterator.decorate(this.collection.iterator());
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final int lastIndexOf(Object obj) {
        return ((List) this.collection).lastIndexOf(obj);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final ListIterator listIterator() {
        return new FixedSizeListIterator(((List) this.collection).listIterator(0));
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final ListIterator listIterator(int i2) {
        return new FixedSizeListIterator(((List) this.collection).listIterator(i2));
    }

    @Override // org.apache.commons.collections.BoundedCollection
    public final int maxSize() {
        return this.collection.size();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("List is fixed size");
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object set(int i2, Object obj) {
        return ((List) this.collection).set(i2, obj);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final List subList(int i2, int i3) {
        return new FixedSizeList(((List) this.collection).subList(i2, i3));
    }
}
