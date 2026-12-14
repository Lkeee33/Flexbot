package net.minidev.json.writer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import net.minidev.json.parser.ParseException;

/* JADX INFO: loaded from: classes20.dex */
public final class MapperRemapped<T> extends JsonReaderI<T> {
    public JsonReaderI<T> parent;
    public HashMap rename;

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createObject() {
        return this.parent.createObject();
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Type getType(String str) {
        return this.parent.getType(rename(str));
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object getValue(Object obj, String str) {
        return this.parent.getValue(obj, rename(str));
    }

    public final String rename(String str) {
        String str2 = (String) this.rename.get(str);
        return str2 != null ? str2 : str;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void setValue(Object obj, Object obj2, String str) throws ParseException, IOException {
        this.parent.setValue(obj, obj2, rename(str));
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startArray(String str) throws ParseException, IOException {
        return this.parent.startArray(rename(str));
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startObject(String str) throws ParseException, IOException {
        return this.parent.startObject(rename(str));
    }
}
