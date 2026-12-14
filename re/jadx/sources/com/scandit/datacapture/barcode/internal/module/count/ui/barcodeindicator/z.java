package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountBasicOverlayColorScheme;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountBasicOverlayStyle;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.ui.style.Brush;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Quadrilateral f4407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Brush f4408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NativeBarcodeCountBasicOverlayStyle f4410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final NativeBarcodeCountBasicOverlayColorScheme f4411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final W f4413j;

    public z(int i2, int i3, ArrayList trackedBarcodeIdentifiers, Quadrilateral mappedLocation, Brush brush, float f2, NativeBarcodeCountBasicOverlayStyle style, NativeBarcodeCountBasicOverlayColorScheme colorScheme, String data, W status) {
        Intrinsics.checkNotNullParameter(trackedBarcodeIdentifiers, "trackedBarcodeIdentifiers");
        Intrinsics.checkNotNullParameter(mappedLocation, "mappedLocation");
        Intrinsics.checkNotNullParameter(brush, "brush");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        this.f4404a = i2;
        this.f4405b = i3;
        this.f4406c = trackedBarcodeIdentifiers;
        this.f4407d = mappedLocation;
        this.f4408e = brush;
        this.f4409f = f2;
        this.f4410g = style;
        this.f4411h = colorScheme;
        this.f4412i = data;
        this.f4413j = status;
    }
}
