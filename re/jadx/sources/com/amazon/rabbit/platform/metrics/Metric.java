package com.amazon.rabbit.platform.metrics;

import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MetricsAspect.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(MetricsAspectAdapter.class)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/Metric;", "", "execute", "", "eventManager", "Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;", "parameterParser", "Lkotlin/Function2;", "Lcom/google/gson/JsonElement;", "Lkotlin/coroutines/Continuation;", "Lcom/amazon/rabbit/asl/interpreter/ParameterParser;", "context", "Lcom/amazon/rabbit/platform/metrics/MetricContext;", "(Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;Lkotlin/jvm/functions/Function2;Lcom/amazon/rabbit/platform/metrics/MetricContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Metric {
    Object execute(PlatformEventManager platformEventManager, Function2<? super JsonElement, ? super Continuation<? super JsonElement>, ? extends Object> function2, MetricContext metricContext, Continuation<? super Unit> continuation);
}
