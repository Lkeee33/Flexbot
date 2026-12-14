package com.amazon.transcommunication;

import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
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

/* JADX INFO: compiled from: CallMetadataType.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\u0001\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0012\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0014"}, d2 = {"Lcom/amazon/transcommunication/CallMetadataType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "TR_IDS", "EXTERNAL_ACCOUNT_ID", "TRANSPORTER_IP_ADDRESS", "CUSTOMER_DIRECTED_ID", "TR_ID", "EXTERNAL_REFERENCE_ID", "SCANNABLE_ID", JourneyIdentitySnapshotProvider.KEY_SERVICE_AREA_ID, "TASK_ID", "ADDRESS_ID", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum CallMetadataType {
    TR_IDS(LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA),
    EXTERNAL_ACCOUNT_ID("externalAccountId"),
    TRANSPORTER_IP_ADDRESS("transporterIpAddress"),
    CUSTOMER_DIRECTED_ID(ExecutionEventDaoConstants.COLUMN_CUSTOMER_DIRECTED_ID),
    TR_ID("trId"),
    EXTERNAL_REFERENCE_ID("externalReferenceId"),
    SCANNABLE_ID("scannableId"),
    SERVICE_AREA_ID(ShipperContainerMessagePayload.SERVICE_AREA_ID),
    TASK_ID("taskId"),
    ADDRESS_ID("addressId");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: CallMetadataType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/transcommunication/CallMetadataType$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/transcommunication/CallMetadataType;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<CallMetadataType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public CallMetadataType read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = CallMetadataType.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, CallMetadataType v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: CallMetadataType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/transcommunication/CallMetadataType$Companion;", "", "()V", "forValue", "Lcom/amazon/transcommunication/CallMetadataType;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final CallMetadataType forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1847752474:
                    if (strValue.equals("scannableId")) {
                        return CallMetadataType.SCANNABLE_ID;
                    }
                    break;
                case -880873088:
                    if (strValue.equals("taskId")) {
                        return CallMetadataType.TASK_ID;
                    }
                    break;
                case -433379077:
                    if (strValue.equals("externalReferenceId")) {
                        return CallMetadataType.EXTERNAL_REFERENCE_ID;
                    }
                    break;
                case 3567673:
                    if (strValue.equals("trId")) {
                        return CallMetadataType.TR_ID;
                    }
                    break;
                case 110597978:
                    if (strValue.equals(LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA)) {
                        return CallMetadataType.TR_IDS;
                    }
                    break;
                case 874543151:
                    if (strValue.equals("addressId")) {
                        return CallMetadataType.ADDRESS_ID;
                    }
                    break;
                case 1175619585:
                    if (strValue.equals(ExecutionEventDaoConstants.COLUMN_CUSTOMER_DIRECTED_ID)) {
                        return CallMetadataType.CUSTOMER_DIRECTED_ID;
                    }
                    break;
                case 1439074263:
                    if (strValue.equals("transporterIpAddress")) {
                        return CallMetadataType.TRANSPORTER_IP_ADDRESS;
                    }
                    break;
                case 1711276445:
                    if (strValue.equals(ShipperContainerMessagePayload.SERVICE_AREA_ID)) {
                        return CallMetadataType.SERVICE_AREA_ID;
                    }
                    break;
                case 1814989981:
                    if (strValue.equals("externalAccountId")) {
                        return CallMetadataType.EXTERNAL_ACCOUNT_ID;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    CallMetadataType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final CallMetadataType forValue(String str) {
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
