package com.amazon.geospatial.itinerary.model;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: TilePackMergedCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/TilePackMergedCallback;", "", "tilePackMergedSuccessfully", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "tilePackMergeFailed", "error", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TilePackMergedCallback {
    void tilePackMergeFailed(String path, String error);

    void tilePackMergedSuccessfully(String path);
}
