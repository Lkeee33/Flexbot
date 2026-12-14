package com.citibox.common.domain.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UseCaseParamless.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/common/domain/flow/UseCaseParamless;", "Output", "", "<init>", "()V", "execute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class UseCaseParamless<Output> {
    public abstract Object buildResult();

    public final Object execute(Continuation<? super Output> continuation) {
        return buildResult();
    }
}
