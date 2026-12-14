package com.amazon.rabbit.android.onroad.core.packages;

import com.amazon.lastmile.itinerary.models.Container;
import com.amazon.lastmile.itinerary.models.Fulfillment;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.lasthundredyards.models.ContainerInfo;
import com.amazon.rabbit.lasthundredyards.models.ParcelState;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: PackageTreeGenerator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\"\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000\".\u0010\u000e\u001a\"\u0012\f\u0012\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00100\u000bj\u0010\u0012\f\u0012\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010`\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0011\u001a\u00020\u0001*\u00060\u0012j\u0002`\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0018\u0010\u0016\u001a\u00020\u0001*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"MIN_PACKAGE_COUNT_THRESHOLD", "", "LOCAL_RUSH_RETAIL_SCANNABLE_ID_LENGTH", "PARCEL_SORT_ORDER_ONE", "PARCEL_SORT_ORDER_TWO", "PARCEL_SORT_ORDER_THREE", "PARCEL_SORT_ORDER_FOUR", "PARCEL_SORT_ORDER_FIVE", "PARCEL_SORT_ORDER_SIX", "PARCEL_SORT_ORDER_SEVEN", "CONTAINER_COMPARATOR", "Ljava/util/Comparator;", "Lcom/amazon/rabbit/lasthundredyards/models/ContainerInfo;", "Lkotlin/Comparator;", "CONTAINER_ID_COMPARATOR", "Lcom/amazon/lastmile/itinerary/models/Container;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Container;", "packageStatusString", "Lcom/amazon/lastmile/itinerary/models/Fulfillment;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Fulfillment;", "getPackageStatusString", "(Lcom/amazon/lastmile/itinerary/models/Fulfillment;)I", "sortOrder", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "getSortOrder", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;)I", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PackageTreeGeneratorKt {
    private static final Comparator<ContainerInfo> CONTAINER_COMPARATOR = new PackageTreeGeneratorKt$$ExternalSyntheticLambda0();
    private static final Comparator<Container> CONTAINER_ID_COMPARATOR = new PackageTreeGeneratorKt$$ExternalSyntheticLambda1();
    private static final int LOCAL_RUSH_RETAIL_SCANNABLE_ID_LENGTH = 3;
    private static final int MIN_PACKAGE_COUNT_THRESHOLD = 15;
    private static final int PARCEL_SORT_ORDER_FIVE = 5;
    private static final int PARCEL_SORT_ORDER_FOUR = 4;
    private static final int PARCEL_SORT_ORDER_ONE = 1;
    private static final int PARCEL_SORT_ORDER_SEVEN = 7;
    private static final int PARCEL_SORT_ORDER_SIX = 6;
    private static final int PARCEL_SORT_ORDER_THREE = 3;
    private static final int PARCEL_SORT_ORDER_TWO = 2;

    /* JADX INFO: compiled from: PackageTreeGenerator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FulfillmentReason.values().length];
            try {
                iArr[FulfillmentReason.CUSTOMER_UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FulfillmentReason.DAMAGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FulfillmentReason.DELIVERY_SPACE_FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FulfillmentReason.INACCESSIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FulfillmentReason.INELIGIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FulfillmentReason.LOCKER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FulfillmentReason.SECURE_GARAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FulfillmentReason.SECURE_BOX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FulfillmentReason.LOCKER_ISSUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FulfillmentReason.PICKED_UP_BY_OTHER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FulfillmentReason.SPACE_TOO_SMALL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FulfillmentReason.UNEXPECTED_ITEM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[FulfillmentReason.IMPROPERLY_PACKAGED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[FulfillmentReason.COUNTER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[FulfillmentReason.HUBDP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[FulfillmentReason.MERCHANT_UNAVAILABLE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[FulfillmentReason.PICKUP_NOT_READY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[FulfillmentReason.BUSINESS_CLOSED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[FulfillmentReason.ADDRESS_NOT_FOUND.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[FulfillmentReason.EXCH_PICKUP_FAILED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[FulfillmentReason.OUT_OF_LABELS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[FulfillmentReason.OVERSIZED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[FulfillmentReason.HAZMAT_LABEL_MISSING.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[FulfillmentReason.OFF_ROUTE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CONTAINER_COMPARATOR$lambda$0(ContainerInfo containerInfo, ContainerInfo containerInfo2) {
        if ((containerInfo != null ? containerInfo.getContainerName() : null) == null) {
            return 1;
        }
        if ((containerInfo2 != null ? containerInfo2.getContainerName() : null) == null) {
            return -1;
        }
        return containerInfo.getContainerName().compareTo(containerInfo2.getContainerName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CONTAINER_ID_COMPARATOR$lambda$0(Container container, Container container2) {
        if (container == null) {
            return 1;
        }
        if (container2 == null) {
            return -1;
        }
        return container.getId().compareTo(container2.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getPackageStatusString(Fulfillment fulfillment) {
        switch (WhenMappings.$EnumSwitchMapping$0[fulfillment.getReason().ordinal()]) {
            case 1:
                return R.string.reason_package_status_customer_unavailable;
            case 2:
                return R.string.reason_package_status_damaged;
            case 3:
                return R.string.reason_package_status_full;
            case 4:
                return R.string.reason_package_status_inaccessible;
            case 5:
                return R.string.reason_package_status_ineligible;
            case 6:
                return R.string.reason_package_status_locker;
            case 7:
                return R.string.reason_package_status_secure_garage;
            case 8:
                return R.string.reason_package_status_secure_box;
            case 9:
                return R.string.reason_package_status_locker_issue;
            case 10:
                return R.string.reason_package_status_picked_by_other;
            case 11:
                return R.string.reason_package_status_space_too_small;
            case 12:
                return R.string.reason_package_status_unexpected_item;
            case 13:
                return R.string.reason_package_status_improperly_packaged;
            case 14:
                return R.string.reason_package_status_counter;
            case 15:
                return R.string.reason_hub_dp;
            case 16:
                return R.string.reason_package_status_merchant_unavailable;
            case 17:
                return R.string.reason_package_status_pickup_not_ready;
            case 18:
                return R.string.reason_package_status_business_closed;
            case 19:
                return R.string.reason_package_status_address_not_found;
            case 20:
                return R.string.reason_package_status_exch_pickup_failed;
            case 21:
                return R.string.reason_out_of_labels;
            case 22:
                return R.string.reason_oversized;
            case 23:
                return R.string.reason_hazmat_label_missing;
            case 24:
                return R.string.reason_off_route;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getSortOrder(ParcelState parcelState) {
        if (parcelState instanceof ParcelState.Pending) {
            return !((ParcelState.Pending) parcelState).isReattempt() ? 1 : 2;
        }
        if (parcelState instanceof ParcelState.Reattemptable) {
            return !((ParcelState.Reattemptable) parcelState).isMissing() ? 3 : 4;
        }
        if (parcelState instanceof ParcelState.Failed) {
            return ((ParcelState.Failed) parcelState).isMissing() ? 5 : 6;
        }
        if (parcelState instanceof ParcelState.Successful) {
            return 7;
        }
        throw new NoWhenBranchMatchedException();
    }
}
