package aws.smithy.kotlin.runtime.io;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: SdkBufferedSinkJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkBufferedSink extends SdkSink, WritableByteChannel {
    static /* synthetic */ void write$default(SdkBufferedSink sdkBufferedSink, byte[] bArr, int i2, int i3, int i4, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length - i2;
        }
        sdkBufferedSink.write(bArr, i2, i3);
    }

    static /* synthetic */ void writeUtf8$default(SdkBufferedSink sdkBufferedSink, String str, int i2, int i3, int i4, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: writeUtf8");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = str.length();
        }
        sdkBufferedSink.writeUtf8(i2, i3, str);
    }

    void emit() throws IOException;

    SdkBuffer getBuffer();

    void write(byte[] bArr, int i2, int i3) throws IOException;

    long writeAll(SdkSource sdkSource) throws IOException;

    void writeUtf8(int i2, int i3, String str) throws IOException;
}
