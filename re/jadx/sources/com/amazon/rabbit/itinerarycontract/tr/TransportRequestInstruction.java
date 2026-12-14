package com.amazon.rabbit.itinerarycontract.tr;

import com.amazon.rabbit.android.metrics.EnumMetricsUtil;
import com.amazon.transportstops.model.TransportVectorInstruction;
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

/* JADX INFO: compiled from: TransportRequestInstruction.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\b\u0087\u0001\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002)*B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportRequestInstruction;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "AUDIT", "PARTIAL_REJECT", TransportVectorInstruction.SECURE_DELIVERY_VEHICLE, "SUPPRESS_ITEM_REJECT_OPTIONS", "OPEN_BOX_DELIVERY", "NONSCANNABLE", "RESTOCK", "REQUIRE_SIGNATURE", TransportVectorInstruction.REQUIRE_ATTENDANT, "EDV_VERIFY_BAG_ID", "DELIVER_TO_NON_AMAZON_LOCKER", "TAKE_PHOTO_OF_DELIVERY", "EXCHANGE", "REQUIRE_REJECT_CONFIRMATION", TransportVectorInstruction.SECURE_DELIVERY, "VALUE_COMMENSURATE_ELIGIBLE", "DISPATCH", "DELIVER_TO_LOCKER", "OVERRIDE_GEOFENCE", "SECURE_DELIVERY_ELIGIBLE", "REQUIRE_RECIPIENT_NAME", "CASH_ON_DELIVERY", "DELIVER_TO_STORE", "ENHANCED_DELIVERY_VERIFICATION", "DELIVER_TO_DDU", "DELIVER_TO_HUB", TransportVectorInstruction.VERIFY_AGE, "BOTTLE_DEPOSIT", "DELIVER_TO_PICKUP_POINT", "UNKNOWN", "TRANSFER_AT_ANCHOR_POINT", "REMOVE_PACKAGING", "DELIVER_TO_SHARED_DELIVERY_PLACE", "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum TransportRequestInstruction {
    AUDIT("AUDIT"),
    PARTIAL_REJECT("PARTIAL_REJECT"),
    SECURE_DELIVERY_VEHICLE(TransportVectorInstruction.SECURE_DELIVERY_VEHICLE),
    SUPPRESS_ITEM_REJECT_OPTIONS("SUPPRESS_ITEM_REJECT_OPTIONS"),
    OPEN_BOX_DELIVERY("OPEN_BOX_DELIVERY"),
    NONSCANNABLE("NONSCANNABLE"),
    RESTOCK("RESTOCK"),
    REQUIRE_SIGNATURE("REQUIRE_SIGNATURE"),
    REQUIRE_ATTENDANT(TransportVectorInstruction.REQUIRE_ATTENDANT),
    EDV_VERIFY_BAG_ID("EDV_VERIFY_BAG_ID"),
    DELIVER_TO_NON_AMAZON_LOCKER("DELIVER_TO_NON_AMAZON_LOCKER"),
    TAKE_PHOTO_OF_DELIVERY("TAKE_PHOTO_OF_DELIVERY"),
    EXCHANGE("EXCHANGE"),
    REQUIRE_REJECT_CONFIRMATION("REQUIRE_REJECT_CONFIRMATION"),
    SECURE_DELIVERY(TransportVectorInstruction.SECURE_DELIVERY),
    VALUE_COMMENSURATE_ELIGIBLE("VALUE_COMMENSURATE_ELIGIBLE"),
    DISPATCH("DISPATCH"),
    DELIVER_TO_LOCKER("DELIVER_TO_LOCKER"),
    OVERRIDE_GEOFENCE("OVERRIDE_GEOFENCE"),
    SECURE_DELIVERY_ELIGIBLE("SECURE_DELIVERY_ELIGIBLE"),
    REQUIRE_RECIPIENT_NAME("REQUIRE_RECIPIENT_NAME"),
    CASH_ON_DELIVERY("CASH_ON_DELIVERY"),
    DELIVER_TO_STORE("DELIVER_TO_STORE"),
    ENHANCED_DELIVERY_VERIFICATION("ENHANCED_DELIVERY_VERIFICATION"),
    DELIVER_TO_DDU("DELIVER_TO_DDU"),
    DELIVER_TO_HUB("DELIVER_TO_HUB"),
    VERIFY_AGE(TransportVectorInstruction.VERIFY_AGE),
    BOTTLE_DEPOSIT("BOTTLE_DEPOSIT"),
    DELIVER_TO_PICKUP_POINT("DELIVER_TO_PICKUP_POINT"),
    UNKNOWN("UNKNOWN"),
    TRANSFER_AT_ANCHOR_POINT("TRANSFER_AT_ANCHOR_POINT"),
    REMOVE_PACKAGING("REMOVE_PACKAGING"),
    DELIVER_TO_SHARED_DELIVERY_PLACE("DELIVER_TO_SHARED_DELIVERY_PLACE");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TransportRequestInstruction.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportRequestInstruction$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportRequestInstruction;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<TransportRequestInstruction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public TransportRequestInstruction read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = TransportRequestInstruction.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, TransportRequestInstruction v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: TransportRequestInstruction.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/TransportRequestInstruction$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportRequestInstruction;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final TransportRequestInstruction forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -2069099701:
                    if (strValue.equals("REQUIRE_RECIPIENT_NAME")) {
                        return TransportRequestInstruction.REQUIRE_RECIPIENT_NAME;
                    }
                    break;
                case -2001128309:
                    if (strValue.equals("DELIVER_TO_DDU")) {
                        return TransportRequestInstruction.DELIVER_TO_DDU;
                    }
                    break;
                case -2001123957:
                    if (strValue.equals("DELIVER_TO_HUB")) {
                        return TransportRequestInstruction.DELIVER_TO_HUB;
                    }
                    break;
                case -1899212675:
                    if (strValue.equals("ENHANCED_DELIVERY_VERIFICATION")) {
                        return TransportRequestInstruction.ENHANCED_DELIVERY_VERIFICATION;
                    }
                    break;
                case -1522565597:
                    if (strValue.equals("EXCHANGE")) {
                        return TransportRequestInstruction.EXCHANGE;
                    }
                    break;
                case -1427369737:
                    if (strValue.equals("TAKE_PHOTO_OF_DELIVERY")) {
                        return TransportRequestInstruction.TAKE_PHOTO_OF_DELIVERY;
                    }
                    break;
                case -1228654942:
                    if (strValue.equals("DELIVER_TO_LOCKER")) {
                        return TransportRequestInstruction.DELIVER_TO_LOCKER;
                    }
                    break;
                case -952913659:
                    if (strValue.equals("BOTTLE_DEPOSIT")) {
                        return TransportRequestInstruction.BOTTLE_DEPOSIT;
                    }
                    break;
                case -895124664:
                    if (strValue.equals("CASH_ON_DELIVERY")) {
                        return TransportRequestInstruction.CASH_ON_DELIVERY;
                    }
                    break;
                case -855871427:
                    if (strValue.equals("PARTIAL_REJECT")) {
                        return TransportRequestInstruction.PARTIAL_REJECT;
                    }
                    break;
                case -766793335:
                    if (strValue.equals(TransportVectorInstruction.SECURE_DELIVERY_VEHICLE)) {
                        return TransportRequestInstruction.SECURE_DELIVERY_VEHICLE;
                    }
                    break;
                case -629807469:
                    if (strValue.equals("OVERRIDE_GEOFENCE")) {
                        return TransportRequestInstruction.OVERRIDE_GEOFENCE;
                    }
                    break;
                case -546651111:
                    if (strValue.equals(TransportVectorInstruction.VERIFY_AGE)) {
                        return TransportRequestInstruction.VERIFY_AGE;
                    }
                    break;
                case -471121293:
                    if (strValue.equals(TransportVectorInstruction.REQUIRE_ATTENDANT)) {
                        return TransportRequestInstruction.REQUIRE_ATTENDANT;
                    }
                    break;
                case -346135620:
                    if (strValue.equals(TransportVectorInstruction.SECURE_DELIVERY)) {
                        return TransportRequestInstruction.SECURE_DELIVERY;
                    }
                    break;
                case -215252418:
                    if (strValue.equals("NONSCANNABLE")) {
                        return TransportRequestInstruction.NONSCANNABLE;
                    }
                    break;
                case -194509648:
                    if (strValue.equals("EDV_VERIFY_BAG_ID")) {
                        return TransportRequestInstruction.EDV_VERIFY_BAG_ID;
                    }
                    break;
                case -95505929:
                    if (strValue.equals("DELIVER_TO_PICKUP_POINT")) {
                        return TransportRequestInstruction.DELIVER_TO_PICKUP_POINT;
                    }
                    break;
                case -3169833:
                    if (strValue.equals("DELIVER_TO_NON_AMAZON_LOCKER")) {
                        return TransportRequestInstruction.DELIVER_TO_NON_AMAZON_LOCKER;
                    }
                    break;
                case 62628795:
                    if (strValue.equals("AUDIT")) {
                        return TransportRequestInstruction.AUDIT;
                    }
                    break;
                case 85748474:
                    if (strValue.equals("SECURE_DELIVERY_ELIGIBLE")) {
                        return TransportRequestInstruction.SECURE_DELIVERY_ELIGIBLE;
                    }
                    break;
                case 332565292:
                    if (strValue.equals("DELIVER_TO_SHARED_DELIVERY_PLACE")) {
                        return TransportRequestInstruction.DELIVER_TO_SHARED_DELIVERY_PLACE;
                    }
                    break;
                case 419092187:
                    if (strValue.equals("REQUIRE_REJECT_CONFIRMATION")) {
                        return TransportRequestInstruction.REQUIRE_REJECT_CONFIRMATION;
                    }
                    break;
                case 433141802:
                    if (strValue.equals("UNKNOWN")) {
                        return TransportRequestInstruction.UNKNOWN;
                    }
                    break;
                case 844419441:
                    if (strValue.equals("VALUE_COMMENSURATE_ELIGIBLE")) {
                        return TransportRequestInstruction.VALUE_COMMENSURATE_ELIGIBLE;
                    }
                    break;
                case 956898846:
                    if (strValue.equals("REQUIRE_SIGNATURE")) {
                        return TransportRequestInstruction.REQUIRE_SIGNATURE;
                    }
                    break;
                case 991313885:
                    if (strValue.equals("OPEN_BOX_DELIVERY")) {
                        return TransportRequestInstruction.OPEN_BOX_DELIVERY;
                    }
                    break;
                case 1067398266:
                    if (strValue.equals("DISPATCH")) {
                        return TransportRequestInstruction.DISPATCH;
                    }
                    break;
                case 1075369975:
                    if (strValue.equals("DELIVER_TO_STORE")) {
                        return TransportRequestInstruction.DELIVER_TO_STORE;
                    }
                    break;
                case 1528967070:
                    if (strValue.equals("TRANSFER_AT_ANCHOR_POINT")) {
                        return TransportRequestInstruction.TRANSFER_AT_ANCHOR_POINT;
                    }
                    break;
                case 1815501987:
                    if (strValue.equals("RESTOCK")) {
                        return TransportRequestInstruction.RESTOCK;
                    }
                    break;
                case 1929567232:
                    if (strValue.equals("SUPPRESS_ITEM_REJECT_OPTIONS")) {
                        return TransportRequestInstruction.SUPPRESS_ITEM_REJECT_OPTIONS;
                    }
                    break;
                case 1930787176:
                    if (strValue.equals("REMOVE_PACKAGING")) {
                        return TransportRequestInstruction.REMOVE_PACKAGING;
                    }
                    break;
            }
            EnumMetricsUtil.INSTANCE.getInstance().recordUnknownMetric("TransportRequestInstruction", strValue);
            return forValue("UNKNOWN");
        }
    }

    TransportRequestInstruction(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final TransportRequestInstruction forValue(String str) {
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
