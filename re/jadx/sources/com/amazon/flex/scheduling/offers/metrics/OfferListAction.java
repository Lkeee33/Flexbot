package com.amazon.flex.scheduling.offers.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferListMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/metrics/OfferListAction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ACCEPT", "FILTER_PILL_HEADER", "FILTER_PILL_TIME", "FILTER_PILL_SERVICE_AREA", "FILTER_PILL_DELIVERY", "FILTER_PILL_DURATION_RANGE", "GET", "RECORD_OFFER_INTEREST", "REJECT", "CURRENT_REQUESTS_HEADER", "VALIDATION", "WITHDRAW_OFFER_INTEREST", "CHANCE_INDICATOR_MESSAGE_BANNER", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferListAction {
    ACCEPT("accept"),
    FILTER_PILL_HEADER("FilterPillHeader"),
    FILTER_PILL_TIME("FilterPillTime"),
    FILTER_PILL_SERVICE_AREA("FilterPillService"),
    FILTER_PILL_DELIVERY("FilterPillDelivery"),
    FILTER_PILL_DURATION_RANGE("FilterPillDurationRange"),
    GET("get"),
    RECORD_OFFER_INTEREST("recordOfferInterest"),
    REJECT("reject"),
    CURRENT_REQUESTS_HEADER("CurrentRequestsHeader"),
    VALIDATION("validation"),
    WITHDRAW_OFFER_INTEREST("withdrawOfferInterest"),
    CHANCE_INDICATOR_MESSAGE_BANNER("ChanceIndicatorMessageBanner");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OfferListAction(String str) {
        this.value = str;
    }

    public static EnumEntries<OfferListAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
