package com.withpersona.sdk2.inquiry.workflows;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: WorkflowUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WorkflowUtilsKt {
    public static final NamedWorkflowWorker<Object> asNamedWorker(WorkflowWorker<?> workflowWorker, String name) {
        Intrinsics.checkNotNullParameter(workflowWorker, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return new NamedWorkflowWorker<>(workflowWorker, name);
    }

    public static final /* synthetic */ <OutputT> WorkflowWorker<OutputT> asWorker(Flow<? extends OutputT> flow, String name) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return new FlowWorkflowWorker(name, flow);
    }
}
