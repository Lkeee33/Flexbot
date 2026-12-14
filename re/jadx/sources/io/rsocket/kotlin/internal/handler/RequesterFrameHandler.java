package io.rsocket.kotlin.internal.handler;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class RequesterFrameHandler extends FrameHandler implements ReceiveFrameHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequesterFrameHandler(ObjectPool<ChunkBuffer> pool) {
        super(pool);
        Intrinsics.checkNotNullParameter(pool, "pool");
    }

    @Override // io.rsocket.kotlin.internal.handler.FrameHandler
    public void handleCancel() {
    }

    @Override // io.rsocket.kotlin.internal.handler.FrameHandler
    public void handleRequestN(int i2) {
    }
}
