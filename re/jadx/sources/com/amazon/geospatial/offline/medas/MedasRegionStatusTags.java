package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRegionStatusTags;", "", "<init>", "(Ljava/lang/String;I)V", "RECOMMENDED_BY_SERVICE_AREA", "REQUESTED_BY_USER", "EVICTED_FROM_OFFLINE_WORLD", "DEVICE_MAPS_IN_SYNC", "DEVICE_MAPS_NEEDS_EVICT_INSTALL", "DEVICE_MAPS_NEEDS_UPGRADE", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MedasRegionStatusTags {
    RECOMMENDED_BY_SERVICE_AREA,
    REQUESTED_BY_USER,
    EVICTED_FROM_OFFLINE_WORLD,
    DEVICE_MAPS_IN_SYNC,
    DEVICE_MAPS_NEEDS_EVICT_INSTALL,
    DEVICE_MAPS_NEEDS_UPGRADE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MedasRegionStatusTags> getEntries() {
        return $ENTRIES;
    }
}
