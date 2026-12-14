package com.amazon.geo.client.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GroundControlBatchGetRouteAndGuidanceCallback {
    public abstract void onError(ApiDataSource apiDataSource, NavigateRouteError navigateRouteError, String str, int i2, ArrayList<OfflineRegionMatch> arrayList);

    public abstract void onSuccess(ApiDataSource apiDataSource, GroundControlBatchGetRouteAndGuidanceResponse groundControlBatchGetRouteAndGuidanceResponse);
}
