package com.squareup.workflow1;

import kotlin.Metadata;

/* JADX INFO: compiled from: Workflow.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Workflow<PropsT, OutputT, RenderingT> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Workflow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/squareup/workflow1/Workflow$Companion;", "", "()V", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    StatefulWorkflow<PropsT, ?, OutputT, RenderingT> asStatefulWorkflow();
}
