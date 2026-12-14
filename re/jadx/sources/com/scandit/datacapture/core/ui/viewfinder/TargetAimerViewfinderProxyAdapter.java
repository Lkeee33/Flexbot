package com.scandit.datacapture.core.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeTargetAimerViewfinder;
import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeViewfinder;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class TargetAimerViewfinderProxyAdapter implements Viewfinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeTargetAimerViewfinder f7570a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeViewfinder f7571c;

    public TargetAimerViewfinderProxyAdapter(NativeTargetAimerViewfinder _NativeTargetAimerViewfinder) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeTargetAimerViewfinder, "_NativeTargetAimerViewfinder");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f7570a = _NativeTargetAimerViewfinder;
        NativeViewfinder nativeViewfinderAsViewfinder = _NativeTargetAimerViewfinder.asViewfinder();
        Intrinsics.checkNotNullExpressionValue(nativeViewfinderAsViewfinder, "asViewfinder(...)");
        this.f7571c = nativeViewfinderAsViewfinder;
    }

    @Override // com.scandit.datacapture.core.ui.viewfinder.Viewfinder
    public final NativeViewfinder _viewfinderImpl() {
        return this.f7571c;
    }
}
