package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BytePacketBuilder.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "get_pool", "()Lio/ktor/utils/io/pool/ObjectPool;", "get_pool$annotations", "()V", "_pool", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BytePacketBuilder extends Output {
    public BytePacketBuilder() {
        this(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BytePacketBuilder(int i2) {
        this(BufferFactoryKt.getDefaultChunkedBufferPool());
        ChunkBuffer.Companion.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BytePacketBuilder(ObjectPool<ChunkBuffer> pool) {
        super(pool);
        Intrinsics.checkNotNullParameter(pool, "pool");
    }

    public static /* synthetic */ void get_pool$annotations() {
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Output append(char c2) {
        super.append(c2);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return this;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Output append(CharSequence charSequence) {
        super.append(charSequence);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return this;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Output append(CharSequence charSequence, int i2, int i3) {
        Output outputAppend = super.append(charSequence, i2, i3);
        Intrinsics.checkNotNull(outputAppend, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return (BytePacketBuilder) outputAppend;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Appendable append(char c2) {
        super.append(c2);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return this;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return this;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        Output outputAppend = super.append(charSequence, i2, i3);
        Intrinsics.checkNotNull(outputAppend, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return (BytePacketBuilder) outputAppend;
    }

    public final ByteReadPacket build() {
        int i2 = get_size();
        ChunkBuffer chunkBufferStealAll$ktor_io = stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io != null) {
            return new ByteReadPacket(chunkBufferStealAll$ktor_io, i2, this.pool);
        }
        ByteReadPacket.Companion.getClass();
        return ByteReadPacket.Empty;
    }

    @Override // io.ktor.utils.io.core.Output
    /* JADX INFO: renamed from: flush-62zg_DM, reason: not valid java name */
    public final void mo21509flush62zg_DM(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public final String toString() {
        return "BytePacketBuilder[0x" + hashCode() + AbstractJsonLexerKt.END_LIST;
    }
}
