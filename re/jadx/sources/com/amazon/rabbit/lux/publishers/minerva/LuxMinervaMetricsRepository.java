package com.amazon.rabbit.lux.publishers.minerva;

import com.amazon.minerva.client.thirdparty.api.AggregatedMetricEvent;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LuxMinervaMetricsRepository.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J*\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/LuxMinervaMetricsRepository;", "", "uploadMetrics", "", "recordMetric", "data", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "aggregateMetric", "aggEvent", "Lcom/amazon/rabbit/lux/publishers/minerva/AggEvent;", "aggregator", "Lkotlin/Function2;", "Lcom/amazon/minerva/client/thirdparty/api/AggregatedMetricEvent;", "", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxMinervaMetricsRepository {
    void aggregateMetric(AggEvent aggEvent, Function2<? super AggregatedMetricEvent, ? super Boolean, Unit> aggregator);

    void recordMetric(MetricEvent data);

    void uploadMetrics();
}
