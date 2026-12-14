package com.amazon.rabbit.p2ptransportrequest;

import com.amazon.transportstops.model.TransportVectorPickupInstruction;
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

/* JADX INFO: compiled from: TransportRequestPickupInstruction.kt */
/* JADX INFO: loaded from: classes16.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0018\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/p2ptransportrequest/TransportRequestPickupInstruction;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "PICKUP_AT_STORE", "PICKUP_AT_EVERYWHERE_LOCKER", "LABEL_ON_PICKUP", "PERFORM_FSM", TransportVectorPickupInstruction.PICKUP_AT_LOCKER, "SWA_CONTAINER_PICK_UP", "LOCAL_RUSH_RETAIL_PICKUP", "SECURE_PICKUP", "MFN_PICK_UP", TransportVectorPickupInstruction.BULK_PICK_UP, TransportVectorPickupInstruction.CUSTOMER_RETURN, "NONSCANNABLE", "EXTRA_HAUL_PICKUP", "REQUIRE_SIGNATURE", "PICKUP_AT_ANCHOR_POINT", "EXCHANGE", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TransportRequestPickupInstruction {
    PICKUP_AT_STORE("PICKUP_AT_STORE"),
    PICKUP_AT_EVERYWHERE_LOCKER("PICKUP_AT_EVERYWHERE_LOCKER"),
    LABEL_ON_PICKUP("LABEL_ON_PICKUP"),
    PERFORM_FSM("PERFORM_FSM"),
    PICKUP_AT_LOCKER(TransportVectorPickupInstruction.PICKUP_AT_LOCKER),
    SWA_CONTAINER_PICK_UP("SWA_CONTAINER_PICK_UP"),
    LOCAL_RUSH_RETAIL_PICKUP("LOCAL_RUSH_RETAIL_PICKUP"),
    SECURE_PICKUP("SECURE_PICKUP"),
    MFN_PICK_UP("MFN_PICK_UP"),
    BULK_PICK_UP(TransportVectorPickupInstruction.BULK_PICK_UP),
    CUSTOMER_RETURN(TransportVectorPickupInstruction.CUSTOMER_RETURN),
    NONSCANNABLE("NONSCANNABLE"),
    EXTRA_HAUL_PICKUP("EXTRA_HAUL_PICKUP"),
    REQUIRE_SIGNATURE("REQUIRE_SIGNATURE"),
    PICKUP_AT_ANCHOR_POINT("PICKUP_AT_ANCHOR_POINT"),
    EXCHANGE("EXCHANGE");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TransportRequestPickupInstruction.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/p2ptransportrequest/TransportRequestPickupInstruction$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/p2ptransportrequest/TransportRequestPickupInstruction;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<TransportRequestPickupInstruction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public TransportRequestPickupInstruction read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = TransportRequestPickupInstruction.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, TransportRequestPickupInstruction v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: TransportRequestPickupInstruction.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/p2ptransportrequest/TransportRequestPickupInstruction$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/p2ptransportrequest/TransportRequestPickupInstruction;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final TransportRequestPickupInstruction forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1522565597:
                    if (strValue.equals("EXCHANGE")) {
                        return TransportRequestPickupInstruction.EXCHANGE;
                    }
                    break;
                case -1379288452:
                    if (strValue.equals("EXTRA_HAUL_PICKUP")) {
                        return TransportRequestPickupInstruction.EXTRA_HAUL_PICKUP;
                    }
                    break;
                case -1171907935:
                    if (strValue.equals(TransportVectorPickupInstruction.PICKUP_AT_LOCKER)) {
                        return TransportRequestPickupInstruction.PICKUP_AT_LOCKER;
                    }
                    break;
                case -1147780049:
                    if (strValue.equals("PICKUP_AT_ANCHOR_POINT")) {
                        return TransportRequestPickupInstruction.PICKUP_AT_ANCHOR_POINT;
                    }
                    break;
                case -749759867:
                    if (strValue.equals("LOCAL_RUSH_RETAIL_PICKUP")) {
                        return TransportRequestPickupInstruction.LOCAL_RUSH_RETAIL_PICKUP;
                    }
                    break;
                case -215252418:
                    if (strValue.equals("NONSCANNABLE")) {
                        return TransportRequestPickupInstruction.NONSCANNABLE;
                    }
                    break;
                case -159533748:
                    if (strValue.equals(TransportVectorPickupInstruction.BULK_PICK_UP)) {
                        return TransportRequestPickupInstruction.BULK_PICK_UP;
                    }
                    break;
                case 135590193:
                    if (strValue.equals("LABEL_ON_PICKUP")) {
                        return TransportRequestPickupInstruction.LABEL_ON_PICKUP;
                    }
                    break;
                case 659466308:
                    if (strValue.equals("SECURE_PICKUP")) {
                        return TransportRequestPickupInstruction.SECURE_PICKUP;
                    }
                    break;
                case 673458978:
                    if (strValue.equals("PERFORM_FSM")) {
                        return TransportRequestPickupInstruction.PERFORM_FSM;
                    }
                    break;
                case 928004153:
                    if (strValue.equals("SWA_CONTAINER_PICK_UP")) {
                        return TransportRequestPickupInstruction.SWA_CONTAINER_PICK_UP;
                    }
                    break;
                case 946063537:
                    if (strValue.equals(TransportVectorPickupInstruction.CUSTOMER_RETURN)) {
                        return TransportRequestPickupInstruction.CUSTOMER_RETURN;
                    }
                    break;
                case 956898846:
                    if (strValue.equals("REQUIRE_SIGNATURE")) {
                        return TransportRequestPickupInstruction.REQUIRE_SIGNATURE;
                    }
                    break;
                case 1453335311:
                    if (strValue.equals("MFN_PICK_UP")) {
                        return TransportRequestPickupInstruction.MFN_PICK_UP;
                    }
                    break;
                case 1492842520:
                    if (strValue.equals("PICKUP_AT_STORE")) {
                        return TransportRequestPickupInstruction.PICKUP_AT_STORE;
                    }
                    break;
                case 1892042978:
                    if (strValue.equals("PICKUP_AT_EVERYWHERE_LOCKER")) {
                        return TransportRequestPickupInstruction.PICKUP_AT_EVERYWHERE_LOCKER;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    TransportRequestPickupInstruction(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final TransportRequestPickupInstruction forValue(String str) {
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
