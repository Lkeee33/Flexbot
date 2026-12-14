package net.minidev.json.writer;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes20.dex */
public final class DefaultMapperCollection<T> extends JsonReaderI<T> {
    public final Class<T> clz;

    public DefaultMapperCollection(JsonReader jsonReader, Class<T> cls) {
        super(jsonReader);
        this.clz = cls;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void addValue(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createArray() {
        try {
            return this.clz.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createObject() {
        try {
            return this.clz.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void setValue(Object obj, Object obj2, String str) {
        ((Map) obj).put(str, obj2);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<T> startArray(String str) {
        return this;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<T> startObject(String str) {
        return this;
    }
}
