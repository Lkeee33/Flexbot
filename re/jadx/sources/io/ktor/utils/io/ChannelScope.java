package io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ChannelScope implements ReaderScope, WriterScope, CoroutineScope {
    public final /* synthetic */ CoroutineScope $$delegate_0;
    public final ByteChannel channel;

    public ChannelScope(CoroutineScope delegate, ByteChannel channel) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
        this.$$delegate_0 = delegate;
    }

    @Override // io.ktor.utils.io.WriterScope
    public final ByteChannel getChannel$1() {
        return this.channel;
    }

    @Override // io.ktor.utils.io.ReaderScope
    public final ByteChannel getChannel$2() {
        return this.channel;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
