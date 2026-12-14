package com.amazon.rabbit.coral;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: classes26.dex */
public class CoralDateAdapter extends TypeAdapter<Date> {
    public static final CoralDateAdapter INSTANCE = new CoralDateAdapter();

    private CoralDateAdapter() {
    }

    @Override // com.google.gson.TypeAdapter
    public Date read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return new Date((long) (jsonReader.nextDouble() * 1000.0d));
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(date.getTime() / 1000.0d);
        }
    }
}
