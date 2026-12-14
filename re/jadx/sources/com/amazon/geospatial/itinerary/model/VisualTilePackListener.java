package com.amazon.geospatial.itinerary.model;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: VisualTilePackListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/VisualTilePackListener;", "", "onTilePackDownloaded", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geospatial/itinerary/model/TilePackMergedCallback;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VisualTilePackListener {
    void onTilePackDownloaded(String path, TilePackMergedCallback callback);
}
