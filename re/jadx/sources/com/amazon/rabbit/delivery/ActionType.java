package com.amazon.rabbit.delivery;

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

/* JADX INFO: compiled from: ActionType.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0087\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001b\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/delivery/ActionType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "ITINERARY_ACKNOWLEDGMENT", "ITEM_VERIFICATION_UPDATE", "PACKAGE_UPDATE", "ROUTE_ASSIGNMENT", "ROUTE_ENDED", "DISPATCH", "PVD_UPDATE", "ITEM_UPDATE", "DRIVER_BREAK_UPDATE", "PACKAGE_SCAN_INCIDENTAL", "UPDATE_NOTIFICATION", "OFF_ROUTE_PACKAGE_UPDATE", "PACKAGE_AND_ITEM_UPDATE", "TASK_UPDATE", "STOP_UPDATE", "PICKUP_ASSIGNMENT", "CASH_UPDATE", "RETURN_OFF_ROUTE_PACKAGE", "SAVE_CARD", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ActionType {
    ITINERARY_ACKNOWLEDGMENT("ITINERARY_ACKNOWLEDGMENT"),
    ITEM_VERIFICATION_UPDATE("ITEM_VERIFICATION_UPDATE"),
    PACKAGE_UPDATE("PACKAGE_UPDATE"),
    ROUTE_ASSIGNMENT("ROUTE_ASSIGNMENT"),
    ROUTE_ENDED("ROUTE_ENDED"),
    DISPATCH("DISPATCH"),
    PVD_UPDATE("PVD_UPDATE"),
    ITEM_UPDATE("ITEM_UPDATE"),
    DRIVER_BREAK_UPDATE("DRIVER_BREAK_UPDATE"),
    PACKAGE_SCAN_INCIDENTAL("PACKAGE_SCAN_INCIDENTAL"),
    UPDATE_NOTIFICATION("UPDATE_NOTIFICATION"),
    OFF_ROUTE_PACKAGE_UPDATE("OFF_ROUTE_PACKAGE_UPDATE"),
    PACKAGE_AND_ITEM_UPDATE("PACKAGE_AND_ITEM_UPDATE"),
    TASK_UPDATE("TASK_UPDATE"),
    STOP_UPDATE("STOP_UPDATE"),
    PICKUP_ASSIGNMENT("PICKUP_ASSIGNMENT"),
    CASH_UPDATE("CASH_UPDATE"),
    RETURN_OFF_ROUTE_PACKAGE("RETURN_OFF_ROUTE_PACKAGE"),
    SAVE_CARD("SAVE_CARD");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: ActionType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/delivery/ActionType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/delivery/ActionType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<ActionType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ActionType read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = ActionType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, ActionType v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: ActionType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/delivery/ActionType$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/delivery/ActionType;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final ActionType forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1861470508:
                    if (strValue.equals("PACKAGE_AND_ITEM_UPDATE")) {
                        return ActionType.PACKAGE_AND_ITEM_UPDATE;
                    }
                    break;
                case -1713656637:
                    if (strValue.equals("TASK_UPDATE")) {
                        return ActionType.TASK_UPDATE;
                    }
                    break;
                case -1450433583:
                    if (strValue.equals("RETURN_OFF_ROUTE_PACKAGE")) {
                        return ActionType.RETURN_OFF_ROUTE_PACKAGE;
                    }
                    break;
                case -1437142682:
                    if (strValue.equals("PACKAGE_SCAN_INCIDENTAL")) {
                        return ActionType.PACKAGE_SCAN_INCIDENTAL;
                    }
                    break;
                case -1295198062:
                    if (strValue.equals("SAVE_CARD")) {
                        return ActionType.SAVE_CARD;
                    }
                    break;
                case -591494234:
                    if (strValue.equals("STOP_UPDATE")) {
                        return ActionType.STOP_UPDATE;
                    }
                    break;
                case -354006365:
                    if (strValue.equals("ROUTE_ASSIGNMENT")) {
                        return ActionType.ROUTE_ASSIGNMENT;
                    }
                    break;
                case -289398719:
                    if (strValue.equals("ITEM_VERIFICATION_UPDATE")) {
                        return ActionType.ITEM_VERIFICATION_UPDATE;
                    }
                    break;
                case -188499670:
                    if (strValue.equals("PVD_UPDATE")) {
                        return ActionType.PVD_UPDATE;
                    }
                    break;
                case -176483941:
                    if (strValue.equals("ITINERARY_ACKNOWLEDGMENT")) {
                        return ActionType.ITINERARY_ACKNOWLEDGMENT;
                    }
                    break;
                case -145720159:
                    if (strValue.equals("UPDATE_NOTIFICATION")) {
                        return ActionType.UPDATE_NOTIFICATION;
                    }
                    break;
                case 159361909:
                    if (strValue.equals("ITEM_UPDATE")) {
                        return ActionType.ITEM_UPDATE;
                    }
                    break;
                case 593957634:
                    if (strValue.equals("PACKAGE_UPDATE")) {
                        return ActionType.PACKAGE_UPDATE;
                    }
                    break;
                case 823865544:
                    if (strValue.equals("OFF_ROUTE_PACKAGE_UPDATE")) {
                        return ActionType.OFF_ROUTE_PACKAGE_UPDATE;
                    }
                    break;
                case 1067398266:
                    if (strValue.equals("DISPATCH")) {
                        return ActionType.DISPATCH;
                    }
                    break;
                case 1131396832:
                    if (strValue.equals("DRIVER_BREAK_UPDATE")) {
                        return ActionType.DRIVER_BREAK_UPDATE;
                    }
                    break;
                case 1285680388:
                    if (strValue.equals("ROUTE_ENDED")) {
                        return ActionType.ROUTE_ENDED;
                    }
                    break;
                case 1812800624:
                    if (strValue.equals("PICKUP_ASSIGNMENT")) {
                        return ActionType.PICKUP_ASSIGNMENT;
                    }
                    break;
                case 2131248981:
                    if (strValue.equals("CASH_UPDATE")) {
                        return ActionType.CASH_UPDATE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    ActionType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final ActionType forValue(String str) {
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
