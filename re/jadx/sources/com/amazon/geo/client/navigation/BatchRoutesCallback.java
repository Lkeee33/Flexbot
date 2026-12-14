package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class BatchRoutesCallback {
    public abstract void onBatchRoutesFailed(BatchFetchError batchFetchError);

    public abstract void onBatchRoutesFetched(BatchFetchResult batchFetchResult);
}
