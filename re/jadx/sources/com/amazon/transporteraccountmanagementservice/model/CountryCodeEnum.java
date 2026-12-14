package com.amazon.transporteraccountmanagementservice.model;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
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

/* JADX INFO: compiled from: CountryCodeEnum.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0014\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/CountryCodeEnum;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "DE", "SG", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "UK", "JP", "IT", "CN", "MX", "FR", "US", "CA", "ES", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum CountryCodeEnum {
    DE("DE"),
    SG("SG"),
    IN(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE),
    UK("UK"),
    JP("JP"),
    IT("IT"),
    CN("CN"),
    MX("MX"),
    FR("FR"),
    US("US"),
    CA("CA"),
    ES("ES");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: CountryCodeEnum.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/CountryCodeEnum$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transporteraccountmanagementservice/model/CountryCodeEnum;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<CountryCodeEnum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public CountryCodeEnum read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = CountryCodeEnum.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, CountryCodeEnum v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: CountryCodeEnum.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transporteraccountmanagementservice/model/CountryCodeEnum$Companion;", "", "()V", "forValue", "Lcom/amazon/transporteraccountmanagementservice/model/CountryCodeEnum;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final CountryCodeEnum forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case 2142:
                    if (strValue.equals("CA")) {
                        return CountryCodeEnum.CA;
                    }
                    break;
                case 2155:
                    if (strValue.equals("CN")) {
                        return CountryCodeEnum.CN;
                    }
                    break;
                case 2177:
                    if (strValue.equals("DE")) {
                        return CountryCodeEnum.DE;
                    }
                    break;
                case 2222:
                    if (strValue.equals("ES")) {
                        return CountryCodeEnum.ES;
                    }
                    break;
                case 2252:
                    if (strValue.equals("FR")) {
                        return CountryCodeEnum.FR;
                    }
                    break;
                case 2341:
                    if (strValue.equals(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE)) {
                        return CountryCodeEnum.IN;
                    }
                    break;
                case 2347:
                    if (strValue.equals("IT")) {
                        return CountryCodeEnum.IT;
                    }
                    break;
                case 2374:
                    if (strValue.equals("JP")) {
                        return CountryCodeEnum.JP;
                    }
                    break;
                case 2475:
                    if (strValue.equals("MX")) {
                        return CountryCodeEnum.MX;
                    }
                    break;
                case 2644:
                    if (strValue.equals("SG")) {
                        return CountryCodeEnum.SG;
                    }
                    break;
                case 2710:
                    if (strValue.equals("UK")) {
                        return CountryCodeEnum.UK;
                    }
                    break;
                case 2718:
                    if (strValue.equals("US")) {
                        return CountryCodeEnum.US;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    CountryCodeEnum(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final CountryCodeEnum forValue(String str) {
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
