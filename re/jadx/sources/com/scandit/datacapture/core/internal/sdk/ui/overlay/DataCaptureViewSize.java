package com.scandit.datacapture.core.internal.sdk.ui.overlay;

import com.scandit.datacapture.core.common.geometry.Size2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class DataCaptureViewSize {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size2 f7264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7265b;

    public DataCaptureViewSize(Size2 size, int i2) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.f7264a = size;
        this.f7265b = i2;
    }
}
