package com.amazon.omwarnoldservice;

import com.amazon.flex.scheduling.offers.offerexperience.TodayDashboardSnapshotSource;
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

/* JADX INFO: compiled from: ProviderReservationStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u000f\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0011"}, d2 = {"Lcom/amazon/omwarnoldservice/ProviderReservationStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "CANCELLED_BY_REQUESTER", TodayDashboardSnapshotSource.SUBSTITUTED, "PENDING", "CANCELLED_BY_PROVIDER", TodayDashboardSnapshotSource.SCHEDULED, "REFUSED", "REPLACED", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum ProviderReservationStatus {
    CANCELLED_BY_REQUESTER("CANCELLED_BY_REQUESTER"),
    SUBSTITUTED(TodayDashboardSnapshotSource.SUBSTITUTED),
    PENDING("PENDING"),
    CANCELLED_BY_PROVIDER("CANCELLED_BY_PROVIDER"),
    SCHEDULED(TodayDashboardSnapshotSource.SCHEDULED),
    REFUSED("REFUSED"),
    REPLACED("REPLACED");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: ProviderReservationStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/omwarnoldservice/ProviderReservationStatus$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/omwarnoldservice/ProviderReservationStatus;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<ProviderReservationStatus> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public ProviderReservationStatus read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = ProviderReservationStatus.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, ProviderReservationStatus v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: ProviderReservationStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/omwarnoldservice/ProviderReservationStatus$Companion;", "", "()V", "forValue", "Lcom/amazon/omwarnoldservice/ProviderReservationStatus;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final ProviderReservationStatus forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1669082995:
                    if (strValue.equals(TodayDashboardSnapshotSource.SCHEDULED)) {
                        return ProviderReservationStatus.SCHEDULED;
                    }
                    break;
                case -1552166462:
                    if (strValue.equals("CANCELLED_BY_REQUESTER")) {
                        return ProviderReservationStatus.CANCELLED_BY_REQUESTER;
                    }
                    break;
                case -90118453:
                    if (strValue.equals("CANCELLED_BY_PROVIDER")) {
                        return ProviderReservationStatus.CANCELLED_BY_PROVIDER;
                    }
                    break;
                case 35394935:
                    if (strValue.equals("PENDING")) {
                        return ProviderReservationStatus.PENDING;
                    }
                    break;
                case 352293936:
                    if (strValue.equals("REPLACED")) {
                        return ProviderReservationStatus.REPLACED;
                    }
                    break;
                case 655590122:
                    if (strValue.equals(TodayDashboardSnapshotSource.SUBSTITUTED)) {
                        return ProviderReservationStatus.SUBSTITUTED;
                    }
                    break;
                case 1803529904:
                    if (strValue.equals("REFUSED")) {
                        return ProviderReservationStatus.REFUSED;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    ProviderReservationStatus(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final ProviderReservationStatus forValue(String str) {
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
