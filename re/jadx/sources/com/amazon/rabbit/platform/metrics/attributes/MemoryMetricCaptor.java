package com.amazon.rabbit.platform.metrics.attributes;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.platform.metrics.device.MemoryStatsManager;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryMetricCaptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/attributes/MemoryMetricCaptor;", "Lcom/amazon/rabbit/platform/metrics/attributes/MetricAttributeCaptor;", "memoryStatsManager", "Lcom/amazon/rabbit/platform/metrics/device/MemoryStatsManager;", "<init>", "(Lcom/amazon/rabbit/platform/metrics/device/MemoryStatsManager;)V", "start", "", "metric", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "(Lcom/amazon/rabbit/android/metrics/IRabbitEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MemoryMetricCaptor implements MetricAttributeCaptor {
    private final MemoryStatsManager memoryStatsManager;

    public MemoryMetricCaptor(MemoryStatsManager memoryStatsManager) {
        Intrinsics.checkNotNullParameter(memoryStatsManager, "memoryStatsManager");
        this.memoryStatsManager = memoryStatsManager;
    }

    @Override // com.amazon.rabbit.platform.metrics.attributes.MetricAttributeCaptor
    public Object start(IRabbitEvent iRabbitEvent, Continuation<? super Unit> continuation) {
        iRabbitEvent.addMetric(EventMetrics.MEMORY_START, Boxing.boxLong(this.memoryStatsManager.getTotalAppMemory()));
        return Unit.INSTANCE;
    }

    @Override // com.amazon.rabbit.platform.metrics.attributes.MetricAttributeCaptor
    public Object stop(IRabbitEvent iRabbitEvent, Continuation<? super Unit> continuation) {
        iRabbitEvent.addMetric(EventMetrics.MEMORY_END, Boxing.boxLong(this.memoryStatsManager.getTotalAppMemory()));
        return Unit.INSTANCE;
    }
}
