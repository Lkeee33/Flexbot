package com.citibox.common.domain.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FlowUseCaseParamless.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/citibox/common/domain/flow/FlowUseCaseParamless;", "Output", "", "<init>", "()V", "Lkotlinx/coroutines/flow/Flow;", "execute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class FlowUseCaseParamless<Output> {
    public abstract Object buildFlow();

    public final Object execute(Continuation<? super Flow<? extends Output>> continuation) {
        return buildFlow();
    }
}
