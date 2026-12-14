package com.amazon.flex.scheduling.data.offer.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/AsyncOfferDataset;", "", "<init>", "(Ljava/lang/String;I)V", "STATION_STATUS_INFO", "INSTANT_OFFER_POPULARITY_INFO", "DELIVERY_AREA_GEOJSON", "ACCESS_POINT_INFO", "INSTANT_OFFER_COVERAGE_MAP", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AsyncOfferDataset {
    STATION_STATUS_INFO,
    INSTANT_OFFER_POPULARITY_INFO,
    DELIVERY_AREA_GEOJSON,
    ACCESS_POINT_INFO,
    INSTANT_OFFER_COVERAGE_MAP;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AsyncOfferDataset> getEntries() {
        return $ENTRIES;
    }
}
