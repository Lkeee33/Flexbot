package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractStreamingHasher extends AbstractHasher {
    public final ByteBuffer buffer;
    public final int bufferSize;
    public final int chunkSize;

    public AbstractStreamingHasher(int i2) {
        Preconditions.checkArgument(i2 % i2 == 0);
        this.buffer = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.bufferSize = i2;
        this.chunkSize = i2;
    }

    @Override // com.google.common.hash.Hasher
    public final HashCode hash() {
        munch();
        ByteBuffer byteBuffer = this.buffer;
        Java8Compatibility.flip(byteBuffer);
        if (byteBuffer.remaining() > 0) {
            processRemaining(byteBuffer);
            Java8Compatibility.position(byteBuffer, byteBuffer.limit());
        }
        return makeHash();
    }

    public abstract HashCode makeHash();

    public final void munch() {
        ByteBuffer byteBuffer = this.buffer;
        Java8Compatibility.flip(byteBuffer);
        while (byteBuffer.remaining() >= this.chunkSize) {
            process(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void munchIfFull() {
        if (this.buffer.remaining() < 8) {
            munch();
        }
    }

    public abstract void process(ByteBuffer byteBuffer);

    public void processRemaining(ByteBuffer byteBuffer) {
        Java8Compatibility.position(byteBuffer, byteBuffer.limit());
        int i2 = this.chunkSize;
        Java8Compatibility.limit(byteBuffer, i2 + 7);
        while (byteBuffer.position() < i2) {
            byteBuffer.putLong(0L);
        }
        Java8Compatibility.limit(byteBuffer, i2);
        Java8Compatibility.flip(byteBuffer);
        process(byteBuffer);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putByte(byte b2) {
        this.buffer.put(b2);
        munchIfFull();
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final /* bridge */ /* synthetic */ PrimitiveSink putByte(byte b2) {
        putByte(b2);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putBytes(int i2, int i3, byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i2, i3).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = this.buffer;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            munchIfFull();
            return this;
        }
        int iPosition = this.bufferSize - byteBuffer.position();
        for (int i4 = 0; i4 < iPosition; i4++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        munch();
        while (byteBufferOrder.remaining() >= this.chunkSize) {
            process(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    public final /* bridge */ /* synthetic */ PrimitiveSink putBytes(int i2, int i3, byte[] bArr) {
        putBytes(i2, i3, bArr);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher
    public final void putChar(char c2) {
        this.buffer.putChar(c2);
        munchIfFull();
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putInt(int i2) {
        this.buffer.putInt(i2);
        munchIfFull();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    public final /* bridge */ /* synthetic */ PrimitiveSink putInt(int i2) {
        putInt(i2);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putLong(long j2) {
        this.buffer.putLong(j2);
        munchIfFull();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    public final /* bridge */ /* synthetic */ PrimitiveSink putLong(long j2) {
        putLong(j2);
        return this;
    }
}
