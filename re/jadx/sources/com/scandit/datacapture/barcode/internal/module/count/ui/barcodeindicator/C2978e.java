package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import com.scandit.datacapture.barcode.batch.data.TrackedBarcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2978e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackedBarcode f4352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f4353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4354c;

    public C2978e(TrackedBarcode barcode, V overlayInfo, float f2) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(overlayInfo, "overlayInfo");
        this.f4352a = barcode;
        this.f4353b = overlayInfo;
        this.f4354c = f2;
    }
}
