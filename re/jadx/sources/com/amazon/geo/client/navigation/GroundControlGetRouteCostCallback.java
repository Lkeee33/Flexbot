package com.amazon.geo.client.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GroundControlGetRouteCostCallback {
    public abstract void onError(ApiDataSource apiDataSource, NavigateRouteError navigateRouteError, ArrayList<DiagnosticChildren> arrayList, String str);

    public abstract void onSuccess(ApiDataSource apiDataSource, ETAUpdateResponse eTAUpdateResponse);
}
