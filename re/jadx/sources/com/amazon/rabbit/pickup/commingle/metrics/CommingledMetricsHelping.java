package com.amazon.rabbit.pickup.commingle.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: CommingledMetricsHelping.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/metrics/CommingledMetricsHelping;", "", "recordPageStartedEvent", "", "pageName", "", "workflowType", "methodType", "recordPageFinishedEvent", "recordTappedUIEvent", "uiName", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CommingledMetricsHelping {
    void recordPageFinishedEvent(String pageName, String workflowType, String methodType);

    void recordPageStartedEvent(String pageName, String workflowType, String methodType);

    void recordTappedUIEvent(String uiName, String workflowType, String methodType);
}
