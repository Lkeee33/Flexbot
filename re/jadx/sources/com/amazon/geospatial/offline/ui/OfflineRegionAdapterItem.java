package com.amazon.geospatial.offline.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: OfflineRegionAdapterItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionAdapterItem;", "", "<init>", "()V", "getAdapterItemType", "", "getSectionOrder", "Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfflineRegionAdapterItem implements Comparable<OfflineRegionAdapterItem> {
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_ITEM = 1;

    public abstract int getAdapterItemType();

    public abstract OfflineRegionHeaderSectionOrderEnum getSectionOrder();
}
