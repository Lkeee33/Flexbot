package com.squareup.workflow1;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowAction.kt */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class Workflows__WorkflowActionKt {
    public static final <PropsT, StateT, OutputT> WorkflowAction<PropsT, StateT, OutputT> action(final String name, Function1<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, Unit> apply) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(apply, "apply");
        return Workflows.action(new Function0<String>() { // from class: com.squareup.workflow1.Workflows__WorkflowActionKt.action.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return name;
            }
        }, apply);
    }

    public static final <PropsT, StateT, OutputT> WorkflowAction<PropsT, StateT, OutputT> action(final Function0<String> name, final Function1<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, Unit> apply) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(apply, "apply");
        return new WorkflowAction<PropsT, StateT, OutputT>() { // from class: com.squareup.workflow1.Workflows__WorkflowActionKt.action.2
            @Override // com.squareup.workflow1.WorkflowAction
            public final void apply(WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater updater) {
                Intrinsics.checkNotNullParameter(updater, "<this>");
                apply.invoke(updater);
            }

            public final String toString() {
                return "WorkflowAction(" + name.invoke() + ")@" + hashCode();
            }
        };
    }

    public static /* synthetic */ WorkflowAction action$default(String str, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return Workflows.action(str, function1);
    }

    public static final <PropsT, StateT, OutputT> Pair<StateT, WorkflowOutput<OutputT>> applyTo(WorkflowAction<? super PropsT, StateT, ? extends OutputT> workflowAction, PropsT propst, StateT statet) {
        Intrinsics.checkNotNullParameter(workflowAction, "<this>");
        WorkflowAction<? super Object, StateT, ? extends Object>.Updater updater = new WorkflowAction.Updater(workflowAction, propst, statet);
        workflowAction.apply(updater);
        return new Pair<>(updater.state, updater.maybeOutput);
    }
}
