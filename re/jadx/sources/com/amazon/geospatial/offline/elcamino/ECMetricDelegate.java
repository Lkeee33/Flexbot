package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.mapsv2.internal.mapbox.IMetricRecorder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ECMetricDelegate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JX\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/ECMetricDelegate;", "Lcom/amazon/geospatial/offline/elcamino/MetricDelegate;", "metricsRecorder", "Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;", "<init>", "(Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;)V", "sdkMadeNetworkCallToService", "", "networkService", "", "callPath", "dataLength", "", "wireDuration", "", "totalDuration", "success", "", "statusCode", "statusMessage", "retries", "client", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ECMetricDelegate implements MetricDelegate {
    private final IMetricRecorder metricsRecorder;

    public ECMetricDelegate(IMetricRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.metricsRecorder = metricsRecorder;
    }

    @Override // com.amazon.geospatial.offline.elcamino.MetricDelegate
    public void sdkMadeNetworkCallToService(String networkService, String callPath, int dataLength, long wireDuration, long totalDuration, boolean success, String statusCode, String statusMessage, int retries, String client) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(callPath, "callPath");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(client, "client");
        IMetricRecorder.sdkMadeNetworkCallToService$default(this.metricsRecorder, networkService, callPath, dataLength, wireDuration, totalDuration, success, statusCode, statusMessage, retries, client, null, null, 3072, null);
    }
}
