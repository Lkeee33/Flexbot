package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public interface ByteBufferAllocator {
    public static final ByteBufferAllocator DEFAULT = new ByteBufferAllocator$$ExternalSyntheticLambda0();

    ByteBuffer allocate(int i2);
}
