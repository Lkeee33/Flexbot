package io.rsocket.kotlin.transport;

import io.rsocket.kotlin.Connection;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ClientTransport.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ClientTransport extends CoroutineScope {

    /* JADX INFO: compiled from: ClientTransport.kt */
    public static final class DefaultImpls {
        public static CoroutineContext getCoroutineContext(ClientTransport clientTransport) {
            return EmptyCoroutineContext.INSTANCE;
        }
    }

    Object connect(Continuation<? super Connection> continuation);
}
