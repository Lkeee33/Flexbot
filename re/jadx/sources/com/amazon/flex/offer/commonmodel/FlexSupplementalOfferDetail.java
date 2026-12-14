package com.amazon.flex.offer.commonmodel;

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

/* JADX INFO: compiled from: FlexSupplementalOfferDetail.kt */
/* JADX INFO: loaded from: classes23.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u000e\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/FlexSupplementalOfferDetail;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "ESTIMATED_ROUTE_DISTANCE_RANGE", "HISTORICAL_ROUTE_DISTANCE_RANGE", "STATION_ACCESSIBILITY_INFORMATION", "POTENTIAL_DELIVERY_ZIPCODES", "MAX_PACKAGE_WEIGHT_AND_DIMENSIONS", "BUSINESS_STOPS", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum FlexSupplementalOfferDetail {
    ESTIMATED_ROUTE_DISTANCE_RANGE("ESTIMATED_ROUTE_DISTANCE_RANGE"),
    HISTORICAL_ROUTE_DISTANCE_RANGE("HISTORICAL_ROUTE_DISTANCE_RANGE"),
    STATION_ACCESSIBILITY_INFORMATION("STATION_ACCESSIBILITY_INFORMATION"),
    POTENTIAL_DELIVERY_ZIPCODES("POTENTIAL_DELIVERY_ZIPCODES"),
    MAX_PACKAGE_WEIGHT_AND_DIMENSIONS("MAX_PACKAGE_WEIGHT_AND_DIMENSIONS"),
    BUSINESS_STOPS("BUSINESS_STOPS");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: FlexSupplementalOfferDetail.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/FlexSupplementalOfferDetail$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/flex/offer/commonmodel/FlexSupplementalOfferDetail;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<FlexSupplementalOfferDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public FlexSupplementalOfferDetail read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = FlexSupplementalOfferDetail.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, FlexSupplementalOfferDetail v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: FlexSupplementalOfferDetail.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/flex/offer/commonmodel/FlexSupplementalOfferDetail$Companion;", "", "()V", "forValue", "Lcom/amazon/flex/offer/commonmodel/FlexSupplementalOfferDetail;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final FlexSupplementalOfferDetail forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case 260695422:
                    if (strValue.equals("HISTORICAL_ROUTE_DISTANCE_RANGE")) {
                        return FlexSupplementalOfferDetail.HISTORICAL_ROUTE_DISTANCE_RANGE;
                    }
                    break;
                case 1009107855:
                    if (strValue.equals("POTENTIAL_DELIVERY_ZIPCODES")) {
                        return FlexSupplementalOfferDetail.POTENTIAL_DELIVERY_ZIPCODES;
                    }
                    break;
                case 1087193938:
                    if (strValue.equals("BUSINESS_STOPS")) {
                        return FlexSupplementalOfferDetail.BUSINESS_STOPS;
                    }
                    break;
                case 1249255144:
                    if (strValue.equals("MAX_PACKAGE_WEIGHT_AND_DIMENSIONS")) {
                        return FlexSupplementalOfferDetail.MAX_PACKAGE_WEIGHT_AND_DIMENSIONS;
                    }
                    break;
                case 1500153196:
                    if (strValue.equals("ESTIMATED_ROUTE_DISTANCE_RANGE")) {
                        return FlexSupplementalOfferDetail.ESTIMATED_ROUTE_DISTANCE_RANGE;
                    }
                    break;
                case 1733976080:
                    if (strValue.equals("STATION_ACCESSIBILITY_INFORMATION")) {
                        return FlexSupplementalOfferDetail.STATION_ACCESSIBILITY_INFORMATION;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    FlexSupplementalOfferDetail(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final FlexSupplementalOfferDetail forValue(String str) {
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
