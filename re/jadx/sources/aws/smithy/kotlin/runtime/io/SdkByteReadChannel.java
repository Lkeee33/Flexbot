package aws.smithy.kotlin.runtime.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: SdkByteReadChannel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Laws/smithy/kotlin/runtime/io/SdkByteReadChannel;", "", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SdkByteReadChannel {
    boolean cancel();

    Throwable getClosedCause();

    boolean isClosedForRead();

    Object read(SdkBuffer sdkBuffer, long j2, ContinuationImpl continuationImpl);
}
