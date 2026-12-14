package io.rsocket.kotlin;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionAcceptor.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConnectionAcceptorContext {
    public final ConnectionConfig config;
    public final RSocket requester;

    public ConnectionAcceptorContext(ConnectionConfig config, RSocket requester) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(requester, "requester");
        this.config = config;
        this.requester = requester;
    }
}
