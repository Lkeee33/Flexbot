package com.scandit.datacapture.core.internal.sdk.area;

import com.scandit.datacapture.core.area.LocationSelection;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class NoLocationSelectionProxyAdapter implements LocationSelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeNoLocationSelection f6956a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeLocationSelection f6957c;

    public NoLocationSelectionProxyAdapter(NativeNoLocationSelection _NativeNoLocationSelection) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeNoLocationSelection, "_NativeNoLocationSelection");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f6956a = _NativeNoLocationSelection;
        NativeLocationSelection nativeLocationSelectionAsLocationSelection = _NativeNoLocationSelection.asLocationSelection();
        Intrinsics.checkNotNullExpressionValue(nativeLocationSelectionAsLocationSelection, "asLocationSelection(...)");
        this.f6957c = nativeLocationSelectionAsLocationSelection;
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public final NativeLocationSelection _locationSelectionImpl() {
        return this.f6957c;
    }
}
