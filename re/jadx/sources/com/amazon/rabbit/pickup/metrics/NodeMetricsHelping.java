package com.amazon.rabbit.pickup.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: NodeMetricsHelping.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/metrics/NodeMetricsHelping;", "", "recordPageStartedEvent", "", "pageName", "", "recordPageFinishedEvent", "recordTappedUIEvent", "uiName", "recordWorkflowStartMetric", "sessionId", "recordWorkflowEndMetric", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NodeMetricsHelping {
    void recordPageFinishedEvent(String pageName);

    void recordPageStartedEvent(String pageName);

    void recordTappedUIEvent(String uiName);

    void recordWorkflowEndMetric(String sessionId);

    void recordWorkflowStartMetric(String sessionId);
}
