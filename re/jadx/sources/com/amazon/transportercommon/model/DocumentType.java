package com.amazon.transportercommon.model;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentType.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\u0001\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0013\u0014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/amazon/transportercommon/model/DocumentType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "WORKERS_COMP_INSURANCE_POLICY", "VEHICLE_INSURANCE_POLICY", "PROVIDER_3P_INSURANCE", "DIGITAL_SIGNATURE_EXPIRY_DOCUMENT", "ALCOHOL_TRAINING_CERTIFICATE", "BUSINESS_AUTOMOTIVE_INSURANCE_POLICY", "RTW_EXPIRATION_DOCUMENT", "COMMERCIAL_GENERAL_LIABILITY_INSURANCE_POLICY", "CARGO_LEGAL_LIABILITY_INSURANCE_POLICY", "BLUECARD_TRAINING_DOCUMENT", "DRIVERS_LICENSE", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum DocumentType {
    WORKERS_COMP_INSURANCE_POLICY("WORKERS_COMP_INSURANCE_POLICY"),
    VEHICLE_INSURANCE_POLICY("VEHICLE_INSURANCE_POLICY"),
    PROVIDER_3P_INSURANCE("PROVIDER_3P_INSURANCE"),
    DIGITAL_SIGNATURE_EXPIRY_DOCUMENT("DIGITAL_SIGNATURE_EXPIRY_DOCUMENT"),
    ALCOHOL_TRAINING_CERTIFICATE("ALCOHOL_TRAINING_CERTIFICATE"),
    BUSINESS_AUTOMOTIVE_INSURANCE_POLICY("BUSINESS_AUTOMOTIVE_INSURANCE_POLICY"),
    RTW_EXPIRATION_DOCUMENT("RTW_EXPIRATION_DOCUMENT"),
    COMMERCIAL_GENERAL_LIABILITY_INSURANCE_POLICY("COMMERCIAL_GENERAL_LIABILITY_INSURANCE_POLICY"),
    CARGO_LEGAL_LIABILITY_INSURANCE_POLICY("CARGO_LEGAL_LIABILITY_INSURANCE_POLICY"),
    BLUECARD_TRAINING_DOCUMENT("BLUECARD_TRAINING_DOCUMENT"),
    DRIVERS_LICENSE("DRIVERS_LICENSE");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transportercommon/model/DocumentType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transportercommon/model/DocumentType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<DocumentType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public DocumentType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = DocumentType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, DocumentType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transportercommon/model/DocumentType$Companion;", "", "()V", "forValue", "Lcom/amazon/transportercommon/model/DocumentType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final DocumentType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1093267901:
                    if (strValue.equals("ALCOHOL_TRAINING_CERTIFICATE")) {
                        return DocumentType.ALCOHOL_TRAINING_CERTIFICATE;
                    }
                    break;
                case -440004533:
                    if (strValue.equals("BLUECARD_TRAINING_DOCUMENT")) {
                        return DocumentType.BLUECARD_TRAINING_DOCUMENT;
                    }
                    break;
                case 46523142:
                    if (strValue.equals("PROVIDER_3P_INSURANCE")) {
                        return DocumentType.PROVIDER_3P_INSURANCE;
                    }
                    break;
                case 84104461:
                    if (strValue.equals("DRIVERS_LICENSE")) {
                        return DocumentType.DRIVERS_LICENSE;
                    }
                    break;
                case 203956161:
                    if (strValue.equals("RTW_EXPIRATION_DOCUMENT")) {
                        return DocumentType.RTW_EXPIRATION_DOCUMENT;
                    }
                    break;
                case 292275810:
                    if (strValue.equals("BUSINESS_AUTOMOTIVE_INSURANCE_POLICY")) {
                        return DocumentType.BUSINESS_AUTOMOTIVE_INSURANCE_POLICY;
                    }
                    break;
                case 767477333:
                    if (strValue.equals("COMMERCIAL_GENERAL_LIABILITY_INSURANCE_POLICY")) {
                        return DocumentType.COMMERCIAL_GENERAL_LIABILITY_INSURANCE_POLICY;
                    }
                    break;
                case 1558814994:
                    if (strValue.equals("CARGO_LEGAL_LIABILITY_INSURANCE_POLICY")) {
                        return DocumentType.CARGO_LEGAL_LIABILITY_INSURANCE_POLICY;
                    }
                    break;
                case 1671213405:
                    if (strValue.equals("WORKERS_COMP_INSURANCE_POLICY")) {
                        return DocumentType.WORKERS_COMP_INSURANCE_POLICY;
                    }
                    break;
                case 1959576953:
                    if (strValue.equals("DIGITAL_SIGNATURE_EXPIRY_DOCUMENT")) {
                        return DocumentType.DIGITAL_SIGNATURE_EXPIRY_DOCUMENT;
                    }
                    break;
                case 2091514666:
                    if (strValue.equals("VEHICLE_INSURANCE_POLICY")) {
                        return DocumentType.VEHICLE_INSURANCE_POLICY;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    DocumentType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final DocumentType forValue(String str) {
        return INSTANCE.forValue(str);
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
