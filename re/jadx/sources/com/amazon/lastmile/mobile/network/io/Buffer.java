package com.amazon.lastmile.mobile.network.io;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.callercontext.ContextChain;
import com.jayway.jsonpath.internal.function.text.Length;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.utils.io.ByteWriteChannelKt;
import io.ktor.utils.io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\bH\u0096A¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0096A¢\u0006\u0002\u0010\u001eJ&\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\"H\u0096A¢\u0006\u0002\u0010\u001aJ&\u0010#\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010 J\u000e\u0010$\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010\u001aJ&\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010 J\u0016\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\"H\u0096A¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001dH\u0096A¢\u0006\u0002\u0010\u001eJ&\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010 J\u0016\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0016H\u0096A¢\u0006\u0002\u0010\u0018J\u0016\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\nH\u0096A¢\u0006\u0002\u0010/R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u00100\u001a\u000201X\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u00103R\u0012\u00104\u001a\u00020\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u00106R\u0012\u00107\u001a\u00020\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00106R\u0012\u00109\u001a\u000201X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u00103R\u0012\u0010:\u001a\u000201X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u00103¨\u0006;"}, d2 = {"Lcom/amazon/lastmile/mobile/network/io/Buffer;", "Lcom/amazon/lastmile/mobile/network/io/Sink;", "Lcom/amazon/lastmile/mobile/network/io/Source;", "byteChannel", "Lio/ktor/utils/io/ByteChannel;", "<init>", "(Lio/ktor/utils/io/ByteChannel;)V", "close", "", "totalBytesRead", "", "getTotalBytesRead", "()J", "totalBytesWritten", "getTotalBytesWritten", "writePacket", "packet", "Lio/ktor/utils/io/core/ByteReadPacket;", "writePacket$public_release", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPacket", Length.TOKEN_NAME, "", "readPacket$public_release", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readAvailable", "dst", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", TypedValues.CycleType.S_WAVE_OFFSET, "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readByte", "", "readFully", "readInt", "writeAvailable", "src", "writeByte", "b", "(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeFully", "writeInt", ContextChain.TAG_INFRA, "writeLong", "value", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "autoFlush", "", "getAutoFlush", "()Z", "availableForRead", "getAvailableForRead", "()I", "availableForWrite", "getAvailableForWrite", "isClosedForRead", "isClosedForWrite", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class Buffer implements Sink, Source {
    private final /* synthetic */ Sink $$delegate_0;
    private final /* synthetic */ Source $$delegate_1;
    private final ByteChannel byteChannel;

    /* JADX WARN: Multi-variable type inference failed */
    public Buffer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Buffer(ByteChannel byteChannel) {
        Intrinsics.checkNotNullParameter(byteChannel, "byteChannel");
        this.$$delegate_0 = ByteChannelExtensionsKt.toSink(byteChannel);
        this.$$delegate_1 = ByteChannelExtensionsKt.toSource(byteChannel);
        this.byteChannel = byteChannel;
    }

    public /* synthetic */ Buffer(ByteChannel byteChannel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ByteChannelKt.ByteChannel(false) : byteChannel);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink, java.lang.AutoCloseable, com.amazon.lastmile.mobile.network.io.Source
    public void close() {
        ByteWriteChannelKt.close(this.byteChannel);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object flush(Continuation<? super Unit> continuation) {
        return this.$$delegate_0.flush(continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public boolean getAutoFlush() {
        return this.$$delegate_0.getAutoFlush();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public int getAvailableForRead() {
        return this.$$delegate_1.getAvailableForRead();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public int getAvailableForWrite() {
        return this.$$delegate_0.getAvailableForWrite();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public long getTotalBytesRead() {
        return this.byteChannel.getTotalBytesRead();
    }

    public final long getTotalBytesWritten() {
        return this.byteChannel.getTotalBytesWritten();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public boolean isClosedForRead() {
        return this.$$delegate_1.isClosedForRead();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public boolean isClosedForWrite() {
        return this.$$delegate_0.isClosedForWrite();
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public Object readAvailable(byte[] bArr, int i2, int i3, Continuation<? super Integer> continuation) {
        return this.$$delegate_1.readAvailable(bArr, i2, i3, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public Object readAvailable(byte[] bArr, Continuation<? super Integer> continuation) {
        return this.$$delegate_1.readAvailable(bArr, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public Object readByte(Continuation<? super Byte> continuation) {
        return this.$$delegate_1.readByte(continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public Object readFully(byte[] bArr, int i2, int i3, Continuation<? super Unit> continuation) {
        return this.$$delegate_1.readFully(bArr, i2, i3, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Source
    public Object readInt(Continuation<? super Integer> continuation) {
        return this.$$delegate_1.readInt(continuation);
    }

    public final Object readPacket$public_release(int i2, Continuation<? super ByteReadPacket> continuation) {
        return this.byteChannel.readPacket(i2, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeAvailable(byte[] bArr, int i2, int i3, Continuation<? super Integer> continuation) {
        return this.$$delegate_0.writeAvailable(bArr, i2, i3, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeByte(byte b2, Continuation<? super Unit> continuation) {
        return this.$$delegate_0.writeByte(b2, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeFully(byte[] bArr, int i2, int i3, Continuation<? super Unit> continuation) {
        return this.$$delegate_0.writeFully(bArr, i2, i3, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeFully(byte[] bArr, Continuation<? super Unit> continuation) {
        return this.$$delegate_0.writeFully(bArr, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeInt(int i2, Continuation<? super Unit> continuation) {
        return this.$$delegate_0.writeInt(i2, continuation);
    }

    @Override // com.amazon.lastmile.mobile.network.io.Sink
    public Object writeLong(long j2, Continuation<? super Unit> continuation) {
        return this.$$delegate_0.writeLong(j2, continuation);
    }

    public final Object writePacket$public_release(ByteReadPacket byteReadPacket, Continuation<? super Unit> continuation) {
        Object objWritePacket = this.byteChannel.writePacket(byteReadPacket, continuation);
        return objWritePacket == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWritePacket : Unit.INSTANCE;
    }
}
