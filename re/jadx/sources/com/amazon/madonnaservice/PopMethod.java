package com.amazon.madonnaservice;

import com.google.common.base.Preconditions;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes25.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
public enum PopMethod {
    EZETAPPAYURL("EZETAPPAYURL"),
    PAYURL("PAYURL");

    private final String strValue;

    public static class Adapter extends TypeAdapter<PopMethod> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public PopMethod read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return PopMethod.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, PopMethod popMethod) throws IOException {
            if (popMethod == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(popMethod.strValue);
            }
        }
    }

    PopMethod(String str) {
        this.strValue = str;
    }

    public static PopMethod forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        if (str.equals("PAYURL")) {
            return PAYURL;
        }
        if (str.equals("EZETAPPAYURL")) {
            return EZETAPPAYURL;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(str));
    }

    public String getValue() {
        return this.strValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.strValue;
    }
}
