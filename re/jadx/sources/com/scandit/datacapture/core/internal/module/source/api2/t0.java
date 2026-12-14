package com.scandit.datacapture.core.internal.module.source.api2;

import android.graphics.SurfaceTexture;
import com.scandit.datacapture.core.internal.sdk.data.Subscription;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class t0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Subscription f6614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceTexture f6615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f6617d;

    public t0(Subscription subscription, SurfaceTexture surfaceTexture, int i2) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        this.f6614a = subscription;
        this.f6615b = surfaceTexture;
        this.f6616c = i2;
        this.f6617d = LazyKt.lazy(new com.scandit.datacapture.barcode.count.ui.overlay.A(this, 1));
    }
}
