package com.scandit.datacapture.core.internal.module.source;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class DirectByteBufferCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f6407a = new WeakHashMap();

    public final ByteBuffer a(int i2) {
        List list = (List) this.f6407a.get(Integer.valueOf(i2));
        ByteBuffer byteBuffer = list != null ? (ByteBuffer) CollectionsKt__MutableCollectionsKt.removeLastOrNull(list) : null;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(...)");
        return byteBufferAllocateDirect;
    }
}
