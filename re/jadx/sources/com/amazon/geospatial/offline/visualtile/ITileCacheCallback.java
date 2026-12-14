package com.amazon.geospatial.offline.visualtile;

import java.util.List;

/* JADX INFO: compiled from: ITileCacheCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/ITileCacheCallback;", "", "onCachedDataAvailable", "", "regionIds", "", "", "tileIds", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITileCacheCallback {
    void onCachedDataAvailable(List<Long> regionIds, List<Long> tileIds);
}
