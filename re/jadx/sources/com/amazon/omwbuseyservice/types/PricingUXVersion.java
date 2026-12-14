package com.amazon.omwbuseyservice.types;

import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.scanner.CameraScanMetricsHelper;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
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

/* JADX INFO: compiled from: PricingUXVersion.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0010\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0012"}, d2 = {"Lcom/amazon/omwbuseyservice/types/PricingUXVersion;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", CameraScanMetricsHelper.SCANNER_TYPE_SINGLE, "V0", "SINGLE_UP_TO", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "V2", EarningsConstants.EARNINGS_FLAG_TIP_EARNINGS_SEPARATE_VERSION, "V4", "RANGE", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum PricingUXVersion {
    SINGLE(CameraScanMetricsHelper.SCANNER_TYPE_SINGLE),
    V0("V0"),
    SINGLE_UP_TO("SINGLE_UP_TO"),
    V1(BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1),
    V2("V2"),
    V3(EarningsConstants.EARNINGS_FLAG_TIP_EARNINGS_SEPARATE_VERSION),
    V4("V4"),
    RANGE("RANGE");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: PricingUXVersion.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/omwbuseyservice/types/PricingUXVersion$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/omwbuseyservice/types/PricingUXVersion;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<PricingUXVersion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public PricingUXVersion read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = PricingUXVersion.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, PricingUXVersion v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: PricingUXVersion.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/omwbuseyservice/types/PricingUXVersion$Companion;", "", "()V", "forValue", "Lcom/amazon/omwbuseyservice/types/PricingUXVersion;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final PricingUXVersion forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            int iHashCode = strValue.hashCode();
            if (iHashCode != -1848936376) {
                if (iHashCode != 77742365) {
                    if (iHashCode != 1090658280) {
                        switch (iHashCode) {
                            case 2714:
                                if (strValue.equals("V0")) {
                                    return PricingUXVersion.V0;
                                }
                                break;
                            case 2715:
                                if (strValue.equals(BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1)) {
                                    return PricingUXVersion.V1;
                                }
                                break;
                            case 2716:
                                if (strValue.equals("V2")) {
                                    return PricingUXVersion.V2;
                                }
                                break;
                            case 2717:
                                if (strValue.equals(EarningsConstants.EARNINGS_FLAG_TIP_EARNINGS_SEPARATE_VERSION)) {
                                    return PricingUXVersion.V3;
                                }
                                break;
                            case 2718:
                                if (strValue.equals("V4")) {
                                    return PricingUXVersion.V4;
                                }
                                break;
                        }
                    } else if (strValue.equals("SINGLE_UP_TO")) {
                        return PricingUXVersion.SINGLE_UP_TO;
                    }
                } else if (strValue.equals("RANGE")) {
                    return PricingUXVersion.RANGE;
                }
            } else if (strValue.equals(CameraScanMetricsHelper.SCANNER_TYPE_SINGLE)) {
                return PricingUXVersion.SINGLE;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    PricingUXVersion(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final PricingUXVersion forValue(String str) {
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
