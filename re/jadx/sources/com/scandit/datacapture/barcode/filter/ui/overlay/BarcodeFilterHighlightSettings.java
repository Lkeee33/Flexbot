package com.scandit.datacapture.barcode.filter.ui.overlay;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeFilterHighlightSettings {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeFilterOverlaySettingsProxyAdapter f3984a;

    public static final class Companion {
    }

    public BarcodeFilterHighlightSettings(NativeBarcodeFilterOverlaySettings impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3984a = new BarcodeFilterOverlaySettingsProxyAdapter(impl);
    }

    @JvmStatic
    public static final BarcodeFilterHighlightSettings _create() {
        Companion.getClass();
        NativeBarcodeFilterOverlaySettings nativeBarcodeFilterOverlaySettingsCreate = NativeBarcodeFilterOverlaySettings.create();
        Intrinsics.checkNotNullExpressionValue(nativeBarcodeFilterOverlaySettingsCreate, "create(...)");
        return new BarcodeFilterHighlightSettings(nativeBarcodeFilterOverlaySettingsCreate);
    }
}
