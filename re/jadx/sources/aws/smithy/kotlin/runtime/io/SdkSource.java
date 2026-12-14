package aws.smithy.kotlin.runtime.io;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: SdkSource.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkSource extends Closeable {
    long read(long j2, SdkBuffer sdkBuffer) throws IOException;
}
