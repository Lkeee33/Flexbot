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
public enum ReferenceIdType {
    TRACKING_ID("TRACKING_ID"),
    POP_REFERENCE_ID("POP_REFERENCE_ID");

    private final String strValue;

    public static class Adapter extends TypeAdapter<ReferenceIdType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ReferenceIdType read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return ReferenceIdType.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, ReferenceIdType referenceIdType) throws IOException {
            if (referenceIdType == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(referenceIdType.strValue);
            }
        }
    }

    ReferenceIdType(String str) {
        this.strValue = str;
    }

    public static ReferenceIdType forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        if (str.equals("POP_REFERENCE_ID")) {
            return POP_REFERENCE_ID;
        }
        if (str.equals("TRACKING_ID")) {
            return TRACKING_ID;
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
