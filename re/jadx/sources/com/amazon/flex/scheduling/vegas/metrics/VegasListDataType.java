package com.amazon.flex.scheduling.vegas.metrics;

import com.amazon.flex.scheduling.unified.endofroute.EndOfRouteUIMetrics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VegasMetricKeys.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/metrics/VegasListDataType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ERROR_CONTENT", "OFFER_LOOKUP", "CURRENT_REQUESTS", "RESERVE_NOW", "RESERVE_NOW_DETAILS", "REQUEST", "END_OF_ROUTE", "INCREMENTAL_OFFER_DETAILS", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VegasListDataType {
    ERROR_CONTENT("ErrorContent"),
    OFFER_LOOKUP("OfferLookup"),
    CURRENT_REQUESTS("CurrentRequests"),
    RESERVE_NOW("ReserveNow"),
    RESERVE_NOW_DETAILS("ReserveNowDetails"),
    REQUEST("Request"),
    END_OF_ROUTE(EndOfRouteUIMetrics.TYPE_END_OF_ROUTE),
    INCREMENTAL_OFFER_DETAILS("IncrementalOfferDetails");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    VegasListDataType(String str) {
        this.value = str;
    }

    public static EnumEntries<VegasListDataType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
