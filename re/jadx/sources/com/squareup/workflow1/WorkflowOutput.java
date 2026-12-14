package com.squareup.workflow1;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowAction.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WorkflowOutput<OutputT> {
    public final OutputT value;

    public WorkflowOutput(OutputT outputt) {
        this.value = outputt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkflowOutput)) {
            return false;
        }
        return Intrinsics.areEqual(this.value, ((WorkflowOutput) obj).value);
    }

    public final int hashCode() {
        OutputT outputt = this.value;
        if (outputt == null) {
            return 0;
        }
        return outputt.hashCode();
    }

    public final String toString() {
        return MinervaWrapper$$ExternalSyntheticLambda4.m(new StringBuilder("WorkflowOutput("), this.value, ')');
    }
}
