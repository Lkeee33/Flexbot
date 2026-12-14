package com.amazon.lastmile.itinerary.models;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: AndroidFulfillmentReasonDisplayString.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/AndroidFulfillmentReasonDisplayString;", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReasonDisplayString;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getFulfillmentReasonDisplayString", "", "reason", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidFulfillmentReasonDisplayString implements FulfillmentReasonDisplayString {
    private final Application application;

    /* JADX INFO: compiled from: AndroidFulfillmentReasonDisplayString.kt */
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
                iArr[FulfillmentReason.UNSAFE_DUE_TO_AGGRESSIVE_BEHAVIOR.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[FulfillmentReason.UNSAFE_DUE_TO_WEAPON_PRESENT.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[FulfillmentReason.TOO_LATE.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[FulfillmentReason.LATE_DELIVERY.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[FulfillmentReason.BAD_WEATHER.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[FulfillmentReason.CUSTOMER_MOVED.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[FulfillmentReason.OUT_OF_DELIVERY_AREA.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[FulfillmentReason.RESCHEDULED_BY_CUSTOMER.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[FulfillmentReason.PARTIAL_DELIVERY.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[FulfillmentReason.INCORRECT_ITEMS.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[FulfillmentReason.OTP_NOT_AVAILABLE.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[FulfillmentReason.PRODUCT_DAMAGE.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[FulfillmentReason.EXCH_PICKUP_FAILED.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[FulfillmentReason.OTHER.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[FulfillmentReason.CUSTOMER_UNAVAILABLE.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[FulfillmentReason.PAYMENT_NOT_READY.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[FulfillmentReason.FAILED_TO_CONTACT.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr[FulfillmentReason.OUT_OF_LABELS.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr[FulfillmentReason.OVERSIZED.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr[FulfillmentReason.OVERWEIGHT.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr[FulfillmentReason.PICKUP_DECLINED.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr[FulfillmentReason.HAZMAT.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr[FulfillmentReason.HAZMAT_LABEL_MISSING.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr[FulfillmentReason.BAG_ID_MISMATCH.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr[FulfillmentReason.PETS_MAY_ESCAPE.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr[FulfillmentReason.UNABLE_TO_UNLOCK.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr[FulfillmentReason.ALARM_IN_PROGRESS.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr[FulfillmentReason.UNABLE_TO_LOCATE_PACKAGE.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_FROM_GARAGE.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_FROM_CUSTOMER.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr[FulfillmentReason.EN_ROUTE_TO_ADOL.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr[FulfillmentReason.RETURNED_TO_ADOL.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr[FulfillmentReason.RETURNING_TO_STATION.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr[FulfillmentReason.REJECTED.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr[FulfillmentReason.OFF_ROUTE.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr[FulfillmentReason.UNKNOWN.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AndroidFulfillmentReasonDisplayString(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }

    @Override // com.amazon.lastmile.itinerary.models.FulfillmentReasonDisplayString
    public String getFulfillmentReasonDisplayString(FulfillmentReason reason) {
        int i2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Application application = this.application;
        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                i2 = R.string.reason_none;
                break;
            case 2:
                i2 = R.string.reason_locker;
                break;
            case 3:
                i2 = R.string.reason_secure_garage;
                break;
            case 4:
                i2 = R.string.reason_secure_box;
                break;
            case 5:
                i2 = R.string.reason_inaccessible;
                break;
            case 6:
                i2 = R.string.reason_inaccessible;
                break;
            case 7:
                i2 = R.string.reason_space_too_small;
                break;
            case 8:
                i2 = R.string.reason_full;
                break;
            case 9:
                i2 = R.string.reason_ineligible;
                break;
            case 10:
                i2 = R.string.reason_locker_issue;
                break;
            case 11:
                i2 = R.string.reason_missing;
                break;
            case 12:
                i2 = R.string.reason_product_missing;
                break;
            case 13:
                i2 = R.string.reason_damaged;
                break;
            case 14:
                i2 = R.string.reason_picked_up;
                break;
            case 15:
                i2 = R.string.reason_picked_by_other;
                break;
            case 16:
                i2 = R.string.reason_unexpected_item;
                break;
            case 17:
                i2 = R.string.reason_business_closed;
                break;
            case 18:
                i2 = R.string.reason_improperly_packaged;
                break;
            case 19:
                i2 = R.string.reason_counter;
                break;
            case 20:
                i2 = R.string.reason_hub_dp;
                break;
            case 21:
                i2 = R.string.reason_anchor_point;
                break;
            case 22:
                i2 = R.string.reason_merchant_unavailable;
                break;
            case 23:
                i2 = R.string.reason_pickup_not_ready;
                break;
            case 24:
                i2 = R.string.reason_secure_garage;
                break;
            case 25:
                i2 = R.string.reason_secure_box;
                break;
            case 26:
                i2 = R.string.reason_household_member;
                break;
            case 27:
                i2 = R.string.reason_mailroom;
                break;
            case 28:
                i2 = R.string.reason_doorstep;
                break;
            case 29:
                i2 = R.string.reason_rear_door;
                break;
            case 30:
                i2 = R.string.reason_safe_location;
                break;
            case 31:
                i2 = R.string.reason_household_member;
                break;
            case 32:
                i2 = R.string.reason_mailroom;
                break;
            case 33:
                i2 = R.string.reason_rear_door;
                break;
            case 34:
                i2 = R.string.reason_safe_location;
                break;
            case 35:
                i2 = R.string.reason_receptionist;
                break;
            case 36:
                i2 = R.string.reason_mail_room_clerk;
                break;
            case 37:
                i2 = R.string.reason_other_as_instructed;
                break;
            case 38:
                i2 = R.string.reason_neighbor;
                break;
            case 39:
                i2 = R.string.reason_security_guard;
                break;
            case 40:
                i2 = R.string.reason_security_desk;
                break;
            case 41:
                i2 = R.string.reason_mail_slot;
                break;
            case 42:
                i2 = R.string.reason_secure_garage;
                break;
            case 43:
                i2 = R.string.reason_greenhouse;
                break;
            case 44:
                i2 = R.string.reason_garden;
                break;
            case 45:
                i2 = R.string.reason_shed;
                break;
            case 46:
                i2 = R.string.reason_wheelie_bin;
                break;
            case 47:
                i2 = R.string.reason_terrace;
                break;
            case 48:
                i2 = R.string.reason_gas_meter;
                break;
            case 49:
                i2 = R.string.reason_delivery_box;
                break;
            case 50:
                i2 = R.string.reason_doorstep;
                break;
            case 51:
                i2 = R.string.reason_bicycle_basket;
                break;
            case 52:
                i2 = R.string.reason_side_porch;
                break;
            case 53:
                i2 = R.string.reason_porch;
                break;
            case 54:
                i2 = R.string.reason_not_wanted;
                break;
            case 55:
                i2 = R.string.reason_access_code_issue;
                break;
            case 56:
                i2 = R.string.reason_address_not_found;
                break;
            case 57:
                i2 = R.string.reason_no_secure_location;
                break;
            case 58:
                i2 = R.string.reason_unsafe_due_to_dog;
                break;
            case 59:
                i2 = R.string.reason_unsafe_due_to_aggressive_behavior;
                break;
            case 60:
                i2 = R.string.reason_unsafe_due_to_weapon_present;
                break;
            case 61:
                i2 = R.string.reason_too_late;
                break;
            case 62:
                i2 = R.string.reason_too_late;
                break;
            case 63:
                i2 = R.string.reason_bad_weather;
                break;
            case 64:
                i2 = R.string.reason_customer_moved;
                break;
            case 65:
                i2 = R.string.reason_out_of_delivery_area;
                break;
            case 66:
                i2 = R.string.reason_rescheduled_by_customer;
                break;
            case 67:
                i2 = R.string.reason_partial_delivery;
                break;
            case 68:
                i2 = R.string.reason_incorrect_items;
                break;
            case 69:
                i2 = R.string.reason_otp_not_available;
                break;
            case 70:
                i2 = R.string.reason_product_damage;
                break;
            case 71:
                i2 = R.string.reason_unexpected_item;
                break;
            case 72:
                i2 = R.string.reason_other;
                break;
            case 73:
                i2 = R.string.reason_customer_unavailable;
                break;
            case 74:
                i2 = R.string.payment_not_ready;
                break;
            case 75:
                i2 = R.string.reason_failed_to_contact;
                break;
            case 76:
                i2 = R.string.reason_out_of_labels;
                break;
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                i2 = R.string.reason_oversized;
                break;
            case 78:
                i2 = R.string.reason_overweight;
                break;
            case 79:
                i2 = R.string.reason_pickup_declined;
                break;
            case 80:
                i2 = R.string.reason_hazmat;
                break;
            case 81:
                i2 = R.string.reason_hazmat_label_missing;
                break;
            case 82:
                i2 = R.string.reason_bag_id_mismatch;
                break;
            case 83:
                i2 = R.string.reason_pets_may_escape;
                break;
            case 84:
                i2 = R.string.reason_unable_to_unlock;
                break;
            case 85:
                i2 = R.string.reason_alarm_in_progress;
                break;
            case 86:
                i2 = R.string.reason_unable_to_locate_package;
                break;
            case 87:
                i2 = R.string.reason_picked_up;
                break;
            case 88:
                i2 = R.string.reason_picked_up;
                break;
            case 89:
                i2 = R.string.reason_enroute_to_adol;
                break;
            case 90:
                i2 = R.string.reason_returned_to_adol;
                break;
            case 91:
                i2 = R.string.reason_returning_to_station;
                break;
            case 92:
                i2 = R.string.reason_rejected;
                break;
            case 93:
                i2 = R.string.reason_off_route;
                break;
            case 94:
                i2 = R.string.reason_unknown;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = application.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
