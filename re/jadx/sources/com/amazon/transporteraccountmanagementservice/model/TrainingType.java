package com.amazon.transporteraccountmanagementservice.model;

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

/* JADX INFO: compiled from: TrainingType.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0087\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001b\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001d"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/TrainingType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "READY_TO_DELIVER_TODAY", "RESTAURANT_PICKUP", "HELP_REJECTED_ORDER", "RESTAURANT_DELIVERY_ALTERNATE_RECIPIENT", "CHILLED_AND_FROZEN", "OVERVIEW", "HELP_SCANNING_PACKAGES", "HELP_DAMAGED_PACKAGE", "STATION_PICKUP", "EARNINGS", "HELP_REJECTED_ITEM", "RESTAURANT_DELIVERY_CUSTOMER", "MAPS_OPERATION_TIPS", "UNATTENDED_DELIVERY", "HELP_UNABLE_TO_ACCESS", "ATTENDED_DELIVERY_ALTERNATE_RECIPIENT", "ATTENDED_DELIVERY_CUSTOMER", "ALCOHOL_DELIVERY", "SCHEDULE_FOR_THE_FUTURE", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum TrainingType {
    READY_TO_DELIVER_TODAY("READY_TO_DELIVER_TODAY"),
    RESTAURANT_PICKUP("RESTAURANT_PICKUP"),
    HELP_REJECTED_ORDER("HELP_REJECTED_ORDER"),
    RESTAURANT_DELIVERY_ALTERNATE_RECIPIENT("RESTAURANT_DELIVERY_ALTERNATE_RECIPIENT"),
    CHILLED_AND_FROZEN("CHILLED_AND_FROZEN"),
    OVERVIEW("OVERVIEW"),
    HELP_SCANNING_PACKAGES("HELP_SCANNING_PACKAGES"),
    HELP_DAMAGED_PACKAGE("HELP_DAMAGED_PACKAGE"),
    STATION_PICKUP("STATION_PICKUP"),
    EARNINGS("EARNINGS"),
    HELP_REJECTED_ITEM("HELP_REJECTED_ITEM"),
    RESTAURANT_DELIVERY_CUSTOMER("RESTAURANT_DELIVERY_CUSTOMER"),
    MAPS_OPERATION_TIPS("MAPS_OPERATION_TIPS"),
    UNATTENDED_DELIVERY("UNATTENDED_DELIVERY"),
    HELP_UNABLE_TO_ACCESS("HELP_UNABLE_TO_ACCESS"),
    ATTENDED_DELIVERY_ALTERNATE_RECIPIENT("ATTENDED_DELIVERY_ALTERNATE_RECIPIENT"),
    ATTENDED_DELIVERY_CUSTOMER("ATTENDED_DELIVERY_CUSTOMER"),
    ALCOHOL_DELIVERY("ALCOHOL_DELIVERY"),
    SCHEDULE_FOR_THE_FUTURE("SCHEDULE_FOR_THE_FUTURE");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TrainingType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/TrainingType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transporteraccountmanagementservice/model/TrainingType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<TrainingType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public TrainingType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = TrainingType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, TrainingType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: TrainingType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/TrainingType$Companion;", "", "()V", "forValue", "Lcom/amazon/transporteraccountmanagementservice/model/TrainingType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final TrainingType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1949347833:
                    if (strValue.equals("STATION_PICKUP")) {
                        return TrainingType.STATION_PICKUP;
                    }
                    break;
                case -1619729960:
                    if (strValue.equals("MAPS_OPERATION_TIPS")) {
                        return TrainingType.MAPS_OPERATION_TIPS;
                    }
                    break;
                case -1379743932:
                    if (strValue.equals("CHILLED_AND_FROZEN")) {
                        return TrainingType.CHILLED_AND_FROZEN;
                    }
                    break;
                case -1306581467:
                    if (strValue.equals("ALCOHOL_DELIVERY")) {
                        return TrainingType.ALCOHOL_DELIVERY;
                    }
                    break;
                case -809907298:
                    if (strValue.equals("HELP_DAMAGED_PACKAGE")) {
                        return TrainingType.HELP_DAMAGED_PACKAGE;
                    }
                    break;
                case -570517066:
                    if (strValue.equals("HELP_REJECTED_ITEM")) {
                        return TrainingType.HELP_REJECTED_ITEM;
                    }
                    break;
                case -500679445:
                    if (strValue.equals("HELP_REJECTED_ORDER")) {
                        return TrainingType.HELP_REJECTED_ORDER;
                    }
                    break;
                case -379563697:
                    if (strValue.equals("ATTENDED_DELIVERY_ALTERNATE_RECIPIENT")) {
                        return TrainingType.ATTENDED_DELIVERY_ALTERNATE_RECIPIENT;
                    }
                    break;
                case -240225465:
                    if (strValue.equals("RESTAURANT_DELIVERY_CUSTOMER")) {
                        return TrainingType.RESTAURANT_DELIVERY_CUSTOMER;
                    }
                    break;
                case -25097047:
                    if (strValue.equals("EARNINGS")) {
                        return TrainingType.EARNINGS;
                    }
                    break;
                case 664769982:
                    if (strValue.equals("RESTAURANT_PICKUP")) {
                        return TrainingType.RESTAURANT_PICKUP;
                    }
                    break;
                case 724310849:
                    if (strValue.equals("UNATTENDED_DELIVERY")) {
                        return TrainingType.UNATTENDED_DELIVERY;
                    }
                    break;
                case 1047434571:
                    if (strValue.equals("RESTAURANT_DELIVERY_ALTERNATE_RECIPIENT")) {
                        return TrainingType.RESTAURANT_DELIVERY_ALTERNATE_RECIPIENT;
                    }
                    break;
                case 1194387823:
                    if (strValue.equals("SCHEDULE_FOR_THE_FUTURE")) {
                        return TrainingType.SCHEDULE_FOR_THE_FUTURE;
                    }
                    break;
                case 1312742777:
                    if (strValue.equals("OVERVIEW")) {
                        return TrainingType.OVERVIEW;
                    }
                    break;
                case 1476006339:
                    if (strValue.equals("ATTENDED_DELIVERY_CUSTOMER")) {
                        return TrainingType.ATTENDED_DELIVERY_CUSTOMER;
                    }
                    break;
                case 1559755546:
                    if (strValue.equals("HELP_UNABLE_TO_ACCESS")) {
                        return TrainingType.HELP_UNABLE_TO_ACCESS;
                    }
                    break;
                case 1698342717:
                    if (strValue.equals("HELP_SCANNING_PACKAGES")) {
                        return TrainingType.HELP_SCANNING_PACKAGES;
                    }
                    break;
                case 1960757215:
                    if (strValue.equals("READY_TO_DELIVER_TODAY")) {
                        return TrainingType.READY_TO_DELIVER_TODAY;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    TrainingType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final TrainingType forValue(String str) {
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
