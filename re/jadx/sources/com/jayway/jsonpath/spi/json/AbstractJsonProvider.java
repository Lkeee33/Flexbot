package com.jayway.jsonpath.spi.json;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.jayway.jsonpath.JsonPathException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes16.dex */
public abstract class AbstractJsonProvider implements JsonProvider {
    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public Object getArrayIndex(Object obj, int i2) {
        return ((List) obj).get(i2);
    }

    @Deprecated
    public final Object getArrayIndex(Object obj, int i2, boolean z2) {
        return getArrayIndex(obj, i2);
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public Object getMapValue(Object obj, String str) {
        Map map = (Map) obj;
        return !map.containsKey(str) ? JsonProvider.UNDEFINED : map.get(str);
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public Collection<String> getPropertyKeys(Object obj) {
        if (isArray(obj)) {
            throw new UnsupportedOperationException();
        }
        return ((Map) obj).keySet();
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public boolean isArray(Object obj) {
        return obj instanceof List;
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public boolean isMap(Object obj) {
        return obj instanceof Map;
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public int length(Object obj) {
        if (isArray(obj)) {
            return ((List) obj).size();
        }
        if (isMap(obj)) {
            return getPropertyKeys(obj).size();
        }
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        throw new JsonPathException("length operation cannot be applied to ".concat(obj != null ? obj.getClass().getName() : "null"));
    }

    public void removeProperty(Object obj, Object obj2) {
        if (isMap(obj)) {
            ((Map) obj).remove(obj2.toString());
        } else {
            ((List) obj).remove(obj2 instanceof Integer ? ((Integer) obj2).intValue() : Integer.parseInt(obj2.toString()));
        }
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public void setArrayIndex(Object obj, int i2, Object obj2) {
        if (!isArray(obj)) {
            throw new UnsupportedOperationException();
        }
        List list = (List) obj;
        if (i2 == list.size()) {
            list.add(obj2);
        } else {
            list.set(i2, obj2);
        }
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public void setProperty(Object obj, Object obj2, Object obj3) {
        if (!isMap(obj)) {
            throw new JsonPathException(PendingValue$$ExternalSyntheticOutline0.m(obj, "setProperty operation cannot be used with ") != null ? obj.getClass().getName() : "null");
        }
        ((Map) obj).put(obj2.toString(), obj3);
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public Iterable<?> toIterable(Object obj) {
        if (isArray(obj)) {
            return (Iterable) obj;
        }
        throw new JsonPathException(PendingValue$$ExternalSyntheticOutline0.m(obj, "Cannot iterate over ") != null ? obj.getClass().getName() : "null");
    }

    @Override // com.jayway.jsonpath.spi.json.JsonProvider
    public Object unwrap(Object obj) {
        return obj;
    }
}
