package com.amazon.rabbit.android.communication.business;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationMetricsHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"updateConversationMetricsEvent", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "event", "operationResult", "", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConversationMetricsHelperKt {
    public static final RabbitMetric updateConversationMetricsEvent(RabbitMetric event, String operationResult) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(operationResult, "operationResult");
        event.addAttribute(EventAttributes.STOP_TIME, String.valueOf(System.currentTimeMillis()));
        event.addAttribute(EventAttributes.FAILURE_REASON, operationResult);
        return event;
    }
}
