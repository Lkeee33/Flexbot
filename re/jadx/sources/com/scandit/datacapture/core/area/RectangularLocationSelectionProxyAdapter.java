package com.scandit.datacapture.core.area;

import com.scandit.datacapture.core.internal.sdk.area.NativeLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class RectangularLocationSelectionProxyAdapter implements LocationSelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeRectangularLocationSelection f5809a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeLocationSelection f5810c;

    public RectangularLocationSelectionProxyAdapter(NativeRectangularLocationSelection _NativeRectangularLocationSelection) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeRectangularLocationSelection, "_NativeRectangularLocationSelection");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5809a = _NativeRectangularLocationSelection;
        NativeLocationSelection nativeLocationSelectionAsLocationSelection = _NativeRectangularLocationSelection.asLocationSelection();
        Intrinsics.checkNotNullExpressionValue(nativeLocationSelectionAsLocationSelection, "asLocationSelection(...)");
        this.f5810c = nativeLocationSelectionAsLocationSelection;
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public final NativeLocationSelection _locationSelectionImpl() {
        return this.f5810c;
    }
}
