package com.amazon.rabbit.utrtelemetry.workflows;

import kotlin.Metadata;

/* JADX INFO: compiled from: UTRWorkflowType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/workflows/UTRWorkflowType;", "", "spanName", "", "getSpanName", "()Ljava/lang/String;", "Lcom/amazon/rabbit/utrtelemetry/workflows/CheckinTelemetryWorkflowType;", "Lcom/amazon/rabbit/utrtelemetry/workflows/ReturnsTelemetryWorkflowType;", "Lcom/amazon/rabbit/utrtelemetry/workflows/RouteAssignmentTelemetryWorkflowType;", "Lcom/amazon/rabbit/utrtelemetry/workflows/StartWorkTelemetryWorkflowType;", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UTRWorkflowType {
    String getSpanName();
}
