package com.amazon.flex.offer.commonmodel;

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

/* JADX INFO: compiled from: PaymentDisclaimer.kt */
/* JADX INFO: loaded from: classes23.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0014\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/PaymentDisclaimer;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "INCLUDES_FASTEST_CUSTOMER_PROMISE", "MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE", "AMAZON_CONTRIBUTION_FOR_BLOCK", "COVERED_BY_SEATTLE_PAYUP_ORDINANCE", "AMAZON_CONTRIBUTION_TIP_INELIGIBLE", "ALL_ORDERS_TIP_ELIGIBLE", "TIP_ELIGIBLE_ORDERS_INFO", "PARTIAL_TIP_ELIGIBLE", "SIMILAR_BLOCK_TIP_COMPARISON", "ORDERS_MAY_NOT_BE_TIP_ELIGIBLE", "SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE", "MULTIPLE_DRIVERS_SPLIT_TIPS", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum PaymentDisclaimer {
    INCLUDES_FASTEST_CUSTOMER_PROMISE("INCLUDES_FASTEST_CUSTOMER_PROMISE"),
    MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE("MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE"),
    AMAZON_CONTRIBUTION_FOR_BLOCK("AMAZON_CONTRIBUTION_FOR_BLOCK"),
    COVERED_BY_SEATTLE_PAYUP_ORDINANCE("COVERED_BY_SEATTLE_PAYUP_ORDINANCE"),
    AMAZON_CONTRIBUTION_TIP_INELIGIBLE("AMAZON_CONTRIBUTION_TIP_INELIGIBLE"),
    ALL_ORDERS_TIP_ELIGIBLE("ALL_ORDERS_TIP_ELIGIBLE"),
    TIP_ELIGIBLE_ORDERS_INFO("TIP_ELIGIBLE_ORDERS_INFO"),
    PARTIAL_TIP_ELIGIBLE("PARTIAL_TIP_ELIGIBLE"),
    SIMILAR_BLOCK_TIP_COMPARISON("SIMILAR_BLOCK_TIP_COMPARISON"),
    ORDERS_MAY_NOT_BE_TIP_ELIGIBLE("ORDERS_MAY_NOT_BE_TIP_ELIGIBLE"),
    SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE("SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE"),
    MULTIPLE_DRIVERS_SPLIT_TIPS("MULTIPLE_DRIVERS_SPLIT_TIPS");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: PaymentDisclaimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/PaymentDisclaimer$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/flex/offer/commonmodel/PaymentDisclaimer;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<PaymentDisclaimer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public PaymentDisclaimer read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = PaymentDisclaimer.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, PaymentDisclaimer v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: PaymentDisclaimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/PaymentDisclaimer$Companion;", "", "()V", "forValue", "Lcom/amazon/flex/offer/commonmodel/PaymentDisclaimer;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final PaymentDisclaimer forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1682781036:
                    if (strValue.equals("AMAZON_CONTRIBUTION_TIP_INELIGIBLE")) {
                        return PaymentDisclaimer.AMAZON_CONTRIBUTION_TIP_INELIGIBLE;
                    }
                    break;
                case -1099611781:
                    if (strValue.equals("SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE")) {
                        return PaymentDisclaimer.SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE;
                    }
                    break;
                case -1011298733:
                    if (strValue.equals("SIMILAR_BLOCK_TIP_COMPARISON")) {
                        return PaymentDisclaimer.SIMILAR_BLOCK_TIP_COMPARISON;
                    }
                    break;
                case -206493376:
                    if (strValue.equals("MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE")) {
                        return PaymentDisclaimer.MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE;
                    }
                    break;
                case 229765251:
                    if (strValue.equals("AMAZON_CONTRIBUTION_FOR_BLOCK")) {
                        return PaymentDisclaimer.AMAZON_CONTRIBUTION_FOR_BLOCK;
                    }
                    break;
                case 430868352:
                    if (strValue.equals("MULTIPLE_DRIVERS_SPLIT_TIPS")) {
                        return PaymentDisclaimer.MULTIPLE_DRIVERS_SPLIT_TIPS;
                    }
                    break;
                case 852615287:
                    if (strValue.equals("ALL_ORDERS_TIP_ELIGIBLE")) {
                        return PaymentDisclaimer.ALL_ORDERS_TIP_ELIGIBLE;
                    }
                    break;
                case 996619203:
                    if (strValue.equals("COVERED_BY_SEATTLE_PAYUP_ORDINANCE")) {
                        return PaymentDisclaimer.COVERED_BY_SEATTLE_PAYUP_ORDINANCE;
                    }
                    break;
                case 1014658231:
                    if (strValue.equals("ORDERS_MAY_NOT_BE_TIP_ELIGIBLE")) {
                        return PaymentDisclaimer.ORDERS_MAY_NOT_BE_TIP_ELIGIBLE;
                    }
                    break;
                case 1091814564:
                    if (strValue.equals("TIP_ELIGIBLE_ORDERS_INFO")) {
                        return PaymentDisclaimer.TIP_ELIGIBLE_ORDERS_INFO;
                    }
                    break;
                case 1234406201:
                    if (strValue.equals("PARTIAL_TIP_ELIGIBLE")) {
                        return PaymentDisclaimer.PARTIAL_TIP_ELIGIBLE;
                    }
                    break;
                case 1630732963:
                    if (strValue.equals("INCLUDES_FASTEST_CUSTOMER_PROMISE")) {
                        return PaymentDisclaimer.INCLUDES_FASTEST_CUSTOMER_PROMISE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    PaymentDisclaimer(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final PaymentDisclaimer forValue(String str) {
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
