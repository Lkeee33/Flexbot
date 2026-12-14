package io.rsocket.kotlin;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectionAcceptor.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ConnectionAcceptor {
    Object accept(ConnectionAcceptorContext connectionAcceptorContext, Continuation<? super RSocket> continuation);
}
