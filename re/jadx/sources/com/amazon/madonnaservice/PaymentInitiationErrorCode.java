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
public enum PaymentInitiationErrorCode {
    EXPIRED_URL_TOKEN("EXPIRED_URL_TOKEN"),
    INVALID_REQUEST("INVALID_REQUEST"),
    PAYMENT_ALREADY_COMPLETE("PAYMENT_ALREADY_COMPLETE"),
    INVALID_PAYMENT_METHOD("INVALID_PAYMENT_METHOD"),
    INVALID_URL_TOKEN("INVALID_URL_TOKEN"),
    NO_ERROR("NO_ERROR");

    private final String strValue;

    public static class Adapter extends TypeAdapter<PaymentInitiationErrorCode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public PaymentInitiationErrorCode read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return PaymentInitiationErrorCode.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, PaymentInitiationErrorCode paymentInitiationErrorCode) throws IOException {
            if (paymentInitiationErrorCode == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(paymentInitiationErrorCode.strValue);
            }
        }
    }

    PaymentInitiationErrorCode(String str) {
        this.strValue = str;
    }

    public static PaymentInitiationErrorCode forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        switch (str) {
            case "NO_ERROR":
                return NO_ERROR;
            case "INVALID_PAYMENT_METHOD":
                return INVALID_PAYMENT_METHOD;
            case "INVALID_REQUEST":
                return INVALID_REQUEST;
            case "PAYMENT_ALREADY_COMPLETE":
                return PAYMENT_ALREADY_COMPLETE;
            case "EXPIRED_URL_TOKEN":
                return EXPIRED_URL_TOKEN;
            case "INVALID_URL_TOKEN":
                return INVALID_URL_TOKEN;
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
