package com.amazon.bivis.middleware.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/bivis/middleware/utils/UndefinedTransitionException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "state", "", "symbol", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getState", "()Ljava/lang/Object;", "getSymbol", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UndefinedTransitionException extends RuntimeException {
    private final Object state;
    private final Object symbol;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UndefinedTransitionException(Object state, Object symbol) {
        super("Undefined transition from " + state + " via " + symbol);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.state = state;
        this.symbol = symbol;
    }

    public final Object getState() {
        return this.state;
    }

    public final Object getSymbol() {
        return this.symbol;
    }
}
