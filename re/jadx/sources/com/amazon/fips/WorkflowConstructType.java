package com.amazon.fips;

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

/* JADX INFO: compiled from: WorkflowConstructType.kt */
/* JADX INFO: loaded from: classes23.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b&\b\u0087\u0001\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002'(B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006)"}, d2 = {"Lcom/amazon/fips/WorkflowConstructType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "FORECASTED_VOLUME", "LOCKER_QR_CODE", "ADDRESS_HINT", "DOORSTEP_PICKUP_PRODUCT_DETAILS", "SMART_STOP", "ELOCKER_CHECKIN", "AMAZON_BUSINESS_SERVICE_RESTOCK", "LOCATION_IMAGERY", "FORWARD_NODE_INFO", "LOCATION_INFORMATION", "GARAGE_ACCESS", "DELEGATED_FULFILLMENT_IDS", "LABEL", "CUSTOMER_INSTRUCTIONS", "DELEGATED_SCANNABLE_IDS", "ASSOCIATE_LABEL", "CUSTOMER_DIRECTED_ID", "QUESTION_VERIFICATION", "CONTRACT_ID", "EXTRA_HAUL_PICKUP_VALIDATION_DOCUMENT", "ITEM_STATE", "ACCESS_POINT_ID", "TRANSFER_DISPATCH", "ORDER_ID", "DIVERTABLE", "EXTRA_HAUL_PICKUP", "EXPECTED_EXECUTORS", "AMAZON_BUSINESS_SERVICE_AUDIT", "STOP_NAVIGATION_CONTEXT", "PRODUCT_DETAILS_DOCUMENT", "REMOVE_PACKAGING", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum WorkflowConstructType {
    FORECASTED_VOLUME("FORECASTED_VOLUME"),
    LOCKER_QR_CODE("LOCKER_QR_CODE"),
    ADDRESS_HINT("ADDRESS_HINT"),
    DOORSTEP_PICKUP_PRODUCT_DETAILS("DOORSTEP_PICKUP_PRODUCT_DETAILS"),
    SMART_STOP("SMART_STOP"),
    ELOCKER_CHECKIN("ELOCKER_CHECKIN"),
    AMAZON_BUSINESS_SERVICE_RESTOCK("AMAZON_BUSINESS_SERVICE_RESTOCK"),
    LOCATION_IMAGERY("LOCATION_IMAGERY"),
    FORWARD_NODE_INFO("FORWARD_NODE_INFO"),
    LOCATION_INFORMATION("LOCATION_INFORMATION"),
    GARAGE_ACCESS("GARAGE_ACCESS"),
    DELEGATED_FULFILLMENT_IDS("DELEGATED_FULFILLMENT_IDS"),
    LABEL("LABEL"),
    CUSTOMER_INSTRUCTIONS("CUSTOMER_INSTRUCTIONS"),
    DELEGATED_SCANNABLE_IDS("DELEGATED_SCANNABLE_IDS"),
    ASSOCIATE_LABEL("ASSOCIATE_LABEL"),
    CUSTOMER_DIRECTED_ID("CUSTOMER_DIRECTED_ID"),
    QUESTION_VERIFICATION("QUESTION_VERIFICATION"),
    CONTRACT_ID("CONTRACT_ID"),
    EXTRA_HAUL_PICKUP_VALIDATION_DOCUMENT("EXTRA_HAUL_PICKUP_VALIDATION_DOCUMENT"),
    ITEM_STATE("ITEM_STATE"),
    ACCESS_POINT_ID("ACCESS_POINT_ID"),
    TRANSFER_DISPATCH("TRANSFER_DISPATCH"),
    ORDER_ID("ORDER_ID"),
    DIVERTABLE("DIVERTABLE"),
    EXTRA_HAUL_PICKUP("EXTRA_HAUL_PICKUP"),
    EXPECTED_EXECUTORS("EXPECTED_EXECUTORS"),
    AMAZON_BUSINESS_SERVICE_AUDIT("AMAZON_BUSINESS_SERVICE_AUDIT"),
    STOP_NAVIGATION_CONTEXT("STOP_NAVIGATION_CONTEXT"),
    PRODUCT_DETAILS_DOCUMENT("PRODUCT_DETAILS_DOCUMENT"),
    REMOVE_PACKAGING("REMOVE_PACKAGING");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: WorkflowConstructType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/fips/WorkflowConstructType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/fips/WorkflowConstructType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<WorkflowConstructType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public WorkflowConstructType read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = WorkflowConstructType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, WorkflowConstructType v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: WorkflowConstructType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/fips/WorkflowConstructType$Companion;", "", "()V", "forValue", "Lcom/amazon/fips/WorkflowConstructType;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final WorkflowConstructType forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1684198382:
                    if (strValue.equals("ADDRESS_HINT")) {
                        return WorkflowConstructType.ADDRESS_HINT;
                    }
                    break;
                case -1650778796:
                    if (strValue.equals("DOORSTEP_PICKUP_PRODUCT_DETAILS")) {
                        return WorkflowConstructType.DOORSTEP_PICKUP_PRODUCT_DETAILS;
                    }
                    break;
                case -1379288452:
                    if (strValue.equals("EXTRA_HAUL_PICKUP")) {
                        return WorkflowConstructType.EXTRA_HAUL_PICKUP;
                    }
                    break;
                case -1291240232:
                    if (strValue.equals("SMART_STOP")) {
                        return WorkflowConstructType.SMART_STOP;
                    }
                    break;
                case -1278960555:
                    if (strValue.equals("AMAZON_BUSINESS_SERVICE_RESTOCK")) {
                        return WorkflowConstructType.AMAZON_BUSINESS_SERVICE_RESTOCK;
                    }
                    break;
                case -1137035925:
                    if (strValue.equals("ELOCKER_CHECKIN")) {
                        return WorkflowConstructType.ELOCKER_CHECKIN;
                    }
                    break;
                case -1105019977:
                    if (strValue.equals("DELEGATED_FULFILLMENT_IDS")) {
                        return WorkflowConstructType.DELEGATED_FULFILLMENT_IDS;
                    }
                    break;
                case -625612834:
                    if (strValue.equals("EXTRA_HAUL_PICKUP_VALIDATION_DOCUMENT")) {
                        return WorkflowConstructType.EXTRA_HAUL_PICKUP_VALIDATION_DOCUMENT;
                    }
                    break;
                case -550778811:
                    if (strValue.equals("ITEM_STATE")) {
                        return WorkflowConstructType.ITEM_STATE;
                    }
                    break;
                case -479959664:
                    if (strValue.equals("DIVERTABLE")) {
                        return WorkflowConstructType.DIVERTABLE;
                    }
                    break;
                case -384172257:
                    if (strValue.equals("FORECASTED_VOLUME")) {
                        return WorkflowConstructType.FORECASTED_VOLUME;
                    }
                    break;
                case -348340122:
                    if (strValue.equals("CUSTOMER_INSTRUCTIONS")) {
                        return WorkflowConstructType.CUSTOMER_INSTRUCTIONS;
                    }
                    break;
                case -61796478:
                    if (strValue.equals("LOCATION_INFORMATION")) {
                        return WorkflowConstructType.LOCATION_INFORMATION;
                    }
                    break;
                case -8939631:
                    if (strValue.equals("CUSTOMER_DIRECTED_ID")) {
                        return WorkflowConstructType.CUSTOMER_DIRECTED_ID;
                    }
                    break;
                case 29555560:
                    if (strValue.equals("CONTRACT_ID")) {
                        return WorkflowConstructType.CONTRACT_ID;
                    }
                    break;
                case 72189652:
                    if (strValue.equals("LABEL")) {
                        return WorkflowConstructType.LABEL;
                    }
                    break;
                case 74601043:
                    if (strValue.equals("ASSOCIATE_LABEL")) {
                        return WorkflowConstructType.ASSOCIATE_LABEL;
                    }
                    break;
                case 86986108:
                    if (strValue.equals("GARAGE_ACCESS")) {
                        return WorkflowConstructType.GARAGE_ACCESS;
                    }
                    break;
                case 313133624:
                    if (strValue.equals("LOCATION_IMAGERY")) {
                        return WorkflowConstructType.LOCATION_IMAGERY;
                    }
                    break;
                case 416950253:
                    if (strValue.equals("AMAZON_BUSINESS_SERVICE_AUDIT")) {
                        return WorkflowConstructType.AMAZON_BUSINESS_SERVICE_AUDIT;
                    }
                    break;
                case 440205780:
                    if (strValue.equals("QUESTION_VERIFICATION")) {
                        return WorkflowConstructType.QUESTION_VERIFICATION;
                    }
                    break;
                case 853782449:
                    if (strValue.equals("FORWARD_NODE_INFO")) {
                        return WorkflowConstructType.FORWARD_NODE_INFO;
                    }
                    break;
                case 918008517:
                    if (strValue.equals("ACCESS_POINT_ID")) {
                        return WorkflowConstructType.ACCESS_POINT_ID;
                    }
                    break;
                case 1056701889:
                    if (strValue.equals("STOP_NAVIGATION_CONTEXT")) {
                        return WorkflowConstructType.STOP_NAVIGATION_CONTEXT;
                    }
                    break;
                case 1420070340:
                    if (strValue.equals("DELEGATED_SCANNABLE_IDS")) {
                        return WorkflowConstructType.DELEGATED_SCANNABLE_IDS;
                    }
                    break;
                case 1530076168:
                    if (strValue.equals("PRODUCT_DETAILS_DOCUMENT")) {
                        return WorkflowConstructType.PRODUCT_DETAILS_DOCUMENT;
                    }
                    break;
                case 1878816334:
                    if (strValue.equals("TRANSFER_DISPATCH")) {
                        return WorkflowConstructType.TRANSFER_DISPATCH;
                    }
                    break;
                case 1930787176:
                    if (strValue.equals("REMOVE_PACKAGING")) {
                        return WorkflowConstructType.REMOVE_PACKAGING;
                    }
                    break;
                case 2003590425:
                    if (strValue.equals("EXPECTED_EXECUTORS")) {
                        return WorkflowConstructType.EXPECTED_EXECUTORS;
                    }
                    break;
                case 2016962508:
                    if (strValue.equals("ORDER_ID")) {
                        return WorkflowConstructType.ORDER_ID;
                    }
                    break;
                case 2066528036:
                    if (strValue.equals("LOCKER_QR_CODE")) {
                        return WorkflowConstructType.LOCKER_QR_CODE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    WorkflowConstructType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final WorkflowConstructType forValue(String str) {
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
