package com.squareup.workflow1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lcom/squareup/workflow1/TypedWorker;", "OutputT", "Lcom/squareup/workflow1/Worker;", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TypedWorker<OutputT> implements Worker<OutputT> {
    public final KType outputType;
    public final Flow<OutputT> work;

    /* JADX WARN: Multi-variable type inference failed */
    public TypedWorker(KType outputType, Flow<? extends OutputT> work) {
        Intrinsics.checkNotNullParameter(outputType, "outputType");
        Intrinsics.checkNotNullParameter(work, "work");
        this.outputType = outputType;
        this.work = work;
    }

    @Override // com.squareup.workflow1.Worker
    public final boolean doesSameWorkAs(Worker<?> worker) {
        return Worker.DefaultImpls.doesSameWorkAs(this, worker);
    }

    @Override // com.squareup.workflow1.Worker
    public final Flow<OutputT> run() {
        return this.work;
    }

    public final String toString() {
        return "TypedWorker(" + this.outputType + ')';
    }
}
