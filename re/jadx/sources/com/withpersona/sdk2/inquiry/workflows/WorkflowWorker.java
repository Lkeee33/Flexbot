package com.withpersona.sdk2.inquiry.workflows;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: WorkflowWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface WorkflowWorker<OutputT> {
    static /* synthetic */ boolean access$isOneShot$jd(WorkflowWorker workflowWorker) {
        workflowWorker.getClass();
        return false;
    }

    default boolean doesSameWorkAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker.getClass() == getClass();
    }

    default boolean isOneShot() {
        return false;
    }

    default boolean isSameWorkerAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return Intrinsics.areEqual(this, otherWorker);
    }

    Flow<OutputT> run();
}
