package com.amazon.rabbit.android.util.cache;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AssetCache.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_ON_DELIVERY", "POLAROID", "REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY", "HISTORICAL_POD_GUIDANCE", "REUSABLE_PHOTO_COMPONENT_LOCKBOX_HUB_DELIVERY", "REUSABLE_PHOTO_COMPONENT_PHOTO_ON_NON_DELIVERY", "REUSABLE_PHOTO_COMPONENT_PHOTO_ON_NON_PICKUP", "REUSABLE_PHOTO_COMPONENT_PHOTO_OF_DEPARTURE_SHEET", "REUSABLE_PHOTO_COMPONENT_ITEM_VERIFICATION", "REUSABLE_PHOTO_COMPONENT_SERVICE_PHOTO", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AssetCacheType {
    PHOTO_ON_DELIVERY,
    POLAROID,
    REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY,
    HISTORICAL_POD_GUIDANCE,
    REUSABLE_PHOTO_COMPONENT_LOCKBOX_HUB_DELIVERY,
    REUSABLE_PHOTO_COMPONENT_PHOTO_ON_NON_DELIVERY,
    REUSABLE_PHOTO_COMPONENT_PHOTO_ON_NON_PICKUP,
    REUSABLE_PHOTO_COMPONENT_PHOTO_OF_DEPARTURE_SHEET,
    REUSABLE_PHOTO_COMPONENT_ITEM_VERIFICATION,
    REUSABLE_PHOTO_COMPONENT_SERVICE_PHOTO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AssetCacheType> getEntries() {
        return $ENTRIES;
    }
}
