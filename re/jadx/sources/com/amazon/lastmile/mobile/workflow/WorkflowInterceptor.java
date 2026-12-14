package com.amazon.lastmile.mobile.workflow;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowInterceptor.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002JW\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0016\u0010\b\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\nH\u0016¢\u0006\u0002\u0010\u000bJE\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010Jr\u0010\u0011\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0014\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\nH\u0096@¢\u0006\u0002\u0010\u0018J\u0080\u0001\u0010\u0019\u001a\u00020\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r2\u0014\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\nH\u0096@¢\u0006\u0002\u0010\u001aJr\u0010\u001b\u001a\u00020\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0014\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\nH\u0016¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/WorkflowInterceptor;", "WorkflowOutputT", "", "start", "", "Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;", "workflow", "Lcom/amazon/lastmile/mobile/workflow/Workflow;", "initial", "next", "Lkotlin/Function0;", "(Lcom/amazon/lastmile/mobile/workflow/Workflow;[Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;Lkotlin/jvm/functions/Function0;)[Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;", "finish", "Lkotlin/Result;", "output", "finish-mYkaXTg", "(Lcom/amazon/lastmile/mobile/workflow/Workflow;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "before", "screen", "backStack", "Lcom/amazon/lastmile/mobile/workflow/BackStack;", "complete", "Lkotlin/Function1;", "", "(Lcom/amazon/lastmile/mobile/workflow/Workflow;Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;Lcom/amazon/lastmile/mobile/workflow/BackStack;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", "(Lcom/amazon/lastmile/mobile/workflow/Workflow;Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;Ljava/lang/Object;Lcom/amazon/lastmile/mobile/workflow/BackStack;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "throwable", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WorkflowInterceptor<WorkflowOutputT> {

    /* JADX INFO: compiled from: WorkflowInterceptor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <WorkflowOutputT> Object after(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, Object obj, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<? super Unit> continuation) {
            return WorkflowInterceptor.super.after(workflow, workflowScreen, obj, backStack, function1, function0, continuation);
        }

        @Deprecated
        public static <WorkflowOutputT> Object before(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<Object> continuation) {
            return WorkflowInterceptor.super.before(workflow, workflowScreen, backStack, function1, function0, continuation);
        }

        @Deprecated
        public static <WorkflowOutputT> void error(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, Throwable throwable, WorkflowScreen<?, ?> screen, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> complete, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
            Intrinsics.checkNotNullParameter(workflow, "workflow");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(screen, "screen");
            Intrinsics.checkNotNullParameter(backStack, "backStack");
            Intrinsics.checkNotNullParameter(complete, "complete");
            Intrinsics.checkNotNullParameter(next, "next");
            WorkflowInterceptor.super.error(workflow, throwable, screen, backStack, complete, next);
        }

        @Deprecated
        /* JADX INFO: renamed from: finish-mYkaXTg, reason: not valid java name */
        public static <WorkflowOutputT> Object m13604finishmYkaXTg(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, Object obj, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
            Intrinsics.checkNotNullParameter(workflow, "workflow");
            Intrinsics.checkNotNullParameter(next, "next");
            return WorkflowInterceptor.super.mo13595finishmYkaXTg(workflow, obj, next);
        }

        @Deprecated
        public static <WorkflowOutputT> WorkflowScreen<?, ?>[] start(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?>[] initial, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
            Intrinsics.checkNotNullParameter(workflow, "workflow");
            Intrinsics.checkNotNullParameter(initial, "initial");
            Intrinsics.checkNotNullParameter(next, "next");
            return WorkflowInterceptor.super.start(workflow, initial, next);
        }
    }

    static /* synthetic */ <WorkflowOutputT> Object after$suspendImpl(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, Object obj, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<? super Unit> continuation) {
        Object objAfter = function0.invoke().after(workflow, workflowScreen, obj, backStack, function1, function0, continuation);
        return objAfter == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAfter : Unit.INSTANCE;
    }

    static /* synthetic */ <WorkflowOutputT> Object before$suspendImpl(WorkflowInterceptor<WorkflowOutputT> workflowInterceptor, Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<Object> continuation) {
        return function0.invoke().before(workflow, workflowScreen, backStack, function1, function0, continuation);
    }

    default Object after(Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, Object obj, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<? super Unit> continuation) {
        return after$suspendImpl(this, workflow, workflowScreen, obj, backStack, function1, function0, continuation);
    }

    default Object before(Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?> workflowScreen, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> function1, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> function0, Continuation<Object> continuation) {
        return before$suspendImpl(this, workflow, workflowScreen, backStack, function1, function0, continuation);
    }

    default void error(Workflow<WorkflowOutputT> workflow, Throwable throwable, WorkflowScreen<?, ?> screen, BackStack<WorkflowScreen<?, ?>> backStack, Function1<? super Result<? extends WorkflowOutputT>, Unit> complete, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(backStack, "backStack");
        Intrinsics.checkNotNullParameter(complete, "complete");
        Intrinsics.checkNotNullParameter(next, "next");
        next.invoke().error(workflow, throwable, screen, backStack, complete, next);
    }

    /* JADX INFO: renamed from: finish-mYkaXTg */
    default Object mo13595finishmYkaXTg(Workflow<WorkflowOutputT> workflow, Object output, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(next, "next");
        return next.invoke().mo13595finishmYkaXTg(workflow, output, next);
    }

    default WorkflowScreen<?, ?>[] start(Workflow<WorkflowOutputT> workflow, WorkflowScreen<?, ?>[] initial, Function0<? extends WorkflowInterceptor<WorkflowOutputT>> next) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(next, "next");
        return next.invoke().start(workflow, initial, next);
    }
}
