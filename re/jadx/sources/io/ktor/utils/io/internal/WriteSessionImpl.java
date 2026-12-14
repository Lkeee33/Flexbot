package io.ktor.utils.io.internal;

import io.ktor.utils.io.ByteBufferChannel;
import io.ktor.utils.io.core.BufferUtilsJvmKt;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* JADX INFO: compiled from: WriteSessionImpl.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WriteSessionImpl {
    public ByteBuffer byteBuffer;
    public ByteBufferChannel current;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object access$tryAwaitJoinSwitch(WriteSessionImpl writeSessionImpl, int i2, Continuation continuation) throws Throwable {
        WriteSessionImpl$tryAwaitJoinSwitch$1 writeSessionImpl$tryAwaitJoinSwitch$1;
        writeSessionImpl.getClass();
        if (continuation instanceof WriteSessionImpl$tryAwaitJoinSwitch$1) {
            writeSessionImpl$tryAwaitJoinSwitch$1 = (WriteSessionImpl$tryAwaitJoinSwitch$1) continuation;
            int i3 = writeSessionImpl$tryAwaitJoinSwitch$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                writeSessionImpl$tryAwaitJoinSwitch$1.label = i3 - Integer.MIN_VALUE;
            } else {
                writeSessionImpl$tryAwaitJoinSwitch$1 = new WriteSessionImpl$tryAwaitJoinSwitch$1(writeSessionImpl, continuation);
            }
        } else {
            writeSessionImpl$tryAwaitJoinSwitch$1 = new WriteSessionImpl$tryAwaitJoinSwitch$1(writeSessionImpl, continuation);
        }
        Object obj = writeSessionImpl$tryAwaitJoinSwitch$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = writeSessionImpl$tryAwaitJoinSwitch$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            writeSessionImpl.current.flushImpl(1);
            writeSessionImpl.current.restoreStateAfterWrite$ktor_io();
            writeSessionImpl.current.tryTerminate$ktor_io();
            ByteBufferChannel byteBufferChannel = writeSessionImpl.current;
            writeSessionImpl$tryAwaitJoinSwitch$1.L$0 = writeSessionImpl;
            writeSessionImpl$tryAwaitJoinSwitch$1.label = 1;
            if (byteBufferChannel.tryWriteSuspend$ktor_io(i2, writeSessionImpl$tryAwaitJoinSwitch$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            writeSessionImpl = writeSessionImpl$tryAwaitJoinSwitch$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ByteBufferChannel byteBufferChannelResolveChannelInstance$ktor_io = writeSessionImpl.current.resolveChannelInstance$ktor_io();
        writeSessionImpl.current = byteBufferChannelResolveChannelInstance$ktor_io;
        ByteBuffer byteBuffer = byteBufferChannelResolveChannelInstance$ktor_io.setupStateForWrite$ktor_io();
        if (byteBuffer != null) {
            writeSessionImpl.byteBuffer = byteBuffer;
            BufferUtilsJvmKt.resetFromContentToWrite(BufferUtilsJvmKt.ChunkBuffer$default(writeSessionImpl.current.currentState$ktor_io().backingBuffer, null, 2, null), writeSessionImpl.byteBuffer);
            RingBufferCapacity ringBufferCapacity = writeSessionImpl.current.currentState$ktor_io().capacity;
        }
        return Unit.INSTANCE;
    }
}
