package net.minidev.json.writer;

/* JADX INFO: loaded from: classes20.dex */
public class FakeMapper extends JsonReaderI<Object> {
    public static JsonReaderI<Object> DEFAULT = new FakeMapper();

    private FakeMapper() {
        super(null);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void addValue(Object obj, Object obj2) {
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createArray() {
        return null;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createObject() {
        return null;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void setValue(Object obj, Object obj2, String str) {
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startArray(String str) {
        return this;
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final JsonReaderI<?> startObject(String str) {
        return this;
    }
}
