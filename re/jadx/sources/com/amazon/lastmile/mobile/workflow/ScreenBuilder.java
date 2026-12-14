package com.amazon.lastmile.mobile.workflow;

import com.amazon.lastmile.mobile.workflow.WorkflowScreen;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: Workflow.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\u0002*\u0004\b\u0001\u0010\u0005*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u00042\u00020\u0006Ju\u0010\u0007\u001a\u00020\b2f\u0010\t\u001ab\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u000b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0004\u0012\u00020\b0\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00060\nj\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0001`\u000fH&¢\u0006\u0002\u0010\u0010J\u007f\u0010\u0011\u001a\u00020\b2p\u0010\t\u001al\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\r\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u000b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0004\u0012\u00020\b0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0012j\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001`\u0013H&¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/ScreenBuilder;", "ScreenT", "Lcom/amazon/lastmile/mobile/workflow/WorkflowScreen;", "InputT", "OutputT", "WorkflowOutputT", "", "before", "", "action", "Lkotlin/Function4;", "Lcom/amazon/lastmile/mobile/workflow/BackStack;", "Lkotlin/Function1;", "Lkotlin/Result;", "Lkotlin/coroutines/Continuation;", "Lcom/amazon/lastmile/mobile/workflow/BeforeAction;", "(Lkotlin/jvm/functions/Function4;)V", "after", "Lkotlin/Function5;", "Lcom/amazon/lastmile/mobile/workflow/AfterAction;", "(Lkotlin/jvm/functions/Function5;)V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ScreenBuilder<ScreenT extends WorkflowScreen<InputT, OutputT>, WorkflowOutputT, InputT, OutputT> {
    void after(Function5<? super ScreenT, ? super Result<? extends OutputT>, ? super BackStack<WorkflowScreen<?, ?>>, ? super Function1<? super Result<? extends WorkflowOutputT>, Unit>, ? super Continuation<? super Unit>, ? extends Object> action);

    void before(Function4<? super ScreenT, ? super BackStack<WorkflowScreen<?, ?>>, ? super Function1<? super Result<? extends WorkflowOutputT>, Unit>, ? super Continuation<? super InputT>, ? extends Object> action);
}
