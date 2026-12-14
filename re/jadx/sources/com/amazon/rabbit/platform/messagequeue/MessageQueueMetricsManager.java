package com.amazon.rabbit.platform.messagequeue;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.platform.messagebus.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageQueueMetricsManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageQueueMetricsManager;", "", "createEnqueueMetrics", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "serviceName", "", "message", "Lcom/amazon/rabbit/platform/messagebus/Message;", "createDequeueMetrics", "Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;", "createBrokerConnectionMetrics", "source", "createReadMetrics", "createMessageQueueDeletedMetric", "queueName", "addReasonCode", "event", "reasonCode", "addCountMetric", "count", "", "addEligibleCountMetric", "emitWithSuccess", "", "emitWithFailure", "exception", "Ljava/lang/Exception;", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageQueueMetricsManager {

    /* JADX INFO: compiled from: MessageQueueMetricsManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IRabbitEvent addEligibleCountMetric(MessageQueueMetricsManager messageQueueMetricsManager, IRabbitEvent event, int i2) {
            Intrinsics.checkNotNullParameter(event, "event");
            return MessageQueueMetricsManager.super.addEligibleCountMetric(event, i2);
        }
    }

    IRabbitEvent addCountMetric(IRabbitEvent event, int count);

    default IRabbitEvent addEligibleCountMetric(IRabbitEvent event, int count) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event;
    }

    IRabbitEvent addReasonCode(IRabbitEvent event, String reasonCode);

    IRabbitEvent createBrokerConnectionMetrics(String source);

    IRabbitEvent createDequeueMetrics(String serviceName, MessageQueue.Message message);

    IRabbitEvent createEnqueueMetrics(String serviceName, Message message);

    IRabbitEvent createMessageQueueDeletedMetric(String queueName);

    IRabbitEvent createReadMetrics(String serviceName, MessageQueue.Message message);

    void emitWithFailure(IRabbitEvent event, Exception exception);

    void emitWithSuccess(IRabbitEvent event);
}
