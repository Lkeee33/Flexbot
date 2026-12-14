package com.amazon.rabbit.itinerarycontract.tr;

import com.amazon.transportstops.model.TransportVectorObjectState;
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

/* JADX INFO: compiled from: TransportObjectState.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\u0001\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0017\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", TransportVectorObjectState.DELIVERED, TransportVectorObjectState.NOT_DELIVERED, TransportVectorObjectState.PICKUP_FAILED, TransportVectorObjectState.PREPARING, "PARTIALLY_DELIVERED", "PLACEHOLDER", TransportVectorObjectState.PENDING_PICKUP, TransportVectorObjectState.DELIVERY_ATTEMPTED, TransportVectorObjectState.NOT_READY, TransportVectorObjectState.PICKED_UP, TransportVectorObjectState.YOU_ARE_NEXT, TransportVectorObjectState.BACK_TO_ORIGIN, TransportVectorObjectState.DIVERT_FAILED, TransportVectorObjectState.DIVERTED, "REJECTED", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TransportObjectState {
    DELIVERED(TransportVectorObjectState.DELIVERED),
    NOT_DELIVERED(TransportVectorObjectState.NOT_DELIVERED),
    PICKUP_FAILED(TransportVectorObjectState.PICKUP_FAILED),
    PREPARING(TransportVectorObjectState.PREPARING),
    PARTIALLY_DELIVERED("PARTIALLY_DELIVERED"),
    PLACEHOLDER("PLACEHOLDER"),
    PENDING_PICKUP(TransportVectorObjectState.PENDING_PICKUP),
    DELIVERY_ATTEMPTED(TransportVectorObjectState.DELIVERY_ATTEMPTED),
    NOT_READY(TransportVectorObjectState.NOT_READY),
    PICKED_UP(TransportVectorObjectState.PICKED_UP),
    YOU_ARE_NEXT(TransportVectorObjectState.YOU_ARE_NEXT),
    BACK_TO_ORIGIN(TransportVectorObjectState.BACK_TO_ORIGIN),
    DIVERT_FAILED(TransportVectorObjectState.DIVERT_FAILED),
    DIVERTED(TransportVectorObjectState.DIVERTED),
    REJECTED("REJECTED");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TransportObjectState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<TransportObjectState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public TransportObjectState read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = TransportObjectState.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, TransportObjectState v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: TransportObjectState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final TransportObjectState forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1910086050:
                    if (strValue.equals(TransportVectorObjectState.YOU_ARE_NEXT)) {
                        return TransportObjectState.YOU_ARE_NEXT;
                    }
                    break;
                case -1764351420:
                    if (strValue.equals(TransportVectorObjectState.PENDING_PICKUP)) {
                        return TransportObjectState.PENDING_PICKUP;
                    }
                    break;
                case -1750699932:
                    if (strValue.equals(TransportVectorObjectState.DELIVERED)) {
                        return TransportObjectState.DELIVERED;
                    }
                    break;
                case -1543759533:
                    if (strValue.equals("PLACEHOLDER")) {
                        return TransportObjectState.PLACEHOLDER;
                    }
                    break;
                case -167237614:
                    if (strValue.equals(TransportVectorObjectState.BACK_TO_ORIGIN)) {
                        return TransportObjectState.BACK_TO_ORIGIN;
                    }
                    break;
                case 174130302:
                    if (strValue.equals("REJECTED")) {
                        return TransportObjectState.REJECTED;
                    }
                    break;
                case 296321888:
                    if (strValue.equals(TransportVectorObjectState.PICKUP_FAILED)) {
                        return TransportObjectState.PICKUP_FAILED;
                    }
                    break;
                case 427637094:
                    if (strValue.equals(TransportVectorObjectState.DIVERT_FAILED)) {
                        return TransportObjectState.DIVERT_FAILED;
                    }
                    break;
                case 461173779:
                    if (strValue.equals("PARTIALLY_DELIVERED")) {
                        return TransportObjectState.PARTIALLY_DELIVERED;
                    }
                    break;
                case 632296920:
                    if (strValue.equals(TransportVectorObjectState.NOT_DELIVERED)) {
                        return TransportObjectState.NOT_DELIVERED;
                    }
                    break;
                case 668210561:
                    if (strValue.equals(TransportVectorObjectState.DELIVERY_ATTEMPTED)) {
                        return TransportObjectState.DELIVERY_ATTEMPTED;
                    }
                    break;
                case 1034051831:
                    if (strValue.equals(TransportVectorObjectState.NOT_READY)) {
                        return TransportObjectState.NOT_READY;
                    }
                    break;
                case 1143633493:
                    if (strValue.equals(TransportVectorObjectState.DIVERTED)) {
                        return TransportObjectState.DIVERTED;
                    }
                    break;
                case 1354900154:
                    if (strValue.equals(TransportVectorObjectState.PICKED_UP)) {
                        return TransportObjectState.PICKED_UP;
                    }
                    break;
                case 1775178724:
                    if (strValue.equals(TransportVectorObjectState.PREPARING)) {
                        return TransportObjectState.PREPARING;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    TransportObjectState(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final TransportObjectState forValue(String str) {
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
