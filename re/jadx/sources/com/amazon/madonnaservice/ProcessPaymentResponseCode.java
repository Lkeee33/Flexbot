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
public enum ProcessPaymentResponseCode {
    INVALID_PARAMS("INVALID_PARAMS"),
    INVALID_REQUEST("INVALID_REQUEST"),
    AMOUNT_MISMATCH("AMOUNT_MISMATCH"),
    NO_ERROR("NO_ERROR"),
    SIGNATURE_VERIFICATION_FAILED("SIGNATURE_VERIFICATION_FAILED");

    private final String strValue;

    public static class Adapter extends TypeAdapter<ProcessPaymentResponseCode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ProcessPaymentResponseCode read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return ProcessPaymentResponseCode.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, ProcessPaymentResponseCode processPaymentResponseCode) throws IOException {
            if (processPaymentResponseCode == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(processPaymentResponseCode.strValue);
            }
        }
    }

    ProcessPaymentResponseCode(String str) {
        this.strValue = str;
    }

    public static ProcessPaymentResponseCode forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        switch (str) {
            case "NO_ERROR":
                return NO_ERROR;
            case "INVALID_REQUEST":
                return INVALID_REQUEST;
            case "INVALID_PARAMS":
                return INVALID_PARAMS;
            case "AMOUNT_MISMATCH":
                return AMOUNT_MISMATCH;
            case "SIGNATURE_VERIFICATION_FAILED":
                return SIGNATURE_VERIFICATION_FAILED;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }

    public String getValue() {
        return this.strValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.strValue;
    }
}
