package com.amazon.flex.scheduling.localization;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: LocationTrackingMetrics.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"actionSource", "", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "getActionSource", "(Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;)Ljava/lang/String;", "trackingId", "getTrackingId", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocationTrackingMetricsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getActionSource(LocationTrackingReason locationTrackingReason) {
        if (locationTrackingReason instanceof LocationTrackingReason.OfferRequestInFlight) {
            return "offerRequest";
        }
        if (locationTrackingReason instanceof LocationTrackingReason.ScheduleRequired) {
            return "schedule";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTrackingId(LocationTrackingReason locationTrackingReason) {
        if (locationTrackingReason instanceof LocationTrackingReason.OfferRequestInFlight) {
            return ((LocationTrackingReason.OfferRequestInFlight) locationTrackingReason).getId();
        }
        if (locationTrackingReason instanceof LocationTrackingReason.ScheduleRequired) {
            return ((LocationTrackingReason.ScheduleRequired) locationTrackingReason).getId();
        }
        throw new NoWhenBranchMatchedException();
    }
}
