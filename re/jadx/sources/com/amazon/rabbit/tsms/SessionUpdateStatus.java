package com.amazon.rabbit.tsms;

import com.amazon.rabbit.android.thirdpartylockers.model.hes.HesValidateErrorCode;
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

/* JADX INFO: compiled from: SessionUpdateStatus.kt */
/* JADX INFO: loaded from: classes17.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0014\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionUpdateStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "INVALID_URL", "GENERIC_FAILURE", "UNMATCH_LOCATION", "SUCCESS", HesValidateErrorCode.INVALID_QR_CODE, "LATE_CHECK_IN", "TAMPER_DETECTED", "INACTIVE_DEVICE", "FAILURE_PENDING_PACKAGES", "YARD_CLOSED", "TIMESTAMP_OUT_OF_BOUNDS", "INCORRECT_LOCATION", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum SessionUpdateStatus {
    INVALID_URL("INVALID_URL"),
    GENERIC_FAILURE("GENERIC_FAILURE"),
    UNMATCH_LOCATION("UNMATCH_LOCATION"),
    SUCCESS("SUCCESS"),
    INVALID_QR_CODE(HesValidateErrorCode.INVALID_QR_CODE),
    LATE_CHECK_IN("LATE_CHECK_IN"),
    TAMPER_DETECTED("TAMPER_DETECTED"),
    INACTIVE_DEVICE("INACTIVE_DEVICE"),
    FAILURE_PENDING_PACKAGES("FAILURE_PENDING_PACKAGES"),
    YARD_CLOSED("YARD_CLOSED"),
    TIMESTAMP_OUT_OF_BOUNDS("TIMESTAMP_OUT_OF_BOUNDS"),
    INCORRECT_LOCATION("INCORRECT_LOCATION");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: SessionUpdateStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionUpdateStatus$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/tsms/SessionUpdateStatus;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<SessionUpdateStatus> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public SessionUpdateStatus read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = SessionUpdateStatus.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, SessionUpdateStatus v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: SessionUpdateStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/tsms/SessionUpdateStatus$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/tsms/SessionUpdateStatus;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final SessionUpdateStatus forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1653935128:
                    if (strValue.equals("UNMATCH_LOCATION")) {
                        return SessionUpdateStatus.UNMATCH_LOCATION;
                    }
                    break;
                case -1627922717:
                    if (strValue.equals(HesValidateErrorCode.INVALID_QR_CODE)) {
                        return SessionUpdateStatus.INVALID_QR_CODE;
                    }
                    break;
                case -1149187101:
                    if (strValue.equals("SUCCESS")) {
                        return SessionUpdateStatus.SUCCESS;
                    }
                    break;
                case -840150268:
                    if (strValue.equals("TAMPER_DETECTED")) {
                        return SessionUpdateStatus.TAMPER_DETECTED;
                    }
                    break;
                case -134469103:
                    if (strValue.equals("YARD_CLOSED")) {
                        return SessionUpdateStatus.YARD_CLOSED;
                    }
                    break;
                case -59711697:
                    if (strValue.equals("INCORRECT_LOCATION")) {
                        return SessionUpdateStatus.INCORRECT_LOCATION;
                    }
                    break;
                case 92125525:
                    if (strValue.equals("LATE_CHECK_IN")) {
                        return SessionUpdateStatus.LATE_CHECK_IN;
                    }
                    break;
                case 517373162:
                    if (strValue.equals("FAILURE_PENDING_PACKAGES")) {
                        return SessionUpdateStatus.FAILURE_PENDING_PACKAGES;
                    }
                    break;
                case 706892514:
                    if (strValue.equals("GENERIC_FAILURE")) {
                        return SessionUpdateStatus.GENERIC_FAILURE;
                    }
                    break;
                case 1056775875:
                    if (strValue.equals("TIMESTAMP_OUT_OF_BOUNDS")) {
                        return SessionUpdateStatus.TIMESTAMP_OUT_OF_BOUNDS;
                    }
                    break;
                case 1201091303:
                    if (strValue.equals("INVALID_URL")) {
                        return SessionUpdateStatus.INVALID_URL;
                    }
                    break;
                case 1879049386:
                    if (strValue.equals("INACTIVE_DEVICE")) {
                        return SessionUpdateStatus.INACTIVE_DEVICE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    SessionUpdateStatus(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final SessionUpdateStatus forValue(String str) {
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
