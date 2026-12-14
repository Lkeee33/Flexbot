package com.apollographql.apollo3.api;

import com.apollographql.apollo3.api.json.JsonReader;
import com.apollographql.apollo3.api.json.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: Adapter.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface Adapter<T> {
    T fromJson(JsonReader jsonReader, CustomScalarAdapters customScalarAdapters) throws IOException;

    void toJson(JsonWriter jsonWriter, CustomScalarAdapters customScalarAdapters, T t2) throws IOException;
}
