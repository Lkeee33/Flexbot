package com.amazon.flex.scheduling.offers.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferListMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/offers/metrics/OfferListElement;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALERT", "EXPANDER_ROW", "FAQ_BUTTON", "FILTER_PILL", "CURRENT_REQUESTS", "LOADER", "OFFER", "PULL_TO_REFRESH", "SHOW_FILTERED", "CALENDAR", "CALENDAR_FTUX", "EXCLUSIVE_BANNER", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferListElement {
    ALERT("Alert"),
    EXPANDER_ROW("ExpanderRow"),
    FAQ_BUTTON("FAQButton"),
    FILTER_PILL("FilterPill"),
    CURRENT_REQUESTS("CurrentRequests"),
    LOADER("Loader"),
    OFFER("Offer"),
    PULL_TO_REFRESH("PullToRefresh"),
    SHOW_FILTERED("ShowFiltered"),
    CALENDAR("Calendar"),
    CALENDAR_FTUX("CalendarFtux"),
    EXCLUSIVE_BANNER("ExclusiveBanner");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OfferListElement(String str) {
        this.value = str;
    }

    public static EnumEntries<OfferListElement> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
