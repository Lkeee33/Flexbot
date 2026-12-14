package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import com.amazon.flex.scheduling.analytics.metrics.Metric;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinervaMetricStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/MinervaMetricStore;", "", "clear", "", "getAll", "", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "put", "key", "Lcom/amazon/flex/scheduling/analytics/metrics/Metric;", "value", "peek", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MinervaMetricStore {
    void clear();

    List<MetricEvent> getAll();

    MetricEvent peek(Metric key);

    void put(Metric key, MetricEvent value);
}
