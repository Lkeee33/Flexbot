package io.rsocket.kotlin.core;

import io.rsocket.kotlin.ConnectionConfig;
import io.rsocket.kotlin.keepalive.KeepAlive;
import io.rsocket.kotlin.payload.Payload;
import io.rsocket.kotlin.payload.PayloadMimeType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RSocketConnectorBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RSocketConnectorBuilder$ConnectionConfigBuilder$producer$1 extends Lambda implements Function0<ConnectionConfig> {
    public final /* synthetic */ KeepAlive $keepAlive;
    public final /* synthetic */ PayloadMimeType $payloadMimeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RSocketConnectorBuilder$ConnectionConfigBuilder$producer$1(KeepAlive keepAlive, PayloadMimeType payloadMimeType) {
        super(0);
        this.$keepAlive = keepAlive;
        this.$payloadMimeType = payloadMimeType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ConnectionConfig invoke() {
        Payload.Companion.getClass();
        return new ConnectionConfig(this.$keepAlive, this.$payloadMimeType, Payload.Companion.getEmpty());
    }
}
