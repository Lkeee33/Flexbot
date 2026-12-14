package com.amazon.geo.client.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GroundControlGetRouteAndGuidanceCallback {
    public abstract void onError(ApiDataSource apiDataSource, NavigateRouteError navigateRouteError, String str, int i2, ArrayList<OfflineRegionMatch> arrayList);

    public abstract void onRetrying(ApiDataSource apiDataSource, NavigateRouteError navigateRouteError, String str, int i2);

    public abstract void onSubsequentHybridResponse(ApiDataSource apiDataSource, ApiDataSource apiDataSource2, GroundControlGetRouteAndGuidanceResponse groundControlGetRouteAndGuidanceResponse);

    public abstract void onSuccess(ApiDataSource apiDataSource, GroundControlGetRouteAndGuidanceResponse groundControlGetRouteAndGuidanceResponse);
}
