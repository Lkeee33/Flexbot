package io.rsocket.kotlin.payload;

import io.ktor.utils.io.core.ByteReadPacket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Payload.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DefaultPayload implements Payload {
    public final ByteReadPacket data;
    public final ByteReadPacket metadata;

    public DefaultPayload(ByteReadPacket data, ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.metadata = byteReadPacket;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Payload.DefaultImpls.close(this);
    }

    @Override // io.rsocket.kotlin.payload.Payload
    public final Payload copy() {
        return Payload.DefaultImpls.copy(this);
    }

    @Override // io.rsocket.kotlin.payload.Payload
    public final ByteReadPacket getData() {
        return this.data;
    }

    @Override // io.rsocket.kotlin.payload.Payload
    public final ByteReadPacket getMetadata() {
        return this.metadata;
    }
}
