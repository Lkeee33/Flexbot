package io.rsocket.kotlin;

import io.rsocket.kotlin.keepalive.KeepAlive;
import io.rsocket.kotlin.payload.Payload;
import io.rsocket.kotlin.payload.PayloadMimeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionAcceptor.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConnectionConfig {
    public final KeepAlive keepAlive;
    public final PayloadMimeType payloadMimeType;
    public final Payload setupPayload;

    public ConnectionConfig(KeepAlive keepAlive, PayloadMimeType payloadMimeType, Payload setupPayload) {
        Intrinsics.checkNotNullParameter(keepAlive, "keepAlive");
        Intrinsics.checkNotNullParameter(payloadMimeType, "payloadMimeType");
        Intrinsics.checkNotNullParameter(setupPayload, "setupPayload");
        this.keepAlive = keepAlive;
        this.payloadMimeType = payloadMimeType;
        this.setupPayload = setupPayload;
    }
}
