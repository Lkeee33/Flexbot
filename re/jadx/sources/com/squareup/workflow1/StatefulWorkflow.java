package com.squareup.workflow1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StatefulWorkflow.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u0001*\u0006\b\u0003\u0010\u0004 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/squareup/workflow1/StatefulWorkflow;", "PropsT", "StateT", "OutputT", "RenderingT", "Lcom/squareup/workflow1/Workflow;", "<init>", "()V", "RenderContext", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class StatefulWorkflow<PropsT, StateT, OutputT, RenderingT> implements Workflow<PropsT, OutputT, RenderingT> {

    /* JADX INFO: compiled from: StatefulWorkflow.kt */
    public final class RenderContext implements BaseRenderContext<PropsT, StateT, OutputT> {
        public final /* synthetic */ BaseRenderContext<PropsT, StateT, OutputT> $$delegate_0;

        public RenderContext(BaseRenderContext baseContext, StatefulWorkflow this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(baseContext, "baseContext");
            this.$$delegate_0 = baseContext;
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final Function0<Unit> eventHandler(Function0<String> name, Function1<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5, E6, E7, E8, E9, E10> Function10<E1, E2, E3, E4, E5, E6, E7, E8, E9, E10, Unit> eventHandler(Function0<String> name, Function11<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, ? super E6, ? super E7, ? super E8, ? super E9, ? super E10, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <EventT> Function1<EventT, Unit> eventHandler(Function0<String> name, Function2<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super EventT, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2> Function2<E1, E2, Unit> eventHandler(Function0<String> name, Function3<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3> Function3<E1, E2, E3, Unit> eventHandler(Function0<String> name, Function4<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4> Function4<E1, E2, E3, E4, Unit> eventHandler(Function0<String> name, Function5<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5> Function5<E1, E2, E3, E4, E5, Unit> eventHandler(Function0<String> name, Function6<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5, E6> Function6<E1, E2, E3, E4, E5, E6, Unit> eventHandler(Function0<String> name, Function7<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, ? super E6, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5, E6, E7> Function7<E1, E2, E3, E4, E5, E6, E7, Unit> eventHandler(Function0<String> name, Function8<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, ? super E6, ? super E7, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5, E6, E7, E8> Function8<E1, E2, E3, E4, E5, E6, E7, E8, Unit> eventHandler(Function0<String> name, Function9<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, ? super E6, ? super E7, ? super E8, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <E1, E2, E3, E4, E5, E6, E7, E8, E9> Function9<E1, E2, E3, E4, E5, E6, E7, E8, E9, Unit> eventHandler(Function0<String> name, Function10<? super WorkflowAction<? super PropsT, StateT, ? extends OutputT>.Updater, ? super E1, ? super E2, ? super E3, ? super E4, ? super E5, ? super E6, ? super E7, ? super E8, ? super E9, Unit> update) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(update, "update");
            return this.$$delegate_0.eventHandler(name, update);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final Sink<WorkflowAction<? super PropsT, StateT, ? extends OutputT>> getActionSink() {
            return this.$$delegate_0.getActionSink();
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final <ChildPropsT, ChildOutputT, ChildRenderingT> ChildRenderingT renderChild(Workflow<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT childpropst, String key, Function1<? super ChildOutputT, ? extends WorkflowAction<? super PropsT, StateT, ? extends OutputT>> handler) {
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(handler, "handler");
            return (ChildRenderingT) this.$$delegate_0.renderChild(child, childpropst, key, handler);
        }

        @Override // com.squareup.workflow1.BaseRenderContext
        public final void runningSideEffect(String key, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> sideEffect) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
            this.$$delegate_0.runningSideEffect(key, sideEffect);
        }
    }

    @Override // com.squareup.workflow1.Workflow
    public final StatefulWorkflow<PropsT, StateT, OutputT, RenderingT> asStatefulWorkflow() {
        return this;
    }

    public abstract StateT initialState(PropsT propst, Snapshot snapshot);

    public StateT onPropsChanged(PropsT propst, PropsT propst2, StateT statet) {
        return statet;
    }

    public abstract RenderingT render(PropsT propst, StateT statet, StatefulWorkflow<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT>.RenderContext renderContext);

    public abstract Snapshot snapshotState(StateT statet);
}
