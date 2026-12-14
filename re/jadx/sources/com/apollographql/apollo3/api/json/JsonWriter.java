package com.apollographql.apollo3.api.json;

import com.apollographql.apollo3.api.Upload;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: JsonWriter.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface JsonWriter extends Closeable {
    JsonWriter beginArray() throws IOException;

    JsonWriter beginObject() throws IOException;

    JsonWriter endArray() throws IOException;

    JsonWriter endObject() throws IOException;

    String getPath();

    JsonWriter name(String str) throws IOException;

    JsonWriter nullValue() throws IOException;

    JsonWriter value(double d2) throws IOException;

    JsonWriter value(int i2) throws IOException;

    JsonWriter value(long j2) throws IOException;

    JsonWriter value(Upload upload) throws IOException;

    JsonWriter value(JsonNumber jsonNumber) throws IOException;

    JsonWriter value(String str) throws IOException;

    JsonWriter value(boolean z2) throws IOException;
}
