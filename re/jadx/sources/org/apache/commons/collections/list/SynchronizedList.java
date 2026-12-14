package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.collection.SynchronizedCollection;

/* JADX INFO: loaded from: classes20.dex */
public final class SynchronizedList extends SynchronizedCollection implements List {
    private static final long serialVersionUID = -1403835447328619437L;

    public static List decorate(List list) {
        return new SynchronizedList(list);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        synchronized (this.lock) {
            ((List) this.collection).add(i2, obj);
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        boolean zAddAll;
        synchronized (this.lock) {
            zAddAll = ((List) this.collection).addAll(i2, collection);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object obj;
        synchronized (this.lock) {
            obj = ((List) this.collection).get(i2);
        }
        return obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iIndexOf;
        synchronized (this.lock) {
            iIndexOf = ((List) this.collection).indexOf(obj);
        }
        return iIndexOf;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int iLastIndexOf;
        synchronized (this.lock) {
            iLastIndexOf = ((List) this.collection).lastIndexOf(obj);
        }
        return iLastIndexOf;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return ((List) this.collection).listIterator();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return ((List) this.collection).listIterator(i2);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        Object objRemove;
        synchronized (this.lock) {
            objRemove = ((List) this.collection).remove(i2);
        }
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        Object obj2;
        synchronized (this.lock) {
            obj2 = ((List) this.collection).set(i2, obj);
        }
        return obj2;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        SynchronizedList synchronizedList;
        synchronized (this.lock) {
            synchronizedList = new SynchronizedList(((List) this.collection).subList(i2, i3), this.lock);
        }
        return synchronizedList;
    }
}
