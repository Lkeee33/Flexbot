package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeSpatialGridElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeSpatialGridElementProxyAdapter f3878a;

    public BarcodeSpatialGridElement(NativeBarcodeSpatialGridElement impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3878a = new BarcodeSpatialGridElementProxyAdapter(impl);
    }
}
