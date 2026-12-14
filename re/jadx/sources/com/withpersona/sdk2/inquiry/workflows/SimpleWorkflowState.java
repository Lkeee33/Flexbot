package com.withpersona.sdk2.inquiry.workflows;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowState.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/workflows/SimpleWorkflowState;", "Lcom/withpersona/sdk2/inquiry/workflows/WorkflowState;", "<init>", "()V", "workflows_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SimpleWorkflowState implements WorkflowState {
    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowState
    public final boolean isSameStateAs(WorkflowState other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getClass() == other.getClass();
    }
}
