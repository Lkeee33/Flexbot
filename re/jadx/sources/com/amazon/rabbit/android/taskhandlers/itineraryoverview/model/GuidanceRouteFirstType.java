package com.amazon.rabbit.android.taskhandlers.itineraryoverview.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GuidanceItineraryStopModel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/model/GuidanceRouteFirstType;", "", "<init>", "(Ljava/lang/String;I)V", "GROUPED_STOP", "GROUPED_STOP_WITH_X_LOCATIONS", "ATTENDED_DELIVERY", "SIGNATURE_REQUIRED", "SCHEDULED_DELIVERY", "AGE_VERIFIED_DELIVERY", "VERIFY_OTP", "COLLECT_CASH", "RETURN_PACKAGES", "IN_HOME_DELIVERY", "IN_CAR_DELIVERY", "IN_GARAGE_DELIVERY", "ONE_CLICK_ACCESS", "LOCKER_DELIVERY", "BUY_BACK_PACKAGES", "OPEN_BOX_DELIVERY", "PANTRY_DELIVERIES", "IN_BOX_DELIVERY", "MFN_SWA_PICKUP", "RESIDENTIAL_COMPLEX", "COMMERCIAL_ADDRESS", "MIXED_USE_ADDRESS", "GREATER_THAN_X_PACKAGES", "UNPACKED_DELIVERY", "DELIVERY_SERVICE", "ANCHOR_POINT", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GuidanceRouteFirstType {
    GROUPED_STOP,
    GROUPED_STOP_WITH_X_LOCATIONS,
    ATTENDED_DELIVERY,
    SIGNATURE_REQUIRED,
    SCHEDULED_DELIVERY,
    AGE_VERIFIED_DELIVERY,
    VERIFY_OTP,
    COLLECT_CASH,
    RETURN_PACKAGES,
    IN_HOME_DELIVERY,
    IN_CAR_DELIVERY,
    IN_GARAGE_DELIVERY,
    ONE_CLICK_ACCESS,
    LOCKER_DELIVERY,
    BUY_BACK_PACKAGES,
    OPEN_BOX_DELIVERY,
    PANTRY_DELIVERIES,
    IN_BOX_DELIVERY,
    MFN_SWA_PICKUP,
    RESIDENTIAL_COMPLEX,
    COMMERCIAL_ADDRESS,
    MIXED_USE_ADDRESS,
    GREATER_THAN_X_PACKAGES,
    UNPACKED_DELIVERY,
    DELIVERY_SERVICE,
    ANCHOR_POINT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<GuidanceRouteFirstType> getEntries() {
        return $ENTRIES;
    }
}
