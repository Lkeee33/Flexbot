package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeSpatialGrid {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeSpatialGridProxyAdapter f3865a;

    public BarcodeSpatialGrid(NativeBarcodeSpatialGrid impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3865a = new BarcodeSpatialGridProxyAdapter(impl);
    }

    public final int columns() {
        return this.f3865a.f3881a.columns();
    }
}
