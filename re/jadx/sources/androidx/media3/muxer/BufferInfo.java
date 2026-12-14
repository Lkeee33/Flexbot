package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class BufferInfo {
    public final int flags;
    public final long presentationTimeUs;
    public final int size;

    public BufferInfo(long j2, int i2, int i3) {
        this.presentationTimeUs = j2;
        this.size = i2;
        this.flags = i3;
    }
}
