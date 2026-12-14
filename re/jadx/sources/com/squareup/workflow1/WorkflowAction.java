package com.squareup.workflow1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowAction.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u0000 \u0007*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u00012\u00020\u0004:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/squareup/workflow1/WorkflowAction;", "PropsT", "StateT", "OutputT", "", "<init>", "()V", "Companion", "Updater", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class WorkflowAction<PropsT, StateT, OutputT> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final WorkflowAction$Companion$NO_ACTION$1 NO_ACTION = new WorkflowAction<Object, Object, Object>() { // from class: com.squareup.workflow1.WorkflowAction$Companion$NO_ACTION$1
        @Override // com.squareup.workflow1.WorkflowAction
        public final void apply(WorkflowAction<? super Object, Object, ? extends Object>.Updater updater) {
            Intrinsics.checkNotNullParameter(updater, "<this>");
        }

        public final String toString() {
            return "WorkflowAction.noAction()";
        }
    };

    /* JADX INFO: compiled from: WorkflowAction.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/squareup/workflow1/WorkflowAction$Companion;", "", "<init>", "()V", "com/squareup/workflow1/WorkflowAction$Companion$NO_ACTION$1", "NO_ACTION", "Lcom/squareup/workflow1/WorkflowAction$Companion$NO_ACTION$1;", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: WorkflowAction.kt */
    public final class Updater {
        public WorkflowOutput<? extends OutputT> maybeOutput;
        public final PropsT props;
        public StateT state;

        public Updater(WorkflowAction this$0, PropsT propst, StateT statet) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.props = propst;
            this.state = statet;
        }

        public final void setOutput(OutputT outputt) {
            this.maybeOutput = new WorkflowOutput<>(outputt);
        }
    }

    public abstract void apply(WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater updater);
}
