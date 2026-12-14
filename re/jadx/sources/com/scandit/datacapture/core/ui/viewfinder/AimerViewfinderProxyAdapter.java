package com.scandit.datacapture.core.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder;
import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeViewfinder;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AimerViewfinderProxyAdapter implements Viewfinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAimerViewfinder f7561a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeViewfinder f7562c;

    public AimerViewfinderProxyAdapter(NativeAimerViewfinder _NativeAimerViewfinder) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeAimerViewfinder, "_NativeAimerViewfinder");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f7561a = _NativeAimerViewfinder;
        NativeViewfinder nativeViewfinderAsViewfinder = _NativeAimerViewfinder.asViewfinder();
        Intrinsics.checkNotNullExpressionValue(nativeViewfinderAsViewfinder, "asViewfinder(...)");
        this.f7562c = nativeViewfinderAsViewfinder;
    }

    @Override // com.scandit.datacapture.core.ui.viewfinder.Viewfinder
    public final NativeViewfinder _viewfinderImpl() {
        return this.f7562c;
    }
}
