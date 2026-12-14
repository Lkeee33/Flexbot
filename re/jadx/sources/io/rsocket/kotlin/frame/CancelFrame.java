package io.rsocket.kotlin.frame;

import io.ktor.utils.io.core.BytePacketBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CancelFrame.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CancelFrame extends Frame {
    public final int streamId;

    public CancelFrame(int i2) {
        super(0);
        this.streamId = i2;
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final void appendFlags(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final void appendSelf(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final int getFlags() {
        return 0;
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final int getStreamId() {
        return this.streamId;
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final FrameType getType() {
        return FrameType.Cancel;
    }

    @Override // io.rsocket.kotlin.frame.Frame
    public final void writeSelf(BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "<this>");
    }
}
