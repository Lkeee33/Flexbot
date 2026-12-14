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

/* JADX INFO: compiled from: TransportItemState.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0011\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportItemState;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", TransportVectorObjectState.PENDING_PICKUP, TransportVectorObjectState.DELIVERED, TransportVectorObjectState.PICKED_UP, TransportVectorObjectState.NOT_DELIVERED, TransportVectorObjectState.PICKUP_FAILED, TransportVectorObjectState.BACK_TO_ORIGIN, TransportVectorObjectState.DIVERT_FAILED, "REJECTED", TransportVectorObjectState.DIVERTED, "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TransportItemState {
    PENDING_PICKUP(TransportVectorObjectState.PENDING_PICKUP),
    DELIVERED(TransportVectorObjectState.DELIVERED),
    PICKED_UP(TransportVectorObjectState.PICKED_UP),
    NOT_DELIVERED(TransportVectorObjectState.NOT_DELIVERED),
    PICKUP_FAILED(TransportVectorObjectState.PICKUP_FAILED),
    BACK_TO_ORIGIN(TransportVectorObjectState.BACK_TO_ORIGIN),
    DIVERT_FAILED(TransportVectorObjectState.DIVERT_FAILED),
    REJECTED("REJECTED"),
    DIVERTED(TransportVectorObjectState.DIVERTED);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TransportItemState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportItemState$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportItemState;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<TransportItemState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public TransportItemState read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = TransportItemState.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, TransportItemState v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: TransportItemState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportItemState$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportItemState;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final TransportItemState forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1764351420:
                    if (strValue.equals(TransportVectorObjectState.PENDING_PICKUP)) {
                        return TransportItemState.PENDING_PICKUP;
                    }
                    break;
                case -1750699932:
                    if (strValue.equals(TransportVectorObjectState.DELIVERED)) {
                        return TransportItemState.DELIVERED;
                    }
                    break;
                case -167237614:
                    if (strValue.equals(TransportVectorObjectState.BACK_TO_ORIGIN)) {
                        return TransportItemState.BACK_TO_ORIGIN;
                    }
                    break;
                case 174130302:
                    if (strValue.equals("REJECTED")) {
                        return TransportItemState.REJECTED;
                    }
                    break;
                case 296321888:
                    if (strValue.equals(TransportVectorObjectState.PICKUP_FAILED)) {
                        return TransportItemState.PICKUP_FAILED;
                    }
                    break;
                case 427637094:
                    if (strValue.equals(TransportVectorObjectState.DIVERT_FAILED)) {
                        return TransportItemState.DIVERT_FAILED;
                    }
                    break;
                case 632296920:
                    if (strValue.equals(TransportVectorObjectState.NOT_DELIVERED)) {
                        return TransportItemState.NOT_DELIVERED;
                    }
                    break;
                case 1143633493:
                    if (strValue.equals(TransportVectorObjectState.DIVERTED)) {
                        return TransportItemState.DIVERTED;
                    }
                    break;
                case 1354900154:
                    if (strValue.equals(TransportVectorObjectState.PICKED_UP)) {
                        return TransportItemState.PICKED_UP;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    TransportItemState(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final TransportItemState forValue(String str) {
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
