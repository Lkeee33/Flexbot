package net.minidev.json.reader;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.json.JSONAware;
import net.minidev.json.JSONAwareEx;
import net.minidev.json.JSONStreamAware;
import net.minidev.json.JSONStreamAwareEx;
import net.minidev.json.JSONStyle;
import net.minidev.json.JSONValue;

/* JADX INFO: loaded from: classes20.dex */
public class JsonWriter {
    public final ConcurrentHashMap<Class<?>, JsonWriterI<?>> data = new ConcurrentHashMap<>();
    public final LinkedList<WriterByInterface> writerInterfaces = new LinkedList<>();
    public static final JsonWriterI<JSONStreamAwareEx> JSONStreamAwareWriter = new JsonWriterI<JSONStreamAwareEx>() { // from class: net.minidev.json.reader.JsonWriter.1
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            ((JSONStreamAwareEx) obj).writeJSONString(appendable);
        }
    };
    public static final JsonWriterI<JSONStreamAwareEx> JSONStreamAwareExWriter = new JsonWriterI<JSONStreamAwareEx>() { // from class: net.minidev.json.reader.JsonWriter.2
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            ((JSONStreamAwareEx) obj).writeJSONString(appendable, jSONStyle);
        }
    };
    public static final JsonWriterI<JSONAwareEx> JSONJSONAwareExWriter = new JsonWriterI<JSONAwareEx>() { // from class: net.minidev.json.reader.JsonWriter.3
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            appendable.append(((JSONAwareEx) obj).toJSONString(jSONStyle));
        }
    };
    public static final JsonWriterI<JSONAware> JSONJSONAwareWriter = new JsonWriterI<JSONAware>() { // from class: net.minidev.json.reader.JsonWriter.4
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            appendable.append(((JSONAware) obj).toJSONString());
        }
    };
    public static final JsonWriterI<Iterable<? extends Object>> JSONIterableWriter = new JsonWriterI<Iterable<? extends Object>>() { // from class: net.minidev.json.reader.JsonWriter.5
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = true;
            for (Object obj2 : (Iterable) obj) {
                if (z2) {
                    z2 = false;
                } else {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                }
                if (obj2 == null) {
                    appendable.append("null");
                } else {
                    JSONValue.writeJSONString(obj2, appendable, jSONStyle);
                }
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    };
    public static final JsonWriterI<Enum<?>> EnumWriter = new JsonWriterI<Enum<?>>() { // from class: net.minidev.json.reader.JsonWriter.6
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.writeString(((Enum) obj).name(), appendable);
        }
    };
    public static final JsonWriterI<Map<String, ? extends Object>> JSONMapWriter = new JsonWriterI<Map<String, ? extends Object>>() { // from class: net.minidev.json.reader.JsonWriter.7
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            appendable.append(AbstractJsonLexerKt.BEGIN_OBJ);
            boolean z2 = true;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object value = entry.getValue();
                if (value != null || !jSONStyle._ignore_null) {
                    if (z2) {
                        z2 = false;
                    } else {
                        appendable.append(AbstractJsonLexerKt.COMMA);
                    }
                    JsonWriter.writeJSONKV(entry.getKey().toString(), value, appendable, jSONStyle);
                }
            }
            appendable.append(AbstractJsonLexerKt.END_OBJ);
        }
    };
    public static final JsonWriterI<Object> beansWriterASM = new BeansWriterASM();
    public static final JsonWriterI<Object> beansWriter = new BeansWriter();
    public static final JsonWriterI<Object> arrayWriter = new ArrayWriter();
    public static final JsonWriterI<Object> toStringWriter = new JsonWriterI<Object>() { // from class: net.minidev.json.reader.JsonWriter.8
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            appendable.append(obj.toString());
        }
    };

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$10, reason: invalid class name */
    public final class AnonymousClass10 implements JsonWriterI<Double> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            Double d2 = (Double) obj;
            if (d2.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(d2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$11, reason: invalid class name */
    public final class AnonymousClass11 implements JsonWriterI<Date> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            appendable.append('\"');
            JSONValue.escape(((Date) obj).toString(), appendable, jSONStyle);
            appendable.append('\"');
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$12, reason: invalid class name */
    public final class AnonymousClass12 implements JsonWriterI<Float> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            Float f2 = (Float) obj;
            if (f2.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(f2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$13, reason: invalid class name */
    public final class AnonymousClass13 implements JsonWriterI<int[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (int i2 : (int[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Integer.toString(i2));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$14, reason: invalid class name */
    public final class AnonymousClass14 implements JsonWriterI<short[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (short s2 : (short[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Short.toString(s2));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$15, reason: invalid class name */
    public final class AnonymousClass15 implements JsonWriterI<long[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (long j2 : (long[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Long.toString(j2));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$16, reason: invalid class name */
    public final class AnonymousClass16 implements JsonWriterI<float[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (float f2 : (float[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Float.toString(f2));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$17, reason: invalid class name */
    public final class AnonymousClass17 implements JsonWriterI<double[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (double d2 : (double[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Double.toString(d2));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$18, reason: invalid class name */
    public final class AnonymousClass18 implements JsonWriterI<boolean[]> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.getClass();
            JSONStyle.arrayStart(appendable);
            boolean z2 = false;
            for (boolean z3 : (boolean[]) obj) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                appendable.append(Boolean.toString(z3));
            }
            appendable.append(AbstractJsonLexerKt.END_LIST);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.JsonWriter$9, reason: invalid class name */
    public final class AnonymousClass9 implements JsonWriterI<String> {
        @Override // net.minidev.json.reader.JsonWriterI
        public final void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
            jSONStyle.writeString((String) obj, appendable);
        }
    }

    public static class WriterByInterface {
        public Class<?> _interface;
        public JsonWriterI<?> _writer;

        public WriterByInterface() {
            throw null;
        }
    }

    public JsonWriter() {
        registerWriter(new AnonymousClass9(), String.class);
        registerWriter(new AnonymousClass10(), Double.class);
        registerWriter(new AnonymousClass11(), Date.class);
        registerWriter(new AnonymousClass12(), Float.class);
        JsonWriterI<?> jsonWriterI = toStringWriter;
        registerWriter(jsonWriterI, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        registerWriter(jsonWriterI, Boolean.class);
        registerWriter(new AnonymousClass13(), int[].class);
        registerWriter(new AnonymousClass14(), short[].class);
        registerWriter(new AnonymousClass15(), long[].class);
        registerWriter(new AnonymousClass16(), float[].class);
        registerWriter(new AnonymousClass17(), double[].class);
        registerWriter(new AnonymousClass18(), boolean[].class);
        registerWriterInterface(JSONStreamAwareEx.class, JSONStreamAwareExWriter);
        registerWriterInterface(JSONStreamAware.class, JSONStreamAwareWriter);
        registerWriterInterface(JSONAwareEx.class, JSONJSONAwareExWriter);
        registerWriterInterface(JSONAware.class, JSONJSONAwareWriter);
        registerWriterInterface(Map.class, JSONMapWriter);
        registerWriterInterface(Iterable.class, JSONIterableWriter);
        registerWriterInterface(Enum.class, EnumWriter);
        registerWriterInterface(Number.class, jsonWriterI);
    }

    public static void writeJSONKV(String str, Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (jSONStyle.mpKey.mustBeProtect(str)) {
            appendable.append('\"');
            JSONValue.escape(str, appendable, jSONStyle);
            appendable.append('\"');
        } else {
            appendable.append(str);
        }
        jSONStyle.getClass();
        appendable.append(AbstractJsonLexerKt.COLON);
        if (obj instanceof String) {
            jSONStyle.writeString((String) obj, appendable);
        } else {
            JSONValue.writeJSONString(obj, appendable, jSONStyle);
        }
    }

    public final <T> void registerWriter(JsonWriterI<T> jsonWriterI, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            this.data.put(cls, jsonWriterI);
        }
    }

    public final void registerWriterInterface(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        WriterByInterface writerByInterface = new WriterByInterface();
        writerByInterface._interface = cls;
        writerByInterface._writer = jsonWriterI;
        this.writerInterfaces.addLast(writerByInterface);
    }
}
