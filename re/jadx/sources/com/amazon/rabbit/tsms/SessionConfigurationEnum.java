package com.amazon.rabbit.tsms;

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

/* JADX INFO: compiled from: SessionConfigurationEnum.kt */
/* JADX INFO: loaded from: classes17.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0016\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionConfigurationEnum;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "REQUIRE_NFC_SCAN", "REQUIRE_ROUTE_SCAN", "PAIR_WITH_ADR_DRIVER", "REQUIRE_QR_SCAN", "ENABLE_MANUAL_DISPATCH", "REQUIRE_ID_VERIFICATION", "BLOCK_MANUAL_PICKUP", "ENABLE_AUTO_DISPATCH", "READY_TO_WORK", "PAIR_WITH_DRIVER", "PAIR_WITH_HELPER", "ROUTE_PICKUP_TASK_ENABLED", "REQUIRE_LINKED_CHECKIN", "PAIR_WITH_ADR_HELPER", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum SessionConfigurationEnum {
    REQUIRE_NFC_SCAN("REQUIRE_NFC_SCAN"),
    REQUIRE_ROUTE_SCAN("REQUIRE_ROUTE_SCAN"),
    PAIR_WITH_ADR_DRIVER("PAIR_WITH_ADR_DRIVER"),
    REQUIRE_QR_SCAN("REQUIRE_QR_SCAN"),
    ENABLE_MANUAL_DISPATCH("ENABLE_MANUAL_DISPATCH"),
    REQUIRE_ID_VERIFICATION("REQUIRE_ID_VERIFICATION"),
    BLOCK_MANUAL_PICKUP("BLOCK_MANUAL_PICKUP"),
    ENABLE_AUTO_DISPATCH("ENABLE_AUTO_DISPATCH"),
    READY_TO_WORK("READY_TO_WORK"),
    PAIR_WITH_DRIVER("PAIR_WITH_DRIVER"),
    PAIR_WITH_HELPER("PAIR_WITH_HELPER"),
    ROUTE_PICKUP_TASK_ENABLED("ROUTE_PICKUP_TASK_ENABLED"),
    REQUIRE_LINKED_CHECKIN("REQUIRE_LINKED_CHECKIN"),
    PAIR_WITH_ADR_HELPER("PAIR_WITH_ADR_HELPER");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: SessionConfigurationEnum.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionConfigurationEnum$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/tsms/SessionConfigurationEnum;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<SessionConfigurationEnum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public SessionConfigurationEnum read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = SessionConfigurationEnum.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, SessionConfigurationEnum v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: SessionConfigurationEnum.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionConfigurationEnum$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/tsms/SessionConfigurationEnum;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final SessionConfigurationEnum forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1666224244:
                    if (strValue.equals("PAIR_WITH_ADR_DRIVER")) {
                        return SessionConfigurationEnum.PAIR_WITH_ADR_DRIVER;
                    }
                    break;
                case -1563629806:
                    if (strValue.equals("PAIR_WITH_ADR_HELPER")) {
                        return SessionConfigurationEnum.PAIR_WITH_ADR_HELPER;
                    }
                    break;
                case -268537321:
                    if (strValue.equals("ENABLE_MANUAL_DISPATCH")) {
                        return SessionConfigurationEnum.ENABLE_MANUAL_DISPATCH;
                    }
                    break;
                case -16120780:
                    if (strValue.equals("ROUTE_PICKUP_TASK_ENABLED")) {
                        return SessionConfigurationEnum.ROUTE_PICKUP_TASK_ENABLED;
                    }
                    break;
                case 713365401:
                    if (strValue.equals("READY_TO_WORK")) {
                        return SessionConfigurationEnum.READY_TO_WORK;
                    }
                    break;
                case 838916060:
                    if (strValue.equals("PAIR_WITH_DRIVER")) {
                        return SessionConfigurationEnum.PAIR_WITH_DRIVER;
                    }
                    break;
                case 879147233:
                    if (strValue.equals("REQUIRE_QR_SCAN")) {
                        return SessionConfigurationEnum.REQUIRE_QR_SCAN;
                    }
                    break;
                case 941510498:
                    if (strValue.equals("PAIR_WITH_HELPER")) {
                        return SessionConfigurationEnum.PAIR_WITH_HELPER;
                    }
                    break;
                case 1048543777:
                    if (strValue.equals("REQUIRE_LINKED_CHECKIN")) {
                        return SessionConfigurationEnum.REQUIRE_LINKED_CHECKIN;
                    }
                    break;
                case 1230065859:
                    if (strValue.equals("BLOCK_MANUAL_PICKUP")) {
                        return SessionConfigurationEnum.BLOCK_MANUAL_PICKUP;
                    }
                    break;
                case 1292483525:
                    if (strValue.equals("REQUIRE_ID_VERIFICATION")) {
                        return SessionConfigurationEnum.REQUIRE_ID_VERIFICATION;
                    }
                    break;
                case 1619978765:
                    if (strValue.equals("REQUIRE_ROUTE_SCAN")) {
                        return SessionConfigurationEnum.REQUIRE_ROUTE_SCAN;
                    }
                    break;
                case 1847005006:
                    if (strValue.equals("ENABLE_AUTO_DISPATCH")) {
                        return SessionConfigurationEnum.ENABLE_AUTO_DISPATCH;
                    }
                    break;
                case 1995098731:
                    if (strValue.equals("REQUIRE_NFC_SCAN")) {
                        return SessionConfigurationEnum.REQUIRE_NFC_SCAN;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    SessionConfigurationEnum(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final SessionConfigurationEnum forValue(String str) {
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
