package com.tyler.gson.optional;

import com.google.common.base.Optional;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public abstract class OptionalTypeAdapter<E, T> extends TypeAdapter<E> {
    public final TypeAdapter<T> elementAdapter;

    public OptionalTypeAdapter(TypeAdapter<T> typeAdapter) {
        this.elementAdapter = typeAdapter;
    }

    public abstract Optional emptyOptional$1();

    public abstract T getValue(E e2);

    public abstract boolean isPresent(E e2);

    public abstract Optional presentOptional(Object obj);

    @Override // com.google.gson.TypeAdapter
    public final E read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return (E) presentOptional(this.elementAdapter.read(jsonReader));
        }
        jsonReader.nextNull();
        return (E) emptyOptional$1();
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, E e2) throws IOException {
        if (e2 == null || !isPresent(e2)) {
            jsonWriter.nullValue();
        } else {
            this.elementAdapter.write(jsonWriter, getValue(e2));
        }
    }
}
