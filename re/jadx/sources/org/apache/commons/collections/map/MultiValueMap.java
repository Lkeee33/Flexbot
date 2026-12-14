package org.apache.commons.collections.map;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.MultiMap;
import org.apache.commons.collections.iterators.IteratorChain;

/* JADX INFO: loaded from: classes20.dex */
public class MultiValueMap extends AbstractMapDecorator implements MultiMap {
    static /* synthetic */ Class class$java$util$ArrayList;
    public final Factory collectionFactory;
    public transient Values values;

    public static class ReflectionFactory implements Factory {
        public final Class clazz;

        public ReflectionFactory(Class cls) {
            this.clazz = cls;
        }

        public final Object create() {
            Class cls = this.clazz;
            try {
                return cls.newInstance();
            } catch (Exception e2) {
                StringBuffer stringBuffer = new StringBuffer("Cannot instantiate class: ");
                stringBuffer.append(cls);
                throw new FunctorException(stringBuffer.toString(), e2);
            }
        }
    }

    public class Values extends AbstractCollection {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            MultiValueMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            IteratorChain iteratorChain = new IteratorChain();
            MultiValueMap multiValueMap = MultiValueMap.this;
            Iterator it = multiValueMap.keySet().iterator();
            while (it.hasNext()) {
                ValuesIterator valuesIterator = multiValueMap.new ValuesIterator(it.next());
                if (iteratorChain.isLocked) {
                    throw new UnsupportedOperationException("IteratorChain cannot be changed after the first use of a method from the Iterator interface");
                }
                iteratorChain.iteratorChain.add(valuesIterator);
            }
            return iteratorChain;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            Iterator it = MultiValueMap.this.map.values().iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((Collection) it.next()).size();
            }
            return size;
        }
    }

    public class ValuesIterator implements Iterator {
        public final Iterator iterator;
        public final Object key;
        public final Collection values;

        public ValuesIterator(Object obj) {
            this.key = obj;
            Collection collection = (Collection) MultiValueMap.this.map.get(obj);
            this.values = collection;
            this.iterator = collection.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return this.iterator.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.iterator.remove();
            if (this.values.isEmpty()) {
                MultiValueMap.this.remove(this.key);
            }
        }
    }

    public MultiValueMap() {
        HashMap map = new HashMap();
        Class clsClass$ = class$java$util$ArrayList;
        if (clsClass$ == null) {
            clsClass$ = class$("java.util.ArrayList");
            class$java$util$ArrayList = clsClass$;
        }
        this(map, new ReflectionFactory(clsClass$));
    }

    public MultiValueMap(Map map, Factory factory) {
        super(map);
        if (factory == null) {
            throw new IllegalArgumentException("The factory must not be null");
        }
        this.collectionFactory = factory;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    public static MultiValueMap decorate(Map map) {
        Class clsClass$ = class$java$util$ArrayList;
        if (clsClass$ == null) {
            clsClass$ = class$("java.util.ArrayList");
            class$java$util$ArrayList = clsClass$;
        }
        return new MultiValueMap(map, new ReflectionFactory(clsClass$));
    }

    public static MultiValueMap decorate(Map map, Class cls) {
        return new MultiValueMap(map, new ReflectionFactory(cls));
    }

    public static MultiValueMap decorate(Map map, Factory factory) {
        return new MultiValueMap(map, factory);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void clear() {
        this.map.clear();
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final boolean containsValue(Object obj) {
        Set setEntrySet = this.map.entrySet();
        if (setEntrySet == null) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (((Collection) ((Map.Entry) it.next()).getValue()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object put(Object obj, Object obj2) {
        boolean zAdd;
        Map map = this.map;
        Collection collection = (Collection) map.get(obj);
        if (collection == null) {
            Collection collection2 = (Collection) ((ReflectionFactory) this.collectionFactory).create();
            zAdd = collection2.add(obj2);
            if (collection2.size() > 0) {
                map.put(obj, collection2);
                zAdd = false;
            }
        } else {
            zAdd = collection.add(obj2);
        }
        if (zAdd) {
            return obj2;
        }
        return null;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void putAll(Map map) {
        if (!(map instanceof MultiMap)) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Collection collection = (Collection) entry2.getValue();
            Object key = entry2.getKey();
            if (collection != null && collection.size() != 0) {
                Map map2 = this.map;
                Collection collection2 = (Collection) map2.get(key);
                if (collection2 == null) {
                    collection.size();
                    Collection collection3 = (Collection) ((ReflectionFactory) this.collectionFactory).create();
                    collection3.addAll(collection);
                    if (collection3.size() > 0) {
                        map2.put(key, collection3);
                    }
                } else {
                    collection2.addAll(collection);
                }
            }
        }
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Collection values() {
        Values values = this.values;
        if (values != null) {
            return values;
        }
        Values values2 = new Values();
        this.values = values2;
        return values2;
    }
}
