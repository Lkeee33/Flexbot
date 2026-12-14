package com.citibox.common.domain.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FlowUseCase.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/citibox/common/domain/flow/FlowUseCase;", "Params", "Output", "", "<init>", "()V", "params", "Lkotlinx/coroutines/flow/Flow;", "execute", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class FlowUseCase<Params, Output> {
    public abstract Object buildFlow(Params params, Continuation<? super Flow<? extends Output>> continuation);

    public final Object execute(Params params, Continuation<? super Flow<? extends Output>> continuation) {
        return buildFlow(params, continuation);
    }
}
