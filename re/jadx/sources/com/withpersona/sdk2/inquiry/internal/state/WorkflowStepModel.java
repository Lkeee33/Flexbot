package com.withpersona.sdk2.inquiry.internal.state;

import com.squareup.workflow1.StatefulWorkflow;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WorkflowStepModel.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface WorkflowStepModel<PropsT, StateT, OutputT> extends IntermediateStepModel {
    StatefulWorkflow<PropsT, StateT, OutputT, Object> getChild();

    Function1<OutputT, Unit> getHandler();

    PropsT getProps();
}
