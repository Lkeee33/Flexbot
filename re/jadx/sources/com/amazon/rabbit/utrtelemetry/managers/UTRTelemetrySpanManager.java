package com.amazon.rabbit.utrtelemetry.managers;

import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbit.utrtelemetry.workflows.UTRWorkflowType;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: UTRTelemetrySpanManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/managers/UTRTelemetrySpanManager;", "", "prepareNewWorkflow", "Lcom/amazon/rabbit/utrtelemetry/managers/UTRSpanBuilder;", "workflowType", "Lcom/amazon/rabbit/utrtelemetry/workflows/UTRWorkflowType;", "endWorkflow", "addAttributes", MessageBusConstant.ATTRIBUTES, "", "", "isWorkflowActive", "", "startWorkflow", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UTRTelemetrySpanManager {
    UTRTelemetrySpanManager addAttributes(UTRWorkflowType workflowType, Map<String, String> attributes);

    UTRTelemetrySpanManager endWorkflow(UTRWorkflowType workflowType);

    boolean isWorkflowActive(UTRWorkflowType workflowType);

    UTRSpanBuilder prepareNewWorkflow(UTRWorkflowType workflowType);

    UTRTelemetrySpanManager startWorkflow(UTRWorkflowType workflowType);

    UTRTelemetrySpanManager startWorkflow(UTRWorkflowType workflowType, Map<String, String> attributes);
}
