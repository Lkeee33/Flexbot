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
public enum EntityIdType {
    SHIP_TRACK("SHIP_TRACK");

    private final String strValue;

    public static class Adapter extends TypeAdapter<EntityIdType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public EntityIdType read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return EntityIdType.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, EntityIdType entityIdType) throws IOException {
            if (entityIdType == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(entityIdType.strValue);
            }
        }
    }

    EntityIdType(String str) {
        this.strValue = str;
    }

    public static EntityIdType forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        if (str.equals("SHIP_TRACK")) {
            return SHIP_TRACK;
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
