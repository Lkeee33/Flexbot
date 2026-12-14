package com.amazon.rabbit.platform.metrics.attributes;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MetricAttributeCaptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/attributes/MetricAttributeCaptor;", "", "start", "", "metric", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "(Lcom/amazon/rabbit/android/metrics/IRabbitEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricAttributeCaptor {
    Object start(IRabbitEvent iRabbitEvent, Continuation<? super Unit> continuation);

    Object stop(IRabbitEvent iRabbitEvent, Continuation<? super Unit> continuation);
}
