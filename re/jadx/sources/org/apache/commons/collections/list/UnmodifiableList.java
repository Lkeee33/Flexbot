package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.Unmodifiable;
import org.apache.commons.collections.iterators.UnmodifiableIterator;
import org.apache.commons.collections.iterators.UnmodifiableListIterator;

/* JADX INFO: loaded from: classes20.dex */
public final class UnmodifiableList extends AbstractSerializableListDecorator implements Unmodifiable {
    private static final long serialVersionUID = 6595182819922443652L;

    public static List decorate(List list) {
        return list instanceof Unmodifiable ? list : new UnmodifiableList(list);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return UnmodifiableIterator.decorate(this.collection.iterator());
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final ListIterator listIterator() {
        return UnmodifiableListIterator.decorate(((List) this.collection).listIterator());
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final ListIterator listIterator(int i2) {
        return UnmodifiableListIterator.decorate(((List) this.collection).listIterator(i2));
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final List subList(int i2, int i3) {
        return new UnmodifiableList(((List) this.collection).subList(i2, i3));
    }
}
