package io.ktor.utils.io;

import kotlin.Deprecated;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ByteChannelCtor.kt */
/* JADX INFO: loaded from: classes19.dex */
@Deprecated
public interface ByteChannel extends ByteReadChannel, ByteWriteChannel {
    @Deprecated
    void attachJob(Job job);
}
