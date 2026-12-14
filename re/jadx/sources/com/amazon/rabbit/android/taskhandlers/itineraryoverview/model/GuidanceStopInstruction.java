package com.amazon.rabbit.android.taskhandlers.itineraryoverview.model;

import com.amazon.transportstops.model.TransportVectorInstruction;
import com.amazon.transportstops.model.TransportVectorPickupInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GuidanceItineraryStopModel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/model/GuidanceStopInstruction;", "", "<init>", "(Ljava/lang/String;I)V", TransportVectorInstruction.VERIFY_AGE, TransportVectorInstruction.REQUIRE_ATTENDANT, "REQUIRE_SIGNATURE", "NONSCANNABLE", "CASH_ON_DELIVERY", "DELIVER_TO_LOCKER", "DELIVER_TO_STORE", "MFN_PICKUP_UP", "OVERRIDE_GEOFENCE", "C_RETURN_PICKUP", TransportVectorInstruction.SECURE_DELIVERY, "TAKE_PHOTO_OF_DELIVERY", TransportVectorInstruction.SECURE_DELIVERY_VEHICLE, "DELIVER_TO_PICKUP_POINT", "DELIVER_TO_DDU", "ENHANCED_DELIVERY_VERIFICATION", "EDV_VERIFY_BAG_ID", "SECURE_DELIVERY_ELIGIBLE", "OPEN_BOX_DELIVERY", TransportVectorPickupInstruction.BULK_PICK_UP, TransportVectorPickupInstruction.CUSTOMER_RETURN, TransportVectorPickupInstruction.PICKUP_AT_LOCKER, "PICKUP_AT_STORE", "REMOVE_PACKAGING", "DELIVERY_SERVICE", "ANCHOR_POINT", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GuidanceStopInstruction {
    VERIFY_AGE,
    REQUIRE_ATTENDANT,
    REQUIRE_SIGNATURE,
    NONSCANNABLE,
    CASH_ON_DELIVERY,
    DELIVER_TO_LOCKER,
    DELIVER_TO_STORE,
    MFN_PICKUP_UP,
    OVERRIDE_GEOFENCE,
    C_RETURN_PICKUP,
    SECURE_DELIVERY,
    TAKE_PHOTO_OF_DELIVERY,
    SECURE_DELIVERY_VEHICLE,
    DELIVER_TO_PICKUP_POINT,
    DELIVER_TO_DDU,
    ENHANCED_DELIVERY_VERIFICATION,
    EDV_VERIFY_BAG_ID,
    SECURE_DELIVERY_ELIGIBLE,
    OPEN_BOX_DELIVERY,
    BULK_PICK_UP,
    CUSTOMER_RETURN,
    PICKUP_AT_LOCKER,
    PICKUP_AT_STORE,
    REMOVE_PACKAGING,
    DELIVERY_SERVICE,
    ANCHOR_POINT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<GuidanceStopInstruction> getEntries() {
        return $ENTRIES;
    }
}
