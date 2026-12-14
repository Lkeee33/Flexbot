package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.internal.module.source.DirectByteBufferCache;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImageData implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImagePlane f7028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImagePlane f7029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImagePlane f7030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DirectByteBufferCache f7031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7032e;

    public ImageData(ImagePlane yPlane, ImagePlane uPlane, ImagePlane vPlane, DirectByteBufferCache directByteBufferCache, List<? extends ByteBuffer> list) {
        Intrinsics.checkNotNullParameter(yPlane, "yPlane");
        Intrinsics.checkNotNullParameter(uPlane, "uPlane");
        Intrinsics.checkNotNullParameter(vPlane, "vPlane");
        this.f7028a = yPlane;
        this.f7029b = uPlane;
        this.f7030c = vPlane;
        this.f7031d = directByteBufferCache;
        this.f7032e = list;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        List<ByteBuffer> list = this.f7032e;
        if (list != null) {
            for (ByteBuffer buffer : list) {
                DirectByteBufferCache directByteBufferCache = this.f7031d;
                if (directByteBufferCache != null) {
                    Intrinsics.checkNotNullParameter(buffer, "buffer");
                    if (buffer.isDirect()) {
                        WeakHashMap weakHashMap = directByteBufferCache.f6407a;
                        Integer numValueOf = Integer.valueOf(buffer.capacity());
                        Object arrayList = weakHashMap.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            weakHashMap.put(numValueOf, arrayList);
                        }
                        ((List) arrayList).add(buffer);
                    }
                }
            }
        }
    }
}
