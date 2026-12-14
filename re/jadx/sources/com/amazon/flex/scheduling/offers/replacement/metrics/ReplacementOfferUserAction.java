package com.amazon.flex.scheduling.offers.replacement.metrics;

import com.amazon.rabbit.geostudio.gateway.IncidentAbandonmentMetric;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferReplacementMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/metrics/ReplacementOfferUserAction;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT", "DECLINED", IncidentAbandonmentMetric.REASON_DISMISSED, "EXPIRED", "OPENED_DELIVERY_REQUEST_FAQ", "OPENED_LARGE_VEHICLE_INFO", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReplacementOfferUserAction {
    ACCEPT,
    DECLINED,
    DISMISSED,
    EXPIRED,
    OPENED_DELIVERY_REQUEST_FAQ,
    OPENED_LARGE_VEHICLE_INFO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ReplacementOfferUserAction> getEntries() {
        return $ENTRIES;
    }
}
