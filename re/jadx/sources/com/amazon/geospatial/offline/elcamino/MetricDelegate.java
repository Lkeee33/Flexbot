package com.amazon.geospatial.offline.elcamino;

import kotlin.Metadata;

/* JADX INFO: compiled from: MetricDelegate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JX\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0005H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/MetricDelegate;", "", "sdkMadeNetworkCallToService", "", "networkService", "", "callPath", "dataLength", "", "wireDuration", "", "totalDuration", "success", "", "statusCode", "statusMessage", "retries", "client", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricDelegate {
    void sdkMadeNetworkCallToService(String networkService, String callPath, int dataLength, long wireDuration, long totalDuration, boolean success, String statusCode, String statusMessage, int retries, String client);
}
