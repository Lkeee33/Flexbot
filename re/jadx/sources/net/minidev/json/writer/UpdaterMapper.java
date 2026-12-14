package net.minidev.json.writer;

import java.io.IOException;
import java.lang.reflect.Type;
import net.minidev.json.parser.ParseException;

/* JADX INFO: loaded from: classes20.dex */
public final class UpdaterMapper<T> extends JsonReaderI<T> {
    public final JsonReaderI<?> mapper;
    public final T obj;

    public UpdaterMapper(JsonReader jsonReader, T t2) {
        super(jsonReader);
        if (t2 == null) {
            throw new NullPointerException("can not update null Object");
        }
        this.obj = t2;
        this.mapper = jsonReader.getMapper((Class) t2.getClass());
    }

    public UpdaterMapper(JsonReader jsonReader, T t2, Type type) {
        super(jsonReader);
        this.obj = t2;
        this.mapper = jsonReader.getMapper(type);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void addValue(Object obj, Object obj2) throws ParseException, IOException {
        this.mapper.addValue(obj, obj2);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final T convert(Object obj) {
        T t2 = this.obj;
        return t2 != null ? t2 : (T) this.mapper.convert(obj);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createArray() {
        T t2 = this.obj;
        return t2 != null ? t2 : this.mapper.createArray();
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createObject() {
        T t2 = this.obj;
        return t2 != null ? t2 : this.mapper.createObject();
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void setValue(Object obj, Object obj2, String str) throws ParseException, IOException {
        this.mapper.setValue(obj, obj2, str);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startArray(String str) throws ParseException, IOException {
        return this.mapper.startArray(str);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startObject(String str) throws ParseException, IOException {
        T t2 = this.obj;
        JsonReaderI<?> jsonReaderI = this.mapper;
        Object value = jsonReaderI.getValue(t2, str);
        return value == null ? jsonReaderI.startObject(str) : new UpdaterMapper(this.base, value, jsonReaderI.getType(str));
    }
}
