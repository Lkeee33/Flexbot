package com.amazon.geostudio.sdk.metrics;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeoStudioMetricRecorder.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH&J,\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/metrics/GeoStudioMetricRecorder;", "", "recordCount", "", "name", "", "value", "", "dimensions", "", "recordTimer", "milliseconds", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeoStudioMetricRecorder {
    void recordCount(String name, int value, Map<String, String> dimensions);

    void recordTimer(String name, int milliseconds, Map<String, String> dimensions);
}
