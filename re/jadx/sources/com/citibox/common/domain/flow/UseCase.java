package com.citibox.common.domain.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UseCase.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/citibox/common/domain/flow/UseCase;", "Params", "Output", "", "<init>", "()V", "params", "execute", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class UseCase<Params, Output> {
    public abstract Object buildResult(Params params, Continuation<? super Output> continuation);

    public final Object execute(Params params, Continuation<? super Output> continuation) {
        return buildResult(params, continuation);
    }
}
