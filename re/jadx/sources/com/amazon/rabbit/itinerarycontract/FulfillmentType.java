package com.amazon.rabbit.itinerarycontract;

import com.amazon.rabbit.android.onroad.core.scanpackages.ScanOverlayProvider;
import com.amazon.rabbit.android.util.LegacyStopExecutionValidator;
import com.amazon.transportstops.model.TransportVectorInstruction;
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

/* JADX INFO: compiled from: FulfillmentType.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0018\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/FulfillmentType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "LOCKER_PICKUP", TransportVectorInstruction.SECURE_DELIVERY, "VAS_ATTENDED_DELIVERY", "INVENTORY_REPLENISHMENT_SERVICE", "STATION_PICKUP", LegacyStopExecutionValidator.DELIVERY_TYPE_HUB, "UNATTENDED_DELIVERY", "LOCKER_DELIVERY", LegacyStopExecutionValidator.DELIVERY_TYPE_ANCHOR_POINT, "COUNTER_DELIVERY", "ELOCKER_DELIVERY", "COUNTER_RETURN", "ELOCKER_PICKUP", ScanOverlayProvider.COUNTER_PICKUP_WORKFLOW_KEY, "CUSTOMER_PICKUP", "ADOL_DROPOFF", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum FulfillmentType {
    LOCKER_PICKUP("LOCKER_PICKUP"),
    SECURE_DELIVERY(TransportVectorInstruction.SECURE_DELIVERY),
    VAS_ATTENDED_DELIVERY("VAS_ATTENDED_DELIVERY"),
    INVENTORY_REPLENISHMENT_SERVICE("INVENTORY_REPLENISHMENT_SERVICE"),
    STATION_PICKUP("STATION_PICKUP"),
    HUB_DELIVERY(LegacyStopExecutionValidator.DELIVERY_TYPE_HUB),
    UNATTENDED_DELIVERY("UNATTENDED_DELIVERY"),
    LOCKER_DELIVERY("LOCKER_DELIVERY"),
    ANCHOR_POINT_DELIVERY(LegacyStopExecutionValidator.DELIVERY_TYPE_ANCHOR_POINT),
    COUNTER_DELIVERY("COUNTER_DELIVERY"),
    ELOCKER_DELIVERY("ELOCKER_DELIVERY"),
    COUNTER_RETURN("COUNTER_RETURN"),
    ELOCKER_PICKUP("ELOCKER_PICKUP"),
    COUNTER_PICKUP(ScanOverlayProvider.COUNTER_PICKUP_WORKFLOW_KEY),
    CUSTOMER_PICKUP("CUSTOMER_PICKUP"),
    ADOL_DROPOFF("ADOL_DROPOFF");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: FulfillmentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/FulfillmentType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/FulfillmentType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<FulfillmentType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public FulfillmentType read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = FulfillmentType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, FulfillmentType v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: FulfillmentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/FulfillmentType$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/itinerarycontract/FulfillmentType;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final FulfillmentType forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1949347833:
                    if (strValue.equals("STATION_PICKUP")) {
                        return FulfillmentType.STATION_PICKUP;
                    }
                    break;
                case -1601806762:
                    if (strValue.equals("ELOCKER_DELIVERY")) {
                        return FulfillmentType.ELOCKER_DELIVERY;
                    }
                    break;
                case -1459535037:
                    if (strValue.equals("VAS_ATTENDED_DELIVERY")) {
                        return FulfillmentType.VAS_ATTENDED_DELIVERY;
                    }
                    break;
                case -1398549331:
                    if (strValue.equals(LegacyStopExecutionValidator.DELIVERY_TYPE_ANCHOR_POINT)) {
                        return FulfillmentType.ANCHOR_POINT_DELIVERY;
                    }
                    break;
                case -1157123337:
                    if (strValue.equals("COUNTER_DELIVERY")) {
                        return FulfillmentType.COUNTER_DELIVERY;
                    }
                    break;
                case -734686917:
                    if (strValue.equals("LOCKER_DELIVERY")) {
                        return FulfillmentType.LOCKER_DELIVERY;
                    }
                    break;
                case -346135620:
                    if (strValue.equals(TransportVectorInstruction.SECURE_DELIVERY)) {
                        return FulfillmentType.SECURE_DELIVERY;
                    }
                    break;
                case -101366754:
                    if (strValue.equals(LegacyStopExecutionValidator.DELIVERY_TYPE_HUB)) {
                        return FulfillmentType.HUB_DELIVERY;
                    }
                    break;
                case 59277662:
                    if (strValue.equals("ELOCKER_PICKUP")) {
                        return FulfillmentType.ELOCKER_PICKUP;
                    }
                    break;
                case 301526017:
                    if (strValue.equals("ADOL_DROPOFF")) {
                        return FulfillmentType.ADOL_DROPOFF;
                    }
                    break;
                case 583084419:
                    if (strValue.equals("LOCKER_PICKUP")) {
                        return FulfillmentType.LOCKER_PICKUP;
                    }
                    break;
                case 724310849:
                    if (strValue.equals("UNATTENDED_DELIVERY")) {
                        return FulfillmentType.UNATTENDED_DELIVERY;
                    }
                    break;
                case 891983357:
                    if (strValue.equals("CUSTOMER_PICKUP")) {
                        return FulfillmentType.CUSTOMER_PICKUP;
                    }
                    break;
                case 904432191:
                    if (strValue.equals(ScanOverlayProvider.COUNTER_PICKUP_WORKFLOW_KEY)) {
                        return FulfillmentType.COUNTER_PICKUP;
                    }
                    break;
                case 958512371:
                    if (strValue.equals("COUNTER_RETURN")) {
                        return FulfillmentType.COUNTER_RETURN;
                    }
                    break;
                case 1957914103:
                    if (strValue.equals("INVENTORY_REPLENISHMENT_SERVICE")) {
                        return FulfillmentType.INVENTORY_REPLENISHMENT_SERVICE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    FulfillmentType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final FulfillmentType forValue(String str) {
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
