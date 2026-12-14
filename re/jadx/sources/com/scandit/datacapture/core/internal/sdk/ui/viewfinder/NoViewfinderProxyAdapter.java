package com.scandit.datacapture.core.internal.sdk.ui.viewfinder;

import com.scandit.datacapture.core.ui.viewfinder.Viewfinder;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class NoViewfinderProxyAdapter implements Viewfinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeNoViewfinder f7325a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeViewfinder f7326c;

    public NoViewfinderProxyAdapter(NativeNoViewfinder _NativeNoViewfinder) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeNoViewfinder, "_NativeNoViewfinder");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f7325a = _NativeNoViewfinder;
        NativeViewfinder nativeViewfinderAsViewfinder = _NativeNoViewfinder.asViewfinder();
        Intrinsics.checkNotNullExpressionValue(nativeViewfinderAsViewfinder, "asViewfinder(...)");
        this.f7326c = nativeViewfinderAsViewfinder;
    }

    @Override // com.scandit.datacapture.core.ui.viewfinder.Viewfinder
    public final NativeViewfinder _viewfinderImpl() {
        return this.f7326c;
    }
}
