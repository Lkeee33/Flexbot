package io.rsocket.kotlin.internal.handler;

import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import io.rsocket.kotlin.frame.RequestFrame;
import io.rsocket.kotlin.payload.Payload;
import io.rsocket.kotlin.payload.PayloadKt;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class FrameHandler implements Closeable {
    public final BytePacketBuilder data;
    public boolean hasMetadata;
    public final BytePacketBuilder metadata;

    public FrameHandler(ObjectPool<ChunkBuffer> pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.data = new BytePacketBuilder(pool);
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.metadata = new BytePacketBuilder(pool);
    }

    public abstract void cleanup(Throwable th);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.data.close();
        this.metadata.close();
    }

    public abstract void handleCancel();

    public abstract void handleComplete();

    public abstract void handleError(Throwable th);

    public abstract void handleNext(Payload payload);

    public final void handleRequest(RequestFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        boolean z2 = frame.next;
        boolean z3 = frame.complete;
        Payload payload = frame.payload;
        if (z2 || frame.type.getIsRequestType()) {
            ByteReadPacket data = payload.getData();
            BytePacketBuilder bytePacketBuilder = this.data;
            bytePacketBuilder.writePacket(data);
            ByteReadPacket metadata = payload.getMetadata();
            BytePacketBuilder bytePacketBuilder2 = this.metadata;
            if (metadata != null) {
                this.hasMetadata = true;
                bytePacketBuilder2.writePacket(metadata);
            }
            if (!frame.follows || z3) {
                Payload Payload = PayloadKt.Payload(bytePacketBuilder.build(), this.hasMetadata ? bytePacketBuilder2.build() : null);
                this.hasMetadata = false;
                handleNext(Payload);
            }
        }
        if (z3) {
            handleComplete();
        }
    }

    public abstract void handleRequestN(int i2);
}
