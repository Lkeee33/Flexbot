package io.ktor.utils.io.bits;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MemoryFactory.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Allocator {
    /* JADX INFO: renamed from: alloc-gFv-Zug, reason: not valid java name */
    ByteBuffer mo21410allocgFvZug(int i2);

    /* JADX INFO: renamed from: free-3GNKZMM, reason: not valid java name */
    void mo21411free3GNKZMM(ByteBuffer byteBuffer);
}
