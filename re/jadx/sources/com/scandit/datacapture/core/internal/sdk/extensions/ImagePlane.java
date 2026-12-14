package com.scandit.datacapture.core.internal.sdk.extensions;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImagePlane {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f7033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7035c;

    public ImagePlane(ByteBuffer buffer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f7033a = buffer;
        this.f7034b = i2;
        this.f7035c = i3;
    }
}
