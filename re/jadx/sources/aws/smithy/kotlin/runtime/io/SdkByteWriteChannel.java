package aws.smithy.kotlin.runtime.io;

import java.io.Closeable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SdkByteWriteChannel.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkByteWriteChannel extends Closeable {
    static Object write$default(SdkByteWriteChannel sdkByteWriteChannel, SdkBuffer sdkBuffer, long j2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i2 & 2) != 0) {
            j2 = sdkBuffer.inner.size;
        }
        return sdkByteWriteChannel.write(sdkBuffer, j2, continuation);
    }

    boolean close(Throwable th);

    int getAvailableForWrite();

    Object write(SdkBuffer sdkBuffer, long j2, Continuation<? super Unit> continuation);
}
