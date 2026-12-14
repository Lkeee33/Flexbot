package com.squareup.moshi;

import a.G$$ExternalSyntheticOutline0;
import com.squareup.moshi.internal.NonNullJsonAdapter;
import com.squareup.moshi.internal.NullSafeJsonAdapter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes19.dex */
public abstract class JsonAdapter<T> {

    public interface Factory {
        JsonAdapter<?> create(Type type, Set<? extends Annotation> set, Moshi moshi);
    }

    public final JsonAdapter<T> failOnUnknown() {
        return new JsonAdapter<T>() { // from class: com.squareup.moshi.JsonAdapter.3
            @Override // com.squareup.moshi.JsonAdapter
            public final T fromJson(JsonReader jsonReader) throws IOException {
                boolean z2 = jsonReader.failOnUnknown;
                jsonReader.failOnUnknown = true;
                try {
                    return (T) JsonAdapter.this.fromJson(jsonReader);
                } finally {
                    jsonReader.failOnUnknown = z2;
                }
            }

            @Override // com.squareup.moshi.JsonAdapter
            public final boolean isLenient() {
                return JsonAdapter.this.isLenient();
            }

            @Override // com.squareup.moshi.JsonAdapter
            public final void toJson(JsonWriter jsonWriter, T t2) throws IOException {
                JsonAdapter.this.toJson(jsonWriter, t2);
            }

            public final String toString() {
                return JsonAdapter.this + ".failOnUnknown()";
            }
        };
    }

    public abstract T fromJson(JsonReader jsonReader) throws IOException;

    public final T fromJson(String str) throws IOException {
        Buffer buffer = new Buffer();
        buffer.m23049writeUtf8(str);
        JsonReader jsonReaderOf = JsonReader.of(buffer);
        T tFromJson = fromJson(jsonReaderOf);
        if (isLenient() || jsonReaderOf.peek() == JsonReader.Token.END_DOCUMENT) {
            return tFromJson;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    public final T fromJson(BufferedSource bufferedSource) throws IOException {
        return fromJson(JsonReader.of(bufferedSource));
    }

    public final T fromJsonValue(Object obj) {
        JsonValueReader jsonValueReader = new JsonValueReader();
        int[] iArr = jsonValueReader.scopes;
        int i2 = jsonValueReader.stackSize;
        iArr[i2] = 7;
        Object[] objArr = new Object[32];
        jsonValueReader.stack = objArr;
        jsonValueReader.stackSize = i2 + 1;
        objArr[i2] = obj;
        try {
            return fromJson(jsonValueReader);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public JsonAdapter<T> indent(final String str) {
        if (str != null) {
            return new JsonAdapter<T>() { // from class: com.squareup.moshi.JsonAdapter.4
                @Override // com.squareup.moshi.JsonAdapter
                public final T fromJson(JsonReader jsonReader) throws IOException {
                    return (T) JsonAdapter.this.fromJson(jsonReader);
                }

                @Override // com.squareup.moshi.JsonAdapter
                public final boolean isLenient() {
                    return JsonAdapter.this.isLenient();
                }

                @Override // com.squareup.moshi.JsonAdapter
                public final void toJson(JsonWriter jsonWriter, T t2) throws IOException {
                    String str2 = jsonWriter.indent;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jsonWriter.setIndent(str);
                    try {
                        JsonAdapter.this.toJson(jsonWriter, t2);
                    } finally {
                        jsonWriter.setIndent(str2);
                    }
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(JsonAdapter.this);
                    sb.append(".indent(\"");
                    return G$$ExternalSyntheticOutline0.m(sb, str, "\")");
                }
            };
        }
        throw new NullPointerException("indent == null");
    }

    public boolean isLenient() {
        return this instanceof AnonymousClass2;
    }

    public final JsonAdapter<T> lenient() {
        return new JsonAdapter<T>() { // from class: com.squareup.moshi.JsonAdapter.2
            @Override // com.squareup.moshi.JsonAdapter
            public final T fromJson(JsonReader jsonReader) throws IOException {
                boolean z2 = jsonReader.lenient;
                jsonReader.lenient = true;
                try {
                    return (T) JsonAdapter.this.fromJson(jsonReader);
                } finally {
                    jsonReader.lenient = z2;
                }
            }

            @Override // com.squareup.moshi.JsonAdapter
            public final void toJson(JsonWriter jsonWriter, T t2) throws IOException {
                boolean z2 = jsonWriter.lenient;
                jsonWriter.lenient = true;
                try {
                    JsonAdapter.this.toJson(jsonWriter, t2);
                } finally {
                    jsonWriter.lenient = z2;
                }
            }

            public final String toString() {
                return JsonAdapter.this + ".lenient()";
            }
        };
    }

    public final JsonAdapter<T> nonNull() {
        return this instanceof NonNullJsonAdapter ? this : new NonNullJsonAdapter(this);
    }

    public final JsonAdapter<T> nullSafe() {
        return this instanceof NullSafeJsonAdapter ? this : new NullSafeJsonAdapter(this);
    }

    public final JsonAdapter<T> serializeNulls() {
        return new JsonAdapter<T>() { // from class: com.squareup.moshi.JsonAdapter.1
            @Override // com.squareup.moshi.JsonAdapter
            public final T fromJson(JsonReader jsonReader) throws IOException {
                return (T) JsonAdapter.this.fromJson(jsonReader);
            }

            @Override // com.squareup.moshi.JsonAdapter
            public final boolean isLenient() {
                return JsonAdapter.this.isLenient();
            }

            @Override // com.squareup.moshi.JsonAdapter
            public final void toJson(JsonWriter jsonWriter, T t2) throws IOException {
                boolean z2 = jsonWriter.serializeNulls;
                jsonWriter.serializeNulls = true;
                try {
                    JsonAdapter.this.toJson(jsonWriter, t2);
                } finally {
                    jsonWriter.serializeNulls = z2;
                }
            }

            public final String toString() {
                return JsonAdapter.this + ".serializeNulls()";
            }
        };
    }

    public final String toJson(T t2) {
        Buffer buffer = new Buffer();
        try {
            toJson(buffer, t2);
            return buffer.readUtf8();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public abstract void toJson(JsonWriter jsonWriter, T t2) throws IOException;

    public final void toJson(BufferedSink bufferedSink, T t2) throws IOException {
        toJson(JsonWriter.of(bufferedSink), t2);
    }

    public final Object toJsonValue(T t2) {
        JsonValueWriter jsonValueWriter = new JsonValueWriter();
        try {
            toJson(jsonValueWriter, t2);
            int i2 = jsonValueWriter.stackSize;
            if (i2 > 1 || (i2 == 1 && jsonValueWriter.scopes[i2 - 1] != 7)) {
                throw new IllegalStateException("Incomplete document");
            }
            return jsonValueWriter.stack[0];
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
