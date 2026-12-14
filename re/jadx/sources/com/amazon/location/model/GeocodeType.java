package com.amazon.location.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeocodeType.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/location/model/GeocodeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ENTRANCE", "CENTROID", "DELIVERY_POINT", "ROAD_ENTRY", "DELIVERY_POINT_2", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GeocodeType {
    ENTRANCE(com.amazon.transportstops.model.GeocodeType.ENTRANCE),
    CENTROID(com.amazon.transportstops.model.GeocodeType.CENTROID),
    DELIVERY_POINT(com.amazon.transportstops.model.GeocodeType.DELIVERY_POINT),
    ROAD_ENTRY(com.amazon.transportstops.model.GeocodeType.ROAD_ENTRY),
    DELIVERY_POINT_2("DELIVERY_POINT");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    GeocodeType(String str) {
        this.value = str;
    }

    public static EnumEntries<GeocodeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
