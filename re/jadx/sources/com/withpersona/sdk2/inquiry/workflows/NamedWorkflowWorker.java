package com.withpersona.sdk2.inquiry.workflows;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NamedWorkflowWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class NamedWorkflowWorker<OutputT> implements WorkflowWorker<OutputT> {
    public final WorkflowWorker<OutputT> innerWorker;
    public final String name;

    public NamedWorkflowWorker(WorkflowWorker innerWorker, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(innerWorker, "innerWorker");
        this.name = name;
        this.innerWorker = innerWorker;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean doesSameWorkAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!super.doesSameWorkAs(otherWorker)) {
            return false;
        }
        NamedWorkflowWorker namedWorkflowWorker = (NamedWorkflowWorker) otherWorker;
        return namedWorkflowWorker.innerWorker.doesSameWorkAs((WorkflowWorker<?>) this.innerWorker) && Intrinsics.areEqual(toString(), namedWorkflowWorker.toString());
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isOneShot() {
        return this.innerWorker.isOneShot();
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isSameWorkerAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (otherWorker instanceof NamedWorkflowWorker) {
            return Intrinsics.areEqual(this.name, ((NamedWorkflowWorker) otherWorker).name);
        }
        return false;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker, com.squareup.workflow1.Worker
    public final Flow<OutputT> run() {
        return this.innerWorker.run();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("NamedWorkflowWorker(", this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
