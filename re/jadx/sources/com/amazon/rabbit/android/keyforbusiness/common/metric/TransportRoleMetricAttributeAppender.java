package com.amazon.rabbit.android.keyforbusiness.common.metric;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TransportRoleMetricAttributeAppender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/metric/TransportRoleMetricAttributeAppender;", "", "append", "", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransportRoleMetricAttributeAppender {
    Object append(RabbitMetric rabbitMetric, Continuation<? super Unit> continuation);
}
