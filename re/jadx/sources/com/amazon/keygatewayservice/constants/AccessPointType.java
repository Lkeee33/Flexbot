package com.amazon.keygatewayservice.constants;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointType.kt */
/* JADX INFO: loaded from: classes25.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0013\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0015"}, d2 = {"Lcom/amazon/keygatewayservice/constants/AccessPointType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "RINGTERCOMv1_R2O", "LEO_LITE", "STOP_FLOOR_ELEVATOR", "LEO", "RINGTERCOMv1", "VENDOR", "AVR", "PABBIT_LITE", "ILOQ_LOCKBOX", "CITIBOX_ACCESS", "toString", "Companion", "Adapter", "NebulaSDKCoralClients_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccessPointType {
    RINGTERCOMv1_R2O("RINGTERCOMv1_R2O"),
    LEO_LITE("LEO_LITE"),
    STOP_FLOOR_ELEVATOR("STOP_FLOOR_ELEVATOR"),
    LEO("LEO"),
    RINGTERCOMv1("RINGTERCOMv1"),
    VENDOR("VENDOR"),
    AVR("AVR"),
    PABBIT_LITE("PABBIT_LITE"),
    ILOQ_LOCKBOX("ILOQ_LOCKBOX"),
    CITIBOX_ACCESS("CITIBOX_ACCESS");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AccessPointType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/keygatewayservice/constants/AccessPointType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "<init>", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "NebulaSDKCoralClients_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<AccessPointType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public AccessPointType read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = AccessPointType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "nextString(...)");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, AccessPointType v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: AccessPointType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/keygatewayservice/constants/AccessPointType$Companion;", "", "<init>", "()V", "forValue", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "strValue", "", "NebulaSDKCoralClients_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final AccessPointType forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1766745784:
                    if (strValue.equals("VENDOR")) {
                        return AccessPointType.VENDOR;
                    }
                    break;
                case -1584834029:
                    if (strValue.equals("CITIBOX_ACCESS")) {
                        return AccessPointType.CITIBOX_ACCESS;
                    }
                    break;
                case -1525381801:
                    if (strValue.equals("LEO_LITE")) {
                        return AccessPointType.LEO_LITE;
                    }
                    break;
                case 65213:
                    if (strValue.equals("AVR")) {
                        return AccessPointType.AVR;
                    }
                    break;
                case 75254:
                    if (strValue.equals("LEO")) {
                        return AccessPointType.LEO;
                    }
                    break;
                case 975970353:
                    if (strValue.equals("PABBIT_LITE")) {
                        return AccessPointType.PABBIT_LITE;
                    }
                    break;
                case 1074307518:
                    if (strValue.equals("STOP_FLOOR_ELEVATOR")) {
                        return AccessPointType.STOP_FLOOR_ELEVATOR;
                    }
                    break;
                case 1367982683:
                    if (strValue.equals("RINGTERCOMv1_R2O")) {
                        return AccessPointType.RINGTERCOMv1_R2O;
                    }
                    break;
                case 1630307947:
                    if (strValue.equals("RINGTERCOMv1")) {
                        return AccessPointType.RINGTERCOMv1;
                    }
                    break;
                case 2104072358:
                    if (strValue.equals("ILOQ_LOCKBOX")) {
                        return AccessPointType.ILOQ_LOCKBOX;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    AccessPointType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final AccessPointType forValue(String str) {
        return INSTANCE.forValue(str);
    }

    public static EnumEntries<AccessPointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
