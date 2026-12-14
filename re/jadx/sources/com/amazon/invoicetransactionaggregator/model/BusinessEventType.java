package com.amazon.invoicetransactionaggregator.model;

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

/* JADX INFO: compiled from: BusinessEventType.kt */
/* JADX INFO: loaded from: classes24.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0015\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0017"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/BusinessEventType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "GOOD_WILL_EARNED_ADJUSTMENT", "TIP_EARNED_REVERSAL", "SERVICE_PROVIDED_PAYABLE_EVENT", "INCENTIVE_PAYMENT", "SERVICE_PROVIDED_REVERSAL", "GOOD_WILL_EARNED_REVERSAL", "GOOD_WILL_EARNED", "TIP_EARNED_ADJUSTMENT", "SERVICE_PROVIDED", "SERVICE_PROVIDED_ADJUSTMENT", "VEHICLE_PAYMENT_PAYABLE_EVENT", "TIP_EARNED", "FIXED_ASSET_PAYABLE_EVENT", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum BusinessEventType {
    GOOD_WILL_EARNED_ADJUSTMENT("GOOD_WILL_EARNED_ADJUSTMENT"),
    TIP_EARNED_REVERSAL("TIP_EARNED_REVERSAL"),
    SERVICE_PROVIDED_PAYABLE_EVENT("SERVICE_PROVIDED_PAYABLE_EVENT"),
    INCENTIVE_PAYMENT("INCENTIVE_PAYMENT"),
    SERVICE_PROVIDED_REVERSAL("SERVICE_PROVIDED_REVERSAL"),
    GOOD_WILL_EARNED_REVERSAL("GOOD_WILL_EARNED_REVERSAL"),
    GOOD_WILL_EARNED("GOOD_WILL_EARNED"),
    TIP_EARNED_ADJUSTMENT("TIP_EARNED_ADJUSTMENT"),
    SERVICE_PROVIDED("SERVICE_PROVIDED"),
    SERVICE_PROVIDED_ADJUSTMENT("SERVICE_PROVIDED_ADJUSTMENT"),
    VEHICLE_PAYMENT_PAYABLE_EVENT("VEHICLE_PAYMENT_PAYABLE_EVENT"),
    TIP_EARNED("TIP_EARNED"),
    FIXED_ASSET_PAYABLE_EVENT("FIXED_ASSET_PAYABLE_EVENT");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: BusinessEventType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/BusinessEventType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/invoicetransactionaggregator/model/BusinessEventType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<BusinessEventType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public BusinessEventType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = BusinessEventType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, BusinessEventType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: BusinessEventType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/BusinessEventType$Companion;", "", "()V", "forValue", "Lcom/amazon/invoicetransactionaggregator/model/BusinessEventType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final BusinessEventType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -2038444733:
                    if (strValue.equals("FIXED_ASSET_PAYABLE_EVENT")) {
                        return BusinessEventType.FIXED_ASSET_PAYABLE_EVENT;
                    }
                    break;
                case -1796917781:
                    if (strValue.equals("GOOD_WILL_EARNED_REVERSAL")) {
                        return BusinessEventType.GOOD_WILL_EARNED_REVERSAL;
                    }
                    break;
                case -1796709686:
                    if (strValue.equals("GOOD_WILL_EARNED_ADJUSTMENT")) {
                        return BusinessEventType.GOOD_WILL_EARNED_ADJUSTMENT;
                    }
                    break;
                case -1645427456:
                    if (strValue.equals("SERVICE_PROVIDED_REVERSAL")) {
                        return BusinessEventType.SERVICE_PROVIDED_REVERSAL;
                    }
                    break;
                case -839193523:
                    if (strValue.equals("SERVICE_PROVIDED")) {
                        return BusinessEventType.SERVICE_PROVIDED;
                    }
                    break;
                case -323881390:
                    if (strValue.equals("TIP_EARNED_REVERSAL")) {
                        return BusinessEventType.TIP_EARNED_REVERSAL;
                    }
                    break;
                case 14915259:
                    if (strValue.equals("TIP_EARNED")) {
                        return BusinessEventType.TIP_EARNED;
                    }
                    break;
                case 677788241:
                    if (strValue.equals("VEHICLE_PAYMENT_PAYABLE_EVENT")) {
                        return BusinessEventType.VEHICLE_PAYMENT_PAYABLE_EVENT;
                    }
                    break;
                case 747021681:
                    if (strValue.equals("TIP_EARNED_ADJUSTMENT")) {
                        return BusinessEventType.TIP_EARNED_ADJUSTMENT;
                    }
                    break;
                case 780950891:
                    if (strValue.equals("SERVICE_PROVIDED_PAYABLE_EVENT")) {
                        return BusinessEventType.SERVICE_PROVIDED_PAYABLE_EVENT;
                    }
                    break;
                case 1461229298:
                    if (strValue.equals("INCENTIVE_PAYMENT")) {
                        return BusinessEventType.INCENTIVE_PAYMENT;
                    }
                    break;
                case 1813165826:
                    if (strValue.equals("GOOD_WILL_EARNED")) {
                        return BusinessEventType.GOOD_WILL_EARNED;
                    }
                    break;
                case 2051571871:
                    if (strValue.equals("SERVICE_PROVIDED_ADJUSTMENT")) {
                        return BusinessEventType.SERVICE_PROVIDED_ADJUSTMENT;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    BusinessEventType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final BusinessEventType forValue(String str) {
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
