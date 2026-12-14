package com.amazon.flex.scheduling.data.offer.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SupplementalOfferDetail;", "", "<init>", "(Ljava/lang/String;I)V", "STATION_ACCESSIBILITY_INFORMATION", "HISTORICAL_ROUTE_DISTANCE_RANGE", "MAX_PACKAGE_WEIGHT_AND_DIMENSIONS", "ESTIMATED_ROUTE_DISTANCE_RANGE", "BUSINESS_STOPS", "POTENTIAL_DELIVERY_ZIPCODES", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SupplementalOfferDetail {
    STATION_ACCESSIBILITY_INFORMATION,
    HISTORICAL_ROUTE_DISTANCE_RANGE,
    MAX_PACKAGE_WEIGHT_AND_DIMENSIONS,
    ESTIMATED_ROUTE_DISTANCE_RANGE,
    BUSINESS_STOPS,
    POTENTIAL_DELIVERY_ZIPCODES;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<SupplementalOfferDetail> getEntries() {
        return $ENTRIES;
    }
}
