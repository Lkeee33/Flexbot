package com.amazon.geospatial.offline.shared;

import com.amazon.geostudio.sdk.adapter.NetworkAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RegionDownloadErrorType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "IO", "OUT_OF_SPACE", "TIMEOUT", "SERVER", NetworkAdapter.NAMESPACE, "NO_WIFI", "INTERNAL", "DELETION", "MAPPACK_BUILD", "CELL_LIMIT", "UNKNOWN", "TILES", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RegionDownloadErrorType {
    IO,
    OUT_OF_SPACE,
    TIMEOUT,
    SERVER,
    NETWORK,
    NO_WIFI,
    INTERNAL,
    DELETION,
    MAPPACK_BUILD,
    CELL_LIMIT,
    UNKNOWN,
    TILES;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RegionDownloadErrorType> getEntries() {
        return $ENTRIES;
    }
}
