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
public enum ProcessPaymentSource {
    IOPN_MESSAGE("IOPN_MESSAGE"),
    THANKYOU_PAGE("THANKYOU_PAGE");

    private final String strValue;

    public static class Adapter extends TypeAdapter<ProcessPaymentSource> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ProcessPaymentSource read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return ProcessPaymentSource.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, ProcessPaymentSource processPaymentSource) throws IOException {
            if (processPaymentSource == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(processPaymentSource.strValue);
            }
        }
    }

    ProcessPaymentSource(String str) {
        this.strValue = str;
    }

    public static ProcessPaymentSource forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        if (str.equals("IOPN_MESSAGE")) {
            return IOPN_MESSAGE;
        }
        if (str.equals("THANKYOU_PAGE")) {
            return THANKYOU_PAGE;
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
