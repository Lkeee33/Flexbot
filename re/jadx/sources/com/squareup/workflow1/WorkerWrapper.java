package com.squareup.workflow1;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WorkerWrapper<T, R> implements Worker<R> {
    public final Flow<R> flow;
    public final Worker<T> wrapped;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkerWrapper(Worker<? extends T> wrapped, Flow<? extends R> flow) {
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.wrapped = wrapped;
        this.flow = flow;
    }

    public static WorkerWrapper copy$default(WorkerWrapper workerWrapper, Worker wrapped, Flow flow, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wrapped = workerWrapper.wrapped;
        }
        if ((i2 & 2) != 0) {
            flow = workerWrapper.flow;
        }
        workerWrapper.getClass();
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(flow, "flow");
        return new WorkerWrapper(wrapped, flow);
    }

    @Override // com.squareup.workflow1.Worker
    public final boolean doesSameWorkAs(Worker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (otherWorker instanceof WorkerWrapper) {
            return this.wrapped.doesSameWorkAs(((WorkerWrapper) otherWorker).wrapped);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkerWrapper)) {
            return false;
        }
        WorkerWrapper workerWrapper = (WorkerWrapper) obj;
        return Intrinsics.areEqual(this.wrapped, workerWrapper.wrapped) && Intrinsics.areEqual(this.flow, workerWrapper.flow);
    }

    public final int hashCode() {
        return this.flow.hashCode() + (this.wrapped.hashCode() * 31);
    }

    @Override // com.squareup.workflow1.Worker
    public final Flow<R> run() {
        return this.flow;
    }

    public final String toString() {
        return "WorkerWrapper(" + this.wrapped + ')';
    }
}
