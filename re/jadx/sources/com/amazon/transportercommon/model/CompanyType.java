package com.amazon.transportercommon.model;

import com.amazon.geospatial.offline.ItineraryDownloadPriorityKt;
import com.amazon.rabbit.geostudio.gateway.RabbitIncidentContextProvider;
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

/* JADX INFO: compiled from: CompanyType.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0011\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/amazon/transportercommon/model/CompanyType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE, "ATLAS", "CSP", "MFN_SELLER", "IHS_STORE", RabbitIncidentContextProvider.NOT_SET, "SMP", "MM_CARRIER", "DSP_SUB", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum CompanyType {
    DSP(ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE),
    ATLAS("ATLAS"),
    CSP("CSP"),
    MFN_SELLER("MFN_SELLER"),
    IHS_STORE("IHS_STORE"),
    NOT_SET(RabbitIncidentContextProvider.NOT_SET),
    SMP("SMP"),
    MM_CARRIER("MM_CARRIER"),
    DSP_SUB("DSP_SUB");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: CompanyType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transportercommon/model/CompanyType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transportercommon/model/CompanyType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<CompanyType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public CompanyType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = CompanyType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, CompanyType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: CompanyType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transportercommon/model/CompanyType$Companion;", "", "()V", "forValue", "Lcom/amazon/transportercommon/model/CompanyType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final CompanyType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1621245310:
                    if (strValue.equals("DSP_SUB")) {
                        return CompanyType.DSP_SUB;
                    }
                    break;
                case -1446966090:
                    if (strValue.equals(RabbitIncidentContextProvider.NOT_SET)) {
                        return CompanyType.NOT_SET;
                    }
                    break;
                case -563393239:
                    if (strValue.equals("MFN_SELLER")) {
                        return CompanyType.MFN_SELLER;
                    }
                    break;
                case -351110343:
                    if (strValue.equals("MM_CARRIER")) {
                        return CompanyType.MM_CARRIER;
                    }
                    break;
                case 67040:
                    if (strValue.equals("CSP")) {
                        return CompanyType.CSP;
                    }
                    break;
                case 68001:
                    if (strValue.equals(ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE)) {
                        return CompanyType.DSP;
                    }
                    break;
                case 82230:
                    if (strValue.equals("SMP")) {
                        return CompanyType.SMP;
                    }
                    break;
                case 62606443:
                    if (strValue.equals("ATLAS")) {
                        return CompanyType.ATLAS;
                    }
                    break;
                case 1280499670:
                    if (strValue.equals("IHS_STORE")) {
                        return CompanyType.IHS_STORE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    CompanyType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final CompanyType forValue(String str) {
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
