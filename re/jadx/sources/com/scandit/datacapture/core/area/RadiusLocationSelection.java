package com.scandit.datacapture.core.area;

import com.scandit.datacapture.barcode.internal.module.ar.ui.overlay.j;
import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.internal.sdk.area.NativeLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class RadiusLocationSelection implements LocationSelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f5807a;

    public RadiusLocationSelection(FloatWithUnit radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        NativeRadiusLocationSelection impl = NativeRadiusLocationSelection.create(radius);
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f5807a = new j(impl);
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public final NativeLocationSelection _locationSelectionImpl() {
        return (NativeLocationSelection) this.f5807a.f4171b;
    }
}
