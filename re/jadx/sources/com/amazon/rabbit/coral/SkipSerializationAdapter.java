package com.amazon.rabbit.coral;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes26.dex */
public class SkipSerializationAdapter<T> extends TypeAdapter<T> {
    private final TypeAdapter<T> mDelegate;

    private SkipSerializationAdapter(TypeAdapter<T> typeAdapter) {
        this.mDelegate = typeAdapter;
    }

    public static <U> SkipSerializationAdapter<U> wrap(TypeAdapter<U> typeAdapter) {
        return typeAdapter instanceof SkipSerializationAdapter ? (SkipSerializationAdapter) typeAdapter : new SkipSerializationAdapter<>(typeAdapter);
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        return this.mDelegate.read(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t2) throws IOException {
        jsonWriter.nullValue();
    }
}
