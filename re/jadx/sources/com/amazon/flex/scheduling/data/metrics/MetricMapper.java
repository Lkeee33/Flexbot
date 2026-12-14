package com.amazon.flex.scheduling.data.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: MetricMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/MetricMapper;", "Metric", "Event", "", "create", "metric", "(Ljava/lang/Object;)Ljava/lang/Object;", "aggregate", "", "event", "(Ljava/lang/Object;Ljava/lang/Object;)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricMapper<Metric, Event> {
    void aggregate(Metric metric, Event event);

    Event create(Metric metric);
}
