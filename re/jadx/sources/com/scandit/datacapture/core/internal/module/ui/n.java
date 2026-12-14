package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleDot;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6916a;

    public n(NativeBarcodePickViewHighlightStyleDot _NativeBarcodePickViewHighlightStyleDot) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodePickViewHighlightStyleDot, "_NativeBarcodePickViewHighlightStyleDot");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f6916a = _NativeBarcodePickViewHighlightStyleDot;
        Intrinsics.checkNotNullExpressionValue(_NativeBarcodePickViewHighlightStyleDot.asHighlightStyle(), "asHighlightStyle(...)");
    }

    public n(NativeGestureListener _NativeGestureListener) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeGestureListener, "_NativeGestureListener");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f6916a = _NativeGestureListener;
    }
}
