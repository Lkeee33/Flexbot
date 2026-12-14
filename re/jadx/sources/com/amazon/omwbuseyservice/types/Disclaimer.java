package com.amazon.omwbuseyservice.types;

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

/* JADX INFO: compiled from: Disclaimer.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\r\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000f"}, d2 = {"Lcom/amazon/omwbuseyservice/types/Disclaimer;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "FPA_COMPLIANCE_TERMS_OF_SERVICE", "CPF_COMPLIANCE", "FPA_COMPLIANCE_ESTIMATES", "MULTI_TURN_PRICING_TERMS_OF_SERVICE", "NO_ALCOHOL_AND_BULKY_ITEMS", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum Disclaimer {
    FPA_COMPLIANCE_TERMS_OF_SERVICE("FPA_COMPLIANCE_TERMS_OF_SERVICE"),
    CPF_COMPLIANCE("CPF_COMPLIANCE"),
    FPA_COMPLIANCE_ESTIMATES("FPA_COMPLIANCE_ESTIMATES"),
    MULTI_TURN_PRICING_TERMS_OF_SERVICE("MULTI_TURN_PRICING_TERMS_OF_SERVICE"),
    NO_ALCOHOL_AND_BULKY_ITEMS("NO_ALCOHOL_AND_BULKY_ITEMS");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: Disclaimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/omwbuseyservice/types/Disclaimer$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/omwbuseyservice/types/Disclaimer;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<Disclaimer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public Disclaimer read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = Disclaimer.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, Disclaimer v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: Disclaimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/omwbuseyservice/types/Disclaimer$Companion;", "", "()V", "forValue", "Lcom/amazon/omwbuseyservice/types/Disclaimer;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final Disclaimer forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -241078751:
                    if (strValue.equals("FPA_COMPLIANCE_TERMS_OF_SERVICE")) {
                        return Disclaimer.FPA_COMPLIANCE_TERMS_OF_SERVICE;
                    }
                    break;
                case -28903775:
                    if (strValue.equals("CPF_COMPLIANCE")) {
                        return Disclaimer.CPF_COMPLIANCE;
                    }
                    break;
                case 1106604943:
                    if (strValue.equals("FPA_COMPLIANCE_ESTIMATES")) {
                        return Disclaimer.FPA_COMPLIANCE_ESTIMATES;
                    }
                    break;
                case 1785693329:
                    if (strValue.equals("NO_ALCOHOL_AND_BULKY_ITEMS")) {
                        return Disclaimer.NO_ALCOHOL_AND_BULKY_ITEMS;
                    }
                    break;
                case 2127588954:
                    if (strValue.equals("MULTI_TURN_PRICING_TERMS_OF_SERVICE")) {
                        return Disclaimer.MULTI_TURN_PRICING_TERMS_OF_SERVICE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    Disclaimer(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final Disclaimer forValue(String str) {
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
