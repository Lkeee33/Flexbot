package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.map.MultiValueMap;

/* JADX INFO: loaded from: classes20.dex */
public final class LazyList extends AbstractSerializableListDecorator {
    private static final long serialVersionUID = -1708388017160694542L;
    public final Factory factory;

    public LazyList(List list, Factory factory) {
        super(list);
        if (factory == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = factory;
    }

    public static List decorate(List list, Factory factory) {
        return new LazyList(list, factory);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final Object get(int i2) {
        Collection collection = this.collection;
        int size = ((List) collection).size();
        Factory factory = this.factory;
        if (i2 < size) {
            Object obj = ((List) collection).get(i2);
            if (obj != null) {
                return obj;
            }
            Object objCreate = ((MultiValueMap.ReflectionFactory) factory).create();
            ((List) collection).set(i2, objCreate);
            return objCreate;
        }
        while (size < i2) {
            ((List) collection).add(null);
            size++;
        }
        Object objCreate2 = ((MultiValueMap.ReflectionFactory) factory).create();
        ((List) collection).add(objCreate2);
        return objCreate2;
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public final List subList(int i2, int i3) {
        return new LazyList(((List) this.collection).subList(i2, i3), this.factory);
    }
}
