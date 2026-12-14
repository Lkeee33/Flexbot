package aws.smithy.kotlin.runtime.io;

/* JADX INFO: compiled from: SdkByteChannel.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkByteChannel extends SdkByteReadChannel, SdkByteWriteChannel {
    default void close() {
        close(null);
    }
}
