package com.amazon.rabbit.android.data.stops.model;

import com.amazon.rabbit.itinerarycontract.PlaceTag;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PlaceCategory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/PlaceCategory;", "", "tag", "Lcom/amazon/rabbit/itinerarycontract/PlaceTag;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/itinerarycontract/PlaceTag;)V", "getTag$public_release", "()Lcom/amazon/rabbit/itinerarycontract/PlaceTag;", "APARTMENT", "BUSINESS", "SINGLE_FAMILY", "UNKNOWN", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PlaceCategory {
    APARTMENT(PlaceTag.APARTMENT),
    BUSINESS(PlaceTag.BUSINESS),
    SINGLE_FAMILY(PlaceTag.SINGLE_FAMILY_HOME),
    UNKNOWN(null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final PlaceTag tag;

    PlaceCategory(PlaceTag placeTag) {
        this.tag = placeTag;
    }

    public static EnumEntries<PlaceCategory> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getTag$public_release, reason: from getter */
    public final PlaceTag getTag() {
        return this.tag;
    }
}
