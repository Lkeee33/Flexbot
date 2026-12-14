package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.annotation.StringRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.model.StopType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import com.amazon.rabbit.android.thirdpartylockers.R;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerContentHelper.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\"\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\"\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0003J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/GuidedNonAmazonLockerContentHelper;", "", "<init>", "()V", "notificationHeaderRes", "", DeliveryActivity.STOP_TYPE, "Lcom/amazon/rabbit/android/data/stops/model/StopType;", "reason", "", "notificationBodyRes", "isRedirectable", "", "notificationToolbarTitleRes", "deliveryNotificationBodyRes", "pickupNotificationBodyRes", "DELIVERY_CONTENT", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/GuidedNonAmazonLockerContentHelper$LockerContentStrings;", "PICKUP_CONTENT", "contentFor", "overviewInfoRes", "overviewPrimaryButtonRes", "slotAccessTitleRes", "slotAccessPrimaryButtonRes", "slotAccessConfirmMessageRes", "summaryReasonHeaderRes", "LockerContentStrings", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GuidedNonAmazonLockerContentHelper {
    public static final GuidedNonAmazonLockerContentHelper INSTANCE = new GuidedNonAmazonLockerContentHelper();
    private static final LockerContentStrings DELIVERY_CONTENT = new LockerContentStrings(R.string.three_p_lockers_delivery_overview_info, R.string.three_p_lockers_scan_a_package, R.string.three_p_lockers_delivery_title, R.string.three_p_lockers_mark_as_delivered, R.string.three_p_lockers_slot_access_confirm_message, R.string.three_p_lockers_transport_request_detail_delivery_successful_at);
    private static final LockerContentStrings PICKUP_CONTENT = new LockerContentStrings(R.string.three_p_lockers_pickup_overview_info, R.string.three_p_lockers_open_locker, R.string.three_p_lockers_pickup_title, R.string.three_p_lockers_mark_as_picked_up, R.string.three_p_lockers_slot_access_confirm_message_pickup, R.string.three_p_lockers_transport_request_detail_pickup_successful_at);

    /* JADX INFO: compiled from: GuidedNonAmazonLockerContentHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/GuidedNonAmazonLockerContentHelper$LockerContentStrings;", "", "overviewInfo", "", "overviewPrimaryButton", "slotAccessTitle", "slotAccessPrimaryButton", "slotAccessConfirmMessage", "summaryReasonHeader", "<init>", "(IIIIII)V", "getOverviewInfo", "()I", "getOverviewPrimaryButton", "getSlotAccessTitle", "getSlotAccessPrimaryButton", "getSlotAccessConfirmMessage", "getSummaryReasonHeader", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LockerContentStrings {
        private final int overviewInfo;
        private final int overviewPrimaryButton;
        private final int slotAccessConfirmMessage;
        private final int slotAccessPrimaryButton;
        private final int slotAccessTitle;
        private final int summaryReasonHeader;

        public LockerContentStrings(@StringRes int i2, @StringRes int i3, @StringRes int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7) {
            this.overviewInfo = i2;
            this.overviewPrimaryButton = i3;
            this.slotAccessTitle = i4;
            this.slotAccessPrimaryButton = i5;
            this.slotAccessConfirmMessage = i6;
            this.summaryReasonHeader = i7;
        }

        public static /* synthetic */ LockerContentStrings copy$default(LockerContentStrings lockerContentStrings, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i2 = lockerContentStrings.overviewInfo;
            }
            if ((i8 & 2) != 0) {
                i3 = lockerContentStrings.overviewPrimaryButton;
            }
            if ((i8 & 4) != 0) {
                i4 = lockerContentStrings.slotAccessTitle;
            }
            if ((i8 & 8) != 0) {
                i5 = lockerContentStrings.slotAccessPrimaryButton;
            }
            if ((i8 & 16) != 0) {
                i6 = lockerContentStrings.slotAccessConfirmMessage;
            }
            if ((i8 & 32) != 0) {
                i7 = lockerContentStrings.summaryReasonHeader;
            }
            int i9 = i6;
            int i10 = i7;
            return lockerContentStrings.copy(i2, i3, i4, i5, i9, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOverviewInfo() {
            return this.overviewInfo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOverviewPrimaryButton() {
            return this.overviewPrimaryButton;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSlotAccessTitle() {
            return this.slotAccessTitle;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSlotAccessPrimaryButton() {
            return this.slotAccessPrimaryButton;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSlotAccessConfirmMessage() {
            return this.slotAccessConfirmMessage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getSummaryReasonHeader() {
            return this.summaryReasonHeader;
        }

        public final LockerContentStrings copy(@StringRes int overviewInfo, @StringRes int overviewPrimaryButton, @StringRes int slotAccessTitle, @StringRes int slotAccessPrimaryButton, @StringRes int slotAccessConfirmMessage, @StringRes int summaryReasonHeader) {
            return new LockerContentStrings(overviewInfo, overviewPrimaryButton, slotAccessTitle, slotAccessPrimaryButton, slotAccessConfirmMessage, summaryReasonHeader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LockerContentStrings)) {
                return false;
            }
            LockerContentStrings lockerContentStrings = (LockerContentStrings) other;
            return this.overviewInfo == lockerContentStrings.overviewInfo && this.overviewPrimaryButton == lockerContentStrings.overviewPrimaryButton && this.slotAccessTitle == lockerContentStrings.slotAccessTitle && this.slotAccessPrimaryButton == lockerContentStrings.slotAccessPrimaryButton && this.slotAccessConfirmMessage == lockerContentStrings.slotAccessConfirmMessage && this.summaryReasonHeader == lockerContentStrings.summaryReasonHeader;
        }

        public final int getOverviewInfo() {
            return this.overviewInfo;
        }

        public final int getOverviewPrimaryButton() {
            return this.overviewPrimaryButton;
        }

        public final int getSlotAccessConfirmMessage() {
            return this.slotAccessConfirmMessage;
        }

        public final int getSlotAccessPrimaryButton() {
            return this.slotAccessPrimaryButton;
        }

        public final int getSlotAccessTitle() {
            return this.slotAccessTitle;
        }

        public final int getSummaryReasonHeader() {
            return this.summaryReasonHeader;
        }

        public int hashCode() {
            return Integer.hashCode(this.summaryReasonHeader) + F$$ExternalSyntheticOutline0.m(this.slotAccessConfirmMessage, F$$ExternalSyntheticOutline0.m(this.slotAccessPrimaryButton, F$$ExternalSyntheticOutline0.m(this.slotAccessTitle, F$$ExternalSyntheticOutline0.m(this.overviewPrimaryButton, Integer.hashCode(this.overviewInfo) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            int i2 = this.overviewInfo;
            int i3 = this.overviewPrimaryButton;
            int i4 = this.slotAccessTitle;
            int i5 = this.slotAccessPrimaryButton;
            int i6 = this.slotAccessConfirmMessage;
            int i7 = this.summaryReasonHeader;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("LockerContentStrings(overviewInfo=", i2, ", overviewPrimaryButton=", i3, ", slotAccessTitle=");
            MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", slotAccessPrimaryButton=", ", slotAccessConfirmMessage=", sbM);
            return BackEventCompat$$ExternalSyntheticOutline3.m(i6, i7, ", summaryReasonHeader=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
        }
    }

    private GuidedNonAmazonLockerContentHelper() {
    }

    @StringRes
    private final int deliveryNotificationBodyRes(String reason, boolean isRedirectable) {
        if (reason != null) {
            int iHashCode = reason.hashCode();
            if (iHashCode != -541575290) {
                if (iHashCode != 98488217) {
                    if (iHashCode == 377818505 && reason.equals("LOCKER_UNAVAILABLE")) {
                        return R.string.three_p_lockers_notification_locker_unavailable_body;
                    }
                } else if (reason.equals("CUSTOMER_PICKED_UP")) {
                    return R.string.three_p_lockers_customer_picked_up_body;
                }
            } else if (reason.equals(DriverNotificationReason.VALIDATE)) {
                return R.string.three_p_lockers_notification_validate_body;
            }
        }
        return isRedirectable ? R.string.three_p_lockers_notification_slot_body : R.string.three_p_lockers_notification_slot_return_body;
    }

    @StringRes
    private final int pickupNotificationBodyRes(String reason) {
        if (reason != null) {
            int iHashCode = reason.hashCode();
            if (iHashCode != -541575290) {
                if (iHashCode != 98488217) {
                    if (iHashCode == 377818505 && reason.equals("LOCKER_UNAVAILABLE")) {
                        return R.string.three_p_lockers_notification_locker_unavailable_pickup_body;
                    }
                } else if (reason.equals("CUSTOMER_PICKED_UP")) {
                    return R.string.three_p_lockers_customer_picked_up_body;
                }
            } else if (reason.equals(DriverNotificationReason.VALIDATE)) {
                return R.string.three_p_lockers_notification_validate_pickup_body;
            }
        }
        return R.string.three_p_lockers_notification_slot_pickup_body;
    }

    public final LockerContentStrings contentFor(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return stopType == StopType.PICKUP ? PICKUP_CONTENT : DELIVERY_CONTENT;
    }

    @StringRes
    public final int notificationBodyRes(StopType stopType, String reason, boolean isRedirectable) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return stopType == StopType.PICKUP ? pickupNotificationBodyRes(reason) : deliveryNotificationBodyRes(reason, isRedirectable);
    }

    @StringRes
    public final int notificationHeaderRes(StopType stopType, String reason) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        if (Intrinsics.areEqual(reason, "CUSTOMER_PICKED_UP")) {
            return R.string.three_p_lockers_customer_picked_up_title;
        }
        return stopType == StopType.PICKUP ? R.string.three_p_lockers_notification_pickup_failed_header : R.string.three_p_lockers_notification_set_aside_title;
    }

    @StringRes
    public final int notificationToolbarTitleRes(StopType stopType, String reason, boolean isRedirectable) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        if (Intrinsics.areEqual(reason, "CUSTOMER_PICKED_UP")) {
            return R.string.three_p_lockers_customer_picked_up_title;
        }
        if (stopType == StopType.PICKUP) {
            return R.string.three_p_lockers_notification_pickup_failed_title;
        }
        return (Intrinsics.areEqual(reason, DriverNotificationReason.VALIDATE) || Intrinsics.areEqual(reason, "LOCKER_UNAVAILABLE") || isRedirectable) ? R.string.three_p_lockers_notification_redirected_title : R.string.three_p_lockers_notification_return_title;
    }

    @StringRes
    public final int overviewInfoRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getOverviewInfo();
    }

    @StringRes
    public final int overviewPrimaryButtonRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getOverviewPrimaryButton();
    }

    @StringRes
    public final int slotAccessConfirmMessageRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getSlotAccessConfirmMessage();
    }

    @StringRes
    public final int slotAccessPrimaryButtonRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getSlotAccessPrimaryButton();
    }

    @StringRes
    public final int slotAccessTitleRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getSlotAccessTitle();
    }

    @StringRes
    public final int summaryReasonHeaderRes(StopType stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        return contentFor(stopType).getSummaryReasonHeader();
    }
}
