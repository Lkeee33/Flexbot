package com.amazon.geospatial.offline.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RegionListType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/shared/RegionListType;", "", "<init>", "(Ljava/lang/String;I)V", "DOWNLOADED_ONLY", "AVAILABLE_ONLY", "DOWNLOADED_AND_AVAILABLE_ONLY", "FULL", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RegionListType {
    DOWNLOADED_ONLY,
    AVAILABLE_ONLY,
    DOWNLOADED_AND_AVAILABLE_ONLY,
    FULL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RegionListType> getEntries() {
        return $ENTRIES;
    }
}
