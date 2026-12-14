package aws.smithy.kotlin.runtime.io;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: SdkBufferedSourceJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkBufferedSource extends SdkSource, ReadableByteChannel {
    static /* synthetic */ int read$default(SdkBufferedSource sdkBufferedSource, byte[] bArr, int i2, int i3, int i4, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length - i2;
        }
        return sdkBufferedSource.read(bArr, i2, i3);
    }

    boolean exhausted();

    int read(byte[] bArr, int i2, int i3) throws IOException;

    byte[] readByteArray() throws IOException;
}
