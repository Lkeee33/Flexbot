package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.Predicate;
import org.apache.commons.collections.collection.PredicatedCollection;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;

/* JADX INFO: loaded from: classes20.dex */
public final class PredicatedList extends PredicatedCollection implements List {
    private static final long serialVersionUID = -5722039223898659102L;

    public class PredicatedListIterator extends AbstractListIteratorDecorator {
        public final /* synthetic */ PredicatedList this$0;

        public PredicatedListIterator(PredicatedList predicatedList, ListIterator listIterator) {
            super(listIterator);
            this.this$0 = predicatedList;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            this.this$0.validate(obj);
            this.iterator.add(obj);
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public final void set(Object obj) {
            this.this$0.validate(obj);
            this.iterator.set(obj);
        }
    }

    public static List decorate(List list, Predicate predicate) {
        return new PredicatedList(list, predicate);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        validate(obj);
        ((List) this.collection).add(i2, obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
        return ((List) this.collection).addAll(i2, collection);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return ((List) this.collection).get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return ((List) this.collection).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return ((List) this.collection).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new PredicatedListIterator(this, ((List) this.collection).listIterator(i2));
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        return ((List) this.collection).remove(i2);
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        validate(obj);
        return ((List) this.collection).set(i2, obj);
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new PredicatedList(((List) this.collection).subList(i2, i3), this.predicate);
    }
}
