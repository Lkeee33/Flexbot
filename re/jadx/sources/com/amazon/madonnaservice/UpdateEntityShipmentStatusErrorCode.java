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
public enum UpdateEntityShipmentStatusErrorCode {
    INVALID_SHIPMENT_STATUS("INVALID_SHIPMENT_STATUS"),
    NO_ERROR("NO_ERROR"),
    INVALID_PAYMENT_STATUS_METHOD("INVALID_PAYMENT_STATUS_METHOD"),
    PAYMENT_OPTION_NOT_FOUND("PAYMENT_OPTION_NOT_FOUND");

    private final String strValue;

    public static class Adapter extends TypeAdapter<UpdateEntityShipmentStatusErrorCode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public UpdateEntityShipmentStatusErrorCode read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return UpdateEntityShipmentStatusErrorCode.forValue(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, UpdateEntityShipmentStatusErrorCode updateEntityShipmentStatusErrorCode) throws IOException {
            if (updateEntityShipmentStatusErrorCode == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(updateEntityShipmentStatusErrorCode.strValue);
            }
        }
    }

    UpdateEntityShipmentStatusErrorCode(String str) {
        this.strValue = str;
    }

    public static UpdateEntityShipmentStatusErrorCode forValue(String str) {
        Preconditions.checkNotNull(str, "strValue");
        str.getClass();
        switch (str) {
            case "INVALID_SHIPMENT_STATUS":
                return INVALID_SHIPMENT_STATUS;
            case "NO_ERROR":
                return NO_ERROR;
            case "INVALID_PAYMENT_STATUS_METHOD":
                return INVALID_PAYMENT_STATUS_METHOD;
            case "PAYMENT_OPTION_NOT_FOUND":
                return PAYMENT_OPTION_NOT_FOUND;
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
