package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.collection.TransformedCollection;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;

/* JADX INFO: loaded from: classes20.dex */
public final class TransformedList extends TransformedCollection implements List {
    private static final long serialVersionUID = 1077193035000013141L;

    public class TransformedListIterator extends AbstractListIteratorDecorator {
        public final /* synthetic */ TransformedList this$0;

        public TransformedListIterator(TransformedList transformedList, ListIterator listIterator) {
            super(listIterator);
            this.this$0 = transformedList;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            this.iterator.add(TransformedList.access$001(this.this$0, obj));
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public final void set(Object obj) {
            this.iterator.set(TransformedList.access$101(this.this$0, obj));
        }
    }

    public static Object access$001(TransformedList transformedList, Object obj) {
        return transformedList.transformer.transform(obj);
    }

    public static Object access$101(TransformedList transformedList, Object obj) {
        return transformedList.transformer.transform(obj);
    }

    public static List decorate(List list, Transformer transformer) {
        return new TransformedList(list, transformer);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        ((List) this.collection).add(i2, this.transformer.transform(obj));
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return ((List) this.collection).addAll(i2, transform(collection));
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
        return new TransformedListIterator(this, ((List) this.collection).listIterator(i2));
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        return ((List) this.collection).remove(i2);
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        return ((List) this.collection).set(i2, this.transformer.transform(obj));
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new TransformedList(((List) this.collection).subList(i2, i3), this.transformer);
    }
}
