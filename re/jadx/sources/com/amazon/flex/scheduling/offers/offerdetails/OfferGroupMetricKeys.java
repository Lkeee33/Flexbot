package com.amazon.flex.scheduling.offers.offerdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfferDetailsMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferGroupMetricKeys;", "", "<init>", "()V", "SDK", "", "SCHEDULE_OFFER_TYPE_GROUP", "UI_FEATURE_TYPE", "ACCESSIBILITY_INFO", OfferGroupMetricKeys.HAS_FEATURES, OfferGroupMetricKeys.EMPTY, "NONE", "STEM_IN_DISTANCE_DISPLAYED", "STEM_IN_TRAVEL_DISTANCE_DISPLAYED", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfferGroupMetricKeys {
    public static final int $stable = 0;
    public static final String ACCESSIBILITY_INFO = "AccessibilityInfo";
    public static final String EMPTY = "EMPTY";
    public static final String HAS_FEATURES = "HAS_FEATURES";
    public static final OfferGroupMetricKeys INSTANCE = new OfferGroupMetricKeys();
    public static final String NONE = "NONE";
    public static final String SCHEDULE_OFFER_TYPE_GROUP = "GROUP";
    public static final String SDK = "FSOffers";
    public static final String STEM_IN_DISTANCE_DISPLAYED = "StemInDistanceDisplayed";
    public static final String STEM_IN_TRAVEL_DISTANCE_DISPLAYED = "StemInTravelDistanceDisplayed";
    public static final String UI_FEATURE_TYPE = "OfferGroupDetails";

    private OfferGroupMetricKeys() {
    }
}
