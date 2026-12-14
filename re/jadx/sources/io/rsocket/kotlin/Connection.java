package io.rsocket.kotlin;

import io.ktor.utils.io.core.BufferFactoryKt;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Connection extends CoroutineScope {

    /* JADX INFO: compiled from: Connection.kt */
    public static final class DefaultImpls {
        public static ObjectPool<ChunkBuffer> getPool(Connection connection) {
            ChunkBuffer.Companion.getClass();
            return BufferFactoryKt.getDefaultChunkedBufferPool();
        }
    }

    ObjectPool<ChunkBuffer> getPool();

    Object receive(Continuation<? super ByteReadPacket> continuation);

    Object send(ByteReadPacket byteReadPacket, Continuation<? super Unit> continuation);
}
