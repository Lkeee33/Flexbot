package io.ktor.network.sockets;

import io.ktor.network.sockets.ASocket;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Sockets.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Acceptable<S extends ASocket> extends ASocket {
    Object accept(Continuation<? super S> continuation);
}
