package com.amazon.flex.scheduling.offers.metrics;

import com.amazon.flex.scheduling.dashboard.metrics.TodayDashboardMetricsFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferListMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/metrics/OfferListDisplayType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALL", "EXCLUSIVE", "FILTERED_NON_EXCLUSIVE", "VISIBLE_NON_EXCLUSIVE", "REQUESTED_NON_EXCLUSIVE", "WITH_ROUTE_ESTIMATES", "WITH_ACCESSIBILITY_INFO", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferListDisplayType {
    ALL("All"),
    EXCLUSIVE(TodayDashboardMetricsFactory.EXCLUSIVE),
    FILTERED_NON_EXCLUSIVE("FilteredNonExclusive"),
    VISIBLE_NON_EXCLUSIVE("VisibleNonExclusive"),
    REQUESTED_NON_EXCLUSIVE("RequestedNonExclusive"),
    WITH_ROUTE_ESTIMATES("WithRouteEstimates"),
    WITH_ACCESSIBILITY_INFO("WithAccessibilityInfo");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OfferListDisplayType(String str) {
        this.value = str;
    }

    public static EnumEntries<OfferListDisplayType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
