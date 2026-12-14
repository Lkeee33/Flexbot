package com.amazon.lastmile.itinerary.models;

import com.amazon.rabbit.android.thirdpartylockers.model.hes.ConfirmReasonCode;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import com.amazon.rabbit.returns.business.returnsreminderservice.ReturnsReminderPushNotificationHandler;
import com.amazon.transportstops.model.TransportVectorObjectState;
import com.amazon.transportstops.model.TransportVectorReasonCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: Fulfillment.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\bb\b\u0087\u0081\u0002\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\ba¨\u0006c"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "LOCKER", "SECURE_GARAGE", "SECURE_BOX", "INACCESSIBLE", TransportVectorReasonCode.INACCESSIBLE_DELIVERY_LOCATION, "SPACE_TOO_SMALL", "DELIVERY_SPACE_FULL", EarningsConstants.INELIGIBLE, ConfirmReasonCode.LOCKER_ISSUE, "MISSING", "PRODUCT_MISSING", TransportVectorReasonCode.DAMAGED, TransportVectorObjectState.PICKED_UP, "PICKED_UP_BY_OTHER", "UNEXPECTED_ITEM", TransportVectorReasonCode.BUSINESS_CLOSED, "IMPROPERLY_PACKAGED", "COUNTER", "HUBDP", "DISPATCHED", TransportVectorReasonCode.MERCHANT_UNAVAILABLE, "PICKUP_NOT_READY", "UNPACKED_SECURE_GARAGE", "UNPACKED_SECURE_BOX", "HOUSEHOLD_MEMBER", "MAILROOM", "DOORSTEP", "REAR_DOOR", "SAFE_LOCATION", TransportVectorReasonCode.DELIVERED_TO_HOUSEHOLD_MEMBER, TransportVectorReasonCode.DELIVERED_TO_MAIL_ROOM, TransportVectorReasonCode.DELIVERED_TO_REAR_DOOR, TransportVectorReasonCode.DELIVERED_TO_SAFE_LOCATION, TransportVectorReasonCode.DELIVERED_TO_RECEPTIONIST, TransportVectorReasonCode.DELIVERED_TO_MAIL_ROOM_CLERK, TransportVectorReasonCode.DELIVERED_TO_OTHER_AS_INSTRUCTED, TransportVectorReasonCode.DELIVERED_TO_NEIGHBOR, "DELIVERED_TO_SECURITY_GUARD", "DELIVERED_TO_SECURITY_DESK", TransportVectorReasonCode.DELIVERED_TO_MAIL_SLOT, TransportVectorReasonCode.DELIVERED_TO_GARAGE, "DELIVERED_TO_GREENHOUSE", "DELIVERED_TO_GARDEN", "DELIVERED_TO_SHED", "DELIVERED_TO_BEHIND_WHEELIE_BIN", "DELIVERED_TO_TERRACE", "DELIVERED_TO_GAS_METER", "DELIVERED_TO_DELIVERY_BOX", "DELIVERED_TO_FRONT_DOOR", "DELIVERED_TO_BICYCLE_BASKET", "DELIVERED_TO_SIDE_PORCH", TransportVectorReasonCode.DELIVERED_TO_PORCH, "NOT_WANTED", "OTP_NOT_AVAILABLE", "ACCESS_CODE_ISSUE", "ADDRESS_NOT_FOUND", TransportVectorReasonCode.NO_SECURE_LOCATION, "UNSAFE_DUE_TO_DOG", "TOO_LATE", TransportVectorReasonCode.LATE_DELIVERY, "BAD_WEATHER", "CUSTOMER_MOVED", "OUT_OF_DELIVERY_AREA", TransportVectorReasonCode.RESCHEDULED_BY_CUSTOMER, "PARTIAL_DELIVERY", TransportVectorReasonCode.INCORRECT_ITEMS, "PRODUCT_DAMAGE", "EXCH_PICKUP_FAILED", "OTHER", TransportVectorReasonCode.CUSTOMER_UNAVAILABLE, "PAYMENT_NOT_READY", "FAILED_TO_CONTACT", "OUT_OF_LABELS", "OVERSIZED", "OVERWEIGHT", "PICKUP_DECLINED", "HAZMAT", "HAZMAT_LABEL_MISSING", "BAG_ID_MISMATCH", "UNKNOWN", "UNSAFE_DUE_TO_AGGRESSIVE_BEHAVIOR", "UNSAFE_DUE_TO_WEAPON_PRESENT", "PETS_MAY_ESCAPE", "UNABLE_TO_UNLOCK", "ALARM_IN_PROGRESS", "UNABLE_TO_LOCATE_PACKAGE", "PICKED_UP_FROM_CUSTOMER", "PICKED_UP_FROM_GARAGE", ReturnsReminderPushNotificationHandler.EN_ROUTE_TO_ADOL_REASON_CODE, "RETURNED_TO_ADOL", "RETURNING_TO_STATION", "REJECTED", "OFF_ROUTE", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = FulfillmentReasonSerializer.class)
public enum FulfillmentReason {
    NONE,
    LOCKER,
    SECURE_GARAGE,
    SECURE_BOX,
    INACCESSIBLE,
    INACCESSIBLE_DELIVERY_LOCATION,
    SPACE_TOO_SMALL,
    DELIVERY_SPACE_FULL,
    INELIGIBLE,
    LOCKER_ISSUE,
    MISSING,
    PRODUCT_MISSING,
    DAMAGED,
    PICKED_UP,
    PICKED_UP_BY_OTHER,
    UNEXPECTED_ITEM,
    BUSINESS_CLOSED,
    IMPROPERLY_PACKAGED,
    COUNTER,
    HUBDP,
    DISPATCHED,
    MERCHANT_UNAVAILABLE,
    PICKUP_NOT_READY,
    UNPACKED_SECURE_GARAGE,
    UNPACKED_SECURE_BOX,
    HOUSEHOLD_MEMBER,
    MAILROOM,
    DOORSTEP,
    REAR_DOOR,
    SAFE_LOCATION,
    DELIVERED_TO_HOUSEHOLD_MEMBER,
    DELIVERED_TO_MAIL_ROOM,
    DELIVERED_TO_REAR_DOOR,
    DELIVERED_TO_SAFE_LOCATION,
    DELIVERED_TO_RECEPTIONIST,
    DELIVERED_TO_MAIL_ROOM_CLERK,
    DELIVERED_TO_OTHER_AS_INSTRUCTED,
    DELIVERED_TO_NEIGHBOR,
    DELIVERED_TO_SECURITY_GUARD,
    DELIVERED_TO_SECURITY_DESK,
    DELIVERED_TO_MAIL_SLOT,
    DELIVERED_TO_GARAGE,
    DELIVERED_TO_GREENHOUSE,
    DELIVERED_TO_GARDEN,
    DELIVERED_TO_SHED,
    DELIVERED_TO_BEHIND_WHEELIE_BIN,
    DELIVERED_TO_TERRACE,
    DELIVERED_TO_GAS_METER,
    DELIVERED_TO_DELIVERY_BOX,
    DELIVERED_TO_FRONT_DOOR,
    DELIVERED_TO_BICYCLE_BASKET,
    DELIVERED_TO_SIDE_PORCH,
    DELIVERED_TO_PORCH,
    NOT_WANTED,
    OTP_NOT_AVAILABLE,
    ACCESS_CODE_ISSUE,
    ADDRESS_NOT_FOUND,
    NO_SECURE_LOCATION,
    UNSAFE_DUE_TO_DOG,
    TOO_LATE,
    LATE_DELIVERY,
    BAD_WEATHER,
    CUSTOMER_MOVED,
    OUT_OF_DELIVERY_AREA,
    RESCHEDULED_BY_CUSTOMER,
    PARTIAL_DELIVERY,
    INCORRECT_ITEMS,
    PRODUCT_DAMAGE,
    EXCH_PICKUP_FAILED,
    OTHER,
    CUSTOMER_UNAVAILABLE,
    PAYMENT_NOT_READY,
    FAILED_TO_CONTACT,
    OUT_OF_LABELS,
    OVERSIZED,
    OVERWEIGHT,
    PICKUP_DECLINED,
    HAZMAT,
    HAZMAT_LABEL_MISSING,
    BAG_ID_MISMATCH,
    UNKNOWN,
    UNSAFE_DUE_TO_AGGRESSIVE_BEHAVIOR,
    UNSAFE_DUE_TO_WEAPON_PRESENT,
    PETS_MAY_ESCAPE,
    UNABLE_TO_UNLOCK,
    ALARM_IN_PROGRESS,
    UNABLE_TO_LOCATE_PACKAGE,
    PICKED_UP_FROM_CUSTOMER,
    PICKED_UP_FROM_GARAGE,
    EN_ROUTE_TO_ADOL,
    RETURNED_TO_ADOL,
    RETURNING_TO_STATION,
    REJECTED,
    OFF_ROUTE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Fulfillment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/FulfillmentReason$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FulfillmentReason> serializer() {
            return FulfillmentReasonSerializer.INSTANCE;
        }
    }

    public static EnumEntries<FulfillmentReason> getEntries() {
        return $ENTRIES;
    }
}
