package org.apache.commons.collections.map;

import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections.Transformer;

/* JADX INFO: loaded from: classes20.dex */
public class TransformedMap extends AbstractInputCheckedMapDecorator implements Serializable {
    private static final long serialVersionUID = 7023152376788900464L;
    public final Transformer keyTransformer;
    public final Transformer valueTransformer;

    public TransformedMap(Map map, Transformer transformer, Transformer transformer2) {
        super(map);
        this.keyTransformer = transformer;
        this.valueTransformer = transformer2;
    }

    public static Map decorate(Map map, Transformer transformer, Transformer transformer2) {
        return new TransformedMap(map, transformer, transformer2);
    }

    public static Map decorateTransform(Map map, Transformer transformer, Transformer transformer2) {
        TransformedMap transformedMap = new TransformedMap(map, transformer, transformer2);
        if (map.size() > 0) {
            Map mapTransformMap = transformedMap.transformMap(map);
            transformedMap.clear();
            map.putAll(mapTransformMap);
        }
        return transformedMap;
    }

    @Override // org.apache.commons.collections.map.AbstractInputCheckedMapDecorator
    public final Object checkSetValue(Object obj) {
        return this.valueTransformer.transform(obj);
    }

    @Override // org.apache.commons.collections.map.AbstractInputCheckedMapDecorator
    public final boolean isSetValueChecking() {
        return this.valueTransformer != null;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Transformer transformer = this.keyTransformer;
        if (transformer != null) {
            obj = transformer.transform(obj);
        }
        Transformer transformer2 = this.valueTransformer;
        if (transformer2 != null) {
            obj2 = transformer2.transform(obj2);
        }
        return this.map.put(obj, obj2);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void putAll(Map map) {
        this.map.putAll(transformMap(map));
    }

    public final Map transformMap(Map map) {
        if (map.isEmpty()) {
            return map;
        }
        LinkedMap linkedMap = new LinkedMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Transformer transformer = this.keyTransformer;
            if (transformer != null) {
                key = transformer.transform(key);
            }
            Object value = entry.getValue();
            Transformer transformer2 = this.valueTransformer;
            if (transformer2 != null) {
                value = transformer2.transform(value);
            }
            linkedMap.put(key, value);
        }
        return linkedMap;
    }
}
