package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.collection.AbstractCollectionDecorator;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractListDecorator extends AbstractCollectionDecorator implements List {
    @Override // java.util.List
    public void add(int i2, Object obj) {
        ((List) this.collection).add(i2, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i2, Collection collection) {
        return ((List) this.collection).addAll(i2, collection);
    }

    @Override // java.util.List
    public Object get(int i2) {
        return ((List) this.collection).get(i2);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return ((List) this.collection).indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return ((List) this.collection).lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return ((List) this.collection).listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator(int i2) {
        return ((List) this.collection).listIterator(i2);
    }

    @Override // java.util.List
    public Object remove(int i2) {
        return ((List) this.collection).remove(i2);
    }

    @Override // java.util.List
    public Object set(int i2, Object obj) {
        return ((List) this.collection).set(i2, obj);
    }

    @Override // java.util.List
    public List subList(int i2, int i3) {
        return ((List) this.collection).subList(i2, i3);
    }
}
