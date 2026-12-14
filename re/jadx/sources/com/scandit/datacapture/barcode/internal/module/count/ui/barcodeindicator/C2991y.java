package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import android.content.Context;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import com.amazon.geo.mapsv2.internal.mapbox.MapViewDelegate$$ExternalSyntheticLambda3;
import com.google.android.material.datepicker.MaterialDatePicker$$ExternalSyntheticLambda1;
import com.scandit.datacapture.barcode.batch.data.TrackedBarcode;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountNotInListStatus;
import com.scandit.datacapture.barcode.count.ui.overlay.BarcodeCountBasicOverlay;
import com.scandit.datacapture.barcode.internal.module.count.ui.g;
import com.scandit.datacapture.barcode.internal.module.count.ui.popover.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2991y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f4397g = LazyKt.lazy(C2989w.f4395a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeCountBasicOverlay f4398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f4400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NativeBarcodeCountNotInListStatus f4401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TrackedBarcode f4402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f4403f;

    public C2991y(Context context, BarcodeCountBasicOverlay overlay, g layerManager, U trackedBarcodeHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(layerManager, "layerManager");
        Intrinsics.checkNotNullParameter(trackedBarcodeHelper, "trackedBarcodeHelper");
        this.f4398a = overlay;
        this.f4399b = layerManager;
        this.f4400c = trackedBarcodeHelper;
        this.f4401d = NativeBarcodeCountNotInListStatus.NONE;
        FrameLayout frameLayout = layerManager.f4494k;
        this.f4403f = new h(context, frameLayout, new C2990x(this));
        overlay.addOnLayoutChangeListener(new MapViewDelegate$$ExternalSyntheticLambda3(this, 1));
        frameLayout.setBackgroundColor(((Number) f4397g.getValue()).intValue());
        frameLayout.setVisibility(8);
        FrameLayout frameLayout2 = layerManager.f4495l;
        frameLayout2.setVisibility(8);
        frameLayout2.setImportantForAccessibility(2);
        frameLayout2.setOnClickListener(new MaterialDatePicker$$ExternalSyntheticLambda1(this, 6));
    }

    public static final void a(C2991y this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TrackedBarcode trackedBarcode = this$0.f4402e;
        if (trackedBarcode != null) {
            this$0.f4398a.didCancelNotInListBarcode(trackedBarcode);
        }
    }

    public static final void a(C2991y this$0, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view != null) {
            h hVar = this$0.f4403f;
            Size size = new Size(view.getWidth(), view.getHeight());
            hVar.getClass();
            Intrinsics.checkNotNullParameter(size, "<set-?>");
            com.scandit.datacapture.barcode.internal.module.ui.popover.J j2 = hVar.f4654d;
            j2.getClass();
            Intrinsics.checkNotNullParameter(size, "<set-?>");
            j2.f5538e = size;
        }
    }
}
