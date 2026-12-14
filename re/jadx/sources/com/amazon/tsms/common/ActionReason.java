package com.amazon.tsms.common;

import com.amazon.rabbit.geofencemonitor.StationGeofenceMetricsDelegateImpl;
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

/* JADX INFO: compiled from: ActionReason.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0087\u0001\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0019\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001b"}, d2 = {"Lcom/amazon/tsms/common/ActionReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "ADD_LINKED_SESSION", "RESERVATION_END", "TRANSPORTER_INACTIVE_BEYOND_THRESHOLD", "MERGE", "SESSION_OVERRIDE", "CV_CHECK_IN", "WORK_START", "RESERVATION_CANCELLATION", "WORK_COMPLETE", "NO_MORE_TURNS", "UPDATE_CHECKS", "BLOCK_EXTENDED", "AUTO_START", StationGeofenceMetricsDelegateImpl.PAGE_LOADED_DISCHARGE, "DISPATCHER_DISCHARGE", "UTR_CANCEL", "TIMEOUT", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ActionReason {
    ADD_LINKED_SESSION("ADD_LINKED_SESSION"),
    RESERVATION_END("RESERVATION_END"),
    TRANSPORTER_INACTIVE_BEYOND_THRESHOLD("TRANSPORTER_INACTIVE_BEYOND_THRESHOLD"),
    MERGE("MERGE"),
    SESSION_OVERRIDE("SESSION_OVERRIDE"),
    CV_CHECK_IN("CV_CHECK_IN"),
    WORK_START("WORK_START"),
    RESERVATION_CANCELLATION("RESERVATION_CANCELLATION"),
    WORK_COMPLETE("WORK_COMPLETE"),
    NO_MORE_TURNS("NO_MORE_TURNS"),
    UPDATE_CHECKS("UPDATE_CHECKS"),
    BLOCK_EXTENDED("BLOCK_EXTENDED"),
    AUTO_START("AUTO_START"),
    DISCHARGE(StationGeofenceMetricsDelegateImpl.PAGE_LOADED_DISCHARGE),
    DISPATCHER_DISCHARGE("DISPATCHER_DISCHARGE"),
    UTR_CANCEL("UTR_CANCEL"),
    TIMEOUT("TIMEOUT");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: ActionReason.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/tsms/common/ActionReason$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/tsms/common/ActionReason;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<ActionReason> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ActionReason read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = ActionReason.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, ActionReason v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: ActionReason.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/tsms/common/ActionReason$Companion;", "", "()V", "forValue", "Lcom/amazon/tsms/common/ActionReason;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final ActionReason forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1741852120:
                    if (strValue.equals("CV_CHECK_IN")) {
                        return ActionReason.CV_CHECK_IN;
                    }
                    break;
                case -1636658014:
                    if (strValue.equals(StationGeofenceMetricsDelegateImpl.PAGE_LOADED_DISCHARGE)) {
                        return ActionReason.DISCHARGE;
                    }
                    break;
                case -1226575030:
                    if (strValue.equals("NO_MORE_TURNS")) {
                        return ActionReason.NO_MORE_TURNS;
                    }
                    break;
                case -1161335605:
                    if (strValue.equals("BLOCK_EXTENDED")) {
                        return ActionReason.BLOCK_EXTENDED;
                    }
                    break;
                case -1049692505:
                    if (strValue.equals("WORK_COMPLETE")) {
                        return ActionReason.WORK_COMPLETE;
                    }
                    break;
                case -804252811:
                    if (strValue.equals("SESSION_OVERRIDE")) {
                        return ActionReason.SESSION_OVERRIDE;
                    }
                    break;
                case -595928767:
                    if (strValue.equals("TIMEOUT")) {
                        return ActionReason.TIMEOUT;
                    }
                    break;
                case -362070879:
                    if (strValue.equals("UPDATE_CHECKS")) {
                        return ActionReason.UPDATE_CHECKS;
                    }
                    break;
                case 42441190:
                    if (strValue.equals("TRANSPORTER_INACTIVE_BEYOND_THRESHOLD")) {
                        return ActionReason.TRANSPORTER_INACTIVE_BEYOND_THRESHOLD;
                    }
                    break;
                case 73247768:
                    if (strValue.equals("MERGE")) {
                        return ActionReason.MERGE;
                    }
                    break;
                case 156165582:
                    if (strValue.equals("ADD_LINKED_SESSION")) {
                        return ActionReason.ADD_LINKED_SESSION;
                    }
                    break;
                case 220125878:
                    if (strValue.equals("RESERVATION_CANCELLATION")) {
                        return ActionReason.RESERVATION_CANCELLATION;
                    }
                    break;
                case 448311562:
                    if (strValue.equals("DISPATCHER_DISCHARGE")) {
                        return ActionReason.DISPATCHER_DISCHARGE;
                    }
                    break;
                case 544504486:
                    if (strValue.equals("UTR_CANCEL")) {
                        return ActionReason.UTR_CANCEL;
                    }
                    break;
                case 780754344:
                    if (strValue.equals("RESERVATION_END")) {
                        return ActionReason.RESERVATION_END;
                    }
                    break;
                case 847027604:
                    if (strValue.equals("WORK_START")) {
                        return ActionReason.WORK_START;
                    }
                    break;
                case 1361233330:
                    if (strValue.equals("AUTO_START")) {
                        return ActionReason.AUTO_START;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    ActionReason(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final ActionReason forValue(String str) {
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
