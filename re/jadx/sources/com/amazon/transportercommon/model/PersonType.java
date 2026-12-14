package com.amazon.transportercommon.model;

import com.amazon.geospatial.offline.ItineraryDownloadPriorityKt;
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

/* JADX INFO: compiled from: PersonType.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0016\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0018"}, d2 = {"Lcom/amazon/transportercommon/model/PersonType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE, "CDA", "MFN_DA", "IHS_SO", "VAS_TECHNICIAN", "SCOUT", "MM_CARRIER_DA", "MA", "IHS_SA", "MM_CARRIER_DSP", "SMP", "DRONE", "DA", "MFN_DSP", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum PersonType {
    DSP(ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE),
    CDA("CDA"),
    MFN_DA("MFN_DA"),
    IHS_SO("IHS_SO"),
    VAS_TECHNICIAN("VAS_TECHNICIAN"),
    SCOUT("SCOUT"),
    MM_CARRIER_DA("MM_CARRIER_DA"),
    MA("MA"),
    IHS_SA("IHS_SA"),
    MM_CARRIER_DSP("MM_CARRIER_DSP"),
    SMP("SMP"),
    DRONE("DRONE"),
    DA("DA"),
    MFN_DSP("MFN_DSP");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: PersonType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transportercommon/model/PersonType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transportercommon/model/PersonType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<PersonType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public PersonType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = PersonType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, PersonType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: PersonType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transportercommon/model/PersonType$Companion;", "", "()V", "forValue", "Lcom/amazon/transportercommon/model/PersonType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final PersonType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -2135979175:
                    if (strValue.equals("IHS_SA")) {
                        return PersonType.IHS_SA;
                    }
                    break;
                case -2135979161:
                    if (strValue.equals("IHS_SO")) {
                        return PersonType.IHS_SO;
                    }
                    break;
                case -2023459033:
                    if (strValue.equals("MFN_DA")) {
                        return PersonType.MFN_DA;
                    }
                    break;
                case -1682769085:
                    if (strValue.equals("MM_CARRIER_DA")) {
                        return PersonType.MM_CARRIER_DA;
                    }
                    break;
                case -626233445:
                    if (strValue.equals("MM_CARRIER_DSP")) {
                        return PersonType.MM_CARRIER_DSP;
                    }
                    break;
                case -407500037:
                    if (strValue.equals("VAS_TECHNICIAN")) {
                        return PersonType.VAS_TECHNICIAN;
                    }
                    break;
                case 2173:
                    if (strValue.equals("DA")) {
                        return PersonType.DA;
                    }
                    break;
                case 2452:
                    if (strValue.equals("MA")) {
                        return PersonType.MA;
                    }
                    break;
                case 66560:
                    if (strValue.equals("CDA")) {
                        return PersonType.CDA;
                    }
                    break;
                case 68001:
                    if (strValue.equals(ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE)) {
                        return PersonType.DSP;
                    }
                    break;
                case 82230:
                    if (strValue.equals("SMP")) {
                        return PersonType.SMP;
                    }
                    break;
                case 65320696:
                    if (strValue.equals("DRONE")) {
                        return PersonType.DRONE;
                    }
                    break;
                case 78726878:
                    if (strValue.equals("SCOUT")) {
                        return PersonType.SCOUT;
                    }
                    break;
                case 1697280055:
                    if (strValue.equals("MFN_DSP")) {
                        return PersonType.MFN_DSP;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    PersonType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final PersonType forValue(String str) {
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
