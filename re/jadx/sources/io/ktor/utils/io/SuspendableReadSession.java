package io.ktor.utils.io;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import kotlin.Deprecated;

/* JADX INFO: compiled from: ReadSession.kt */
/* JADX INFO: loaded from: classes19.dex */
@Deprecated
public interface SuspendableReadSession {
    Object await(int i2, ByteChannelSequentialBase$peekTo$2 byteChannelSequentialBase$peekTo$2);

    ChunkBuffer request();
}
