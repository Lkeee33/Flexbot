package com.amazon.rabbit.android.itinerary.models.extensions;

import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.itinerary.models.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: FulfillmentReasonExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"displayString", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "getDisplayString", "(Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;)I", "RabbitAndroidItineraryModels_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FulfillmentReasonHelper {

    /* JADX INFO: compiled from: FulfillmentReasonExtensions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FulfillmentReason.values().length];
            try {
                iArr[FulfillmentReason.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FulfillmentReason.LOCKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FulfillmentReason.SECURE_GARAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FulfillmentReason.SECURE_BOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FulfillmentReason.INACCESSIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FulfillmentReason.INACCESSIBLE_DELIVERY_LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FulfillmentReason.SPACE_TOO_SMALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FulfillmentReason.DELIVERY_SPACE_FULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FulfillmentReason.INELIGIBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FulfillmentReason.LOCKER_ISSUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FulfillmentReason.MISSING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FulfillmentReason.PRODUCT_MISSING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[FulfillmentReason.DAMAGED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_BY_OTHER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[FulfillmentReason.UNEXPECTED_ITEM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[FulfillmentReason.BUSINESS_CLOSED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[FulfillmentReason.IMPROPERLY_PACKAGED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[FulfillmentReason.COUNTER.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[FulfillmentReason.HUBDP.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[FulfillmentReason.DISPATCHED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[FulfillmentReason.MERCHANT_UNAVAILABLE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[FulfillmentReason.PICKUP_NOT_READY.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[FulfillmentReason.UNPACKED_SECURE_GARAGE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[FulfillmentReason.UNPACKED_SECURE_BOX.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[FulfillmentReason.HOUSEHOLD_MEMBER.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[FulfillmentReason.MAILROOM.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[FulfillmentReason.DOORSTEP.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[FulfillmentReason.REAR_DOOR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[FulfillmentReason.SAFE_LOCATION.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_HOUSEHOLD_MEMBER.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_MAIL_ROOM.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_REAR_DOOR.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_SAFE_LOCATION.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_RECEPTIONIST.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_MAIL_ROOM_CLERK.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_OTHER_AS_INSTRUCTED.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_NEIGHBOR.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_SECURITY_GUARD.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_SECURITY_DESK.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_MAIL_SLOT.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_GARAGE.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_GREENHOUSE.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_GARDEN.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_SHED.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_BEHIND_WHEELIE_BIN.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_TERRACE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_GAS_METER.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_DELIVERY_BOX.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_FRONT_DOOR.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_BICYCLE_BASKET.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_SIDE_PORCH.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[FulfillmentReason.DELIVERED_TO_PORCH.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[FulfillmentReason.NOT_WANTED.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[FulfillmentReason.ACCESS_CODE_ISSUE.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[FulfillmentReason.ADDRESS_NOT_FOUND.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[FulfillmentReason.NO_SECURE_LOCATION.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[FulfillmentReason.UNSAFE_DUE_TO_DOG.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[FulfillmentReason.TOO_LATE.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[FulfillmentReason.LATE_DELIVERY.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[FulfillmentReason.BAD_WEATHER.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[FulfillmentReason.CUSTOMER_MOVED.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[FulfillmentReason.OUT_OF_DELIVERY_AREA.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[FulfillmentReason.RESCHEDULED_BY_CUSTOMER.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[FulfillmentReason.PARTIAL_DELIVERY.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[FulfillmentReason.INCORRECT_ITEMS.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[FulfillmentReason.OTP_NOT_AVAILABLE.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[FulfillmentReason.PRODUCT_DAMAGE.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[FulfillmentReason.EXCH_PICKUP_FAILED.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[FulfillmentReason.OTHER.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[FulfillmentReason.CUSTOMER_UNAVAILABLE.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[FulfillmentReason.PAYMENT_NOT_READY.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[FulfillmentReason.FAILED_TO_CONTACT.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[FulfillmentReason.OUT_OF_LABELS.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[FulfillmentReason.OVERSIZED.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr[FulfillmentReason.OVERWEIGHT.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr[FulfillmentReason.PICKUP_DECLINED.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr[FulfillmentReason.HAZMAT.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr[FulfillmentReason.HAZMAT_LABEL_MISSING.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr[FulfillmentReason.BAG_ID_MISMATCH.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr[FulfillmentReason.UNKNOWN.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr[FulfillmentReason.UNSAFE_DUE_TO_AGGRESSIVE_BEHAVIOR.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr[FulfillmentReason.UNSAFE_DUE_TO_WEAPON_PRESENT.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr[FulfillmentReason.PETS_MAY_ESCAPE.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr[FulfillmentReason.UNABLE_TO_UNLOCK.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr[FulfillmentReason.ALARM_IN_PROGRESS.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr[FulfillmentReason.UNABLE_TO_LOCATE_PACKAGE.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_FROM_GARAGE.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_FROM_CUSTOMER.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr[FulfillmentReason.EN_ROUTE_TO_ADOL.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr[FulfillmentReason.RETURNED_TO_ADOL.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr[FulfillmentReason.RETURNING_TO_STATION.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr[FulfillmentReason.REJECTED.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr[FulfillmentReason.OFF_ROUTE.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int getDisplayString(FulfillmentReason fulfillmentReason) {
        Intrinsics.checkNotNullParameter(fulfillmentReason, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[fulfillmentReason.ordinal()]) {
            case 1:
                return R.string.reason_none;
            case 2:
                return R.string.reason_locker;
            case 3:
                return R.string.reason_secure_garage;
            case 4:
                return R.string.reason_secure_box;
            case 5:
                return R.string.reason_inaccessible;
            case 6:
                return R.string.reason_inaccessible;
            case 7:
                return R.string.reason_space_too_small;
            case 8:
                return R.string.reason_full;
            case 9:
                return R.string.reason_ineligible;
            case 10:
                return R.string.reason_locker_issue;
            case 11:
                return R.string.reason_missing;
            case 12:
                return R.string.reason_product_missing;
            case 13:
                return R.string.reason_damaged;
            case 14:
                return R.string.reason_picked_up;
            case 15:
                return R.string.reason_picked_by_other;
            case 16:
                return R.string.reason_unexpected_item;
            case 17:
                return R.string.reason_business_closed;
            case 18:
                return R.string.reason_improperly_packaged;
            case 19:
                return R.string.reason_counter;
            case 20:
                return R.string.reason_hub_dp;
            case 21:
                return R.string.reason_anchor_point;
            case 22:
                return R.string.reason_merchant_unavailable;
            case 23:
                return R.string.reason_pickup_not_ready;
            case 24:
                return R.string.reason_secure_garage;
            case 25:
                return R.string.reason_secure_box;
            case 26:
                return R.string.reason_household_member;
            case 27:
                return R.string.reason_mailroom;
            case 28:
                return R.string.reason_doorstep;
            case 29:
                return R.string.reason_rear_door;
            case 30:
                return R.string.reason_safe_location;
            case 31:
                return R.string.reason_household_member;
            case 32:
                return R.string.reason_mailroom;
            case 33:
                return R.string.reason_rear_door;
            case 34:
                return R.string.reason_safe_location;
            case 35:
                return R.string.reason_receptionist;
            case 36:
                return R.string.reason_mail_room_clerk;
            case 37:
                return R.string.reason_other_as_instructed;
            case 38:
                return R.string.reason_neighbor;
            case 39:
                return R.string.reason_security_guard;
            case 40:
                return R.string.reason_security_desk;
            case 41:
                return R.string.reason_mail_slot;
            case 42:
                return R.string.reason_secure_garage;
            case 43:
                return R.string.reason_greenhouse;
            case 44:
                return R.string.reason_garden;
            case 45:
                return R.string.reason_shed;
            case 46:
                return R.string.reason_wheelie_bin;
            case 47:
                return R.string.reason_terrace;
            case 48:
                return R.string.reason_gas_meter;
            case 49:
                return R.string.reason_delivery_box;
            case 50:
                return R.string.reason_doorstep;
            case 51:
                return R.string.reason_bicycle_basket;
            case 52:
                return R.string.reason_side_porch;
            case 53:
                return R.string.reason_porch;
            case 54:
                return R.string.reason_not_wanted;
            case 55:
                return R.string.reason_access_code_issue;
            case 56:
                return R.string.reason_address_not_found;
            case 57:
                return R.string.reason_no_secure_location;
            case 58:
                return R.string.reason_unsafe_due_to_dog;
            case 59:
                return R.string.reason_too_late;
            case 60:
                return R.string.reason_too_late;
            case 61:
                return R.string.reason_bad_weather;
            case 62:
                return R.string.reason_customer_moved;
            case 63:
                return R.string.reason_out_of_delivery_area;
            case 64:
                return R.string.reason_rescheduled_by_customer;
            case 65:
                return R.string.reason_partial_delivery;
            case 66:
                return R.string.reason_incorrect_items;
            case 67:
                return R.string.reason_otp_not_available;
            case 68:
                return R.string.reason_product_damage;
            case 69:
                return R.string.reason_unexpected_item;
            case 70:
                return R.string.reason_other;
            case 71:
                return R.string.reason_customer_unavailable;
            case 72:
                return R.string.payment_not_ready;
            case 73:
                return R.string.reason_failed_to_contact;
            case 74:
                return R.string.reason_out_of_labels;
            case 75:
                return R.string.reason_oversized;
            case 76:
                return R.string.reason_overweight;
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                return R.string.reason_pickup_declined;
            case 78:
                return R.string.reason_hazmat;
            case 79:
                return R.string.reason_hazmat_label_missing;
            case 80:
                return R.string.reason_bag_id_mismatch;
            case 81:
                return R.string.reason_unknown;
            case 82:
                return R.string.reason_unsafe_due_to_aggressive_behavior;
            case 83:
                return R.string.reason_unsafe_due_to_weapon_present;
            case 84:
                return R.string.reason_pets_may_escape;
            case 85:
                return R.string.reason_unable_to_unlock;
            case 86:
                return R.string.reason_alarm_in_progress;
            case 87:
                return R.string.reason_unable_to_locate_package;
            case 88:
                return R.string.reason_picked_up;
            case 89:
                return R.string.reason_picked_up;
            case 90:
                return R.string.reason_enroute_to_adol;
            case 91:
                return R.string.reason_returned_to_adol;
            case 92:
                return R.string.reason_returning_to_station;
            case 93:
                return R.string.reason_rejected;
            case 94:
                return R.string.reason_off_route;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
