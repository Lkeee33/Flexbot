package com.withpersona.sdk2.inquiry.launchers;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: RequestPermissionResult.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/launchers/RequestPermissionResult;", "Lkotlinx/coroutines/flow/SharedFlow;", "", "<init>", "()V", "Companion", "launchers_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequestPermissionResult implements SharedFlow<Boolean> {
    private static final MutableSharedFlow<Boolean> flow = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
    public final /* synthetic */ MutableSharedFlow<Boolean> $$delegate_0 = flow;

    public static void sendResults(boolean z2) {
        flow.tryEmit(Boolean.valueOf(z2));
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation<?> continuation) {
        return this.$$delegate_0.collect(flowCollector, continuation);
    }
}
