package org.apache.commons.collections.map;

import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.functors.FactoryTransformer;

/* JADX INFO: loaded from: classes20.dex */
public class LazyMap extends AbstractMapDecorator implements Serializable {
    private static final long serialVersionUID = 7990956402564206740L;
    public final Transformer factory;

    public LazyMap(Map map, Factory factory) {
        super(map);
        if (factory == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = FactoryTransformer.getInstance(factory);
    }

    public LazyMap(Map map, Transformer transformer) {
        super(map);
        if (transformer == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = transformer;
    }

    public static Map decorate(Map map, Factory factory) {
        return new LazyMap(map, factory);
    }

    public static Map decorate(Map map, Transformer transformer) {
        return new LazyMap(map, transformer);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object get(Object obj) {
        Map map = this.map;
        if (map.containsKey(obj)) {
            return map.get(obj);
        }
        Object objTransform = this.factory.transform(obj);
        map.put(obj, objTransform);
        return objTransform;
    }
}
