package com.amazon.flex.scheduling.data.metrics.minerva;

import com.amazon.flex.scheduling.analytics.metrics.NetworkMetric;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* JADX INFO: compiled from: MinervaMetricRepository.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"recordOperationMetric", "", "Lcom/amazon/flex/scheduling/data/metrics/minerva/MinervaMetricRepository;", "durationMillis", "", "success", "statusCode", "", "operation", "", "(Lcom/amazon/flex/scheduling/data/metrics/minerva/MinervaMetricRepository;DDJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MinervaMetricRepositoryKt {
    public static final Object recordOperationMetric(MinervaMetricRepository minervaMetricRepository, double d2, double d3, long j2, String str, Continuation<? super Unit> continuation) {
        Object objAggregateMetric = minervaMetricRepository.aggregateMetric(new NetworkMetric(j2, d3, d2, str), continuation);
        return objAggregateMetric == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAggregateMetric : Unit.INSTANCE;
    }
}
