package com.scandit.datacapture.barcode.find.ui;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class h implements ScreenSizeCategoryHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScreenSizeCategory f4010d;

    public h() {
        g isTallFormFactor = new g();
        Intrinsics.checkNotNullParameter(isTallFormFactor, "isTallFormFactor");
        this.f4007a = isTallFormFactor;
        this.f4008b = 120;
        this.f4009c = 200;
    }

    public final ScreenSizeCategory getScreenCategory() {
        ScreenSizeCategory screenSizeCategory = this.f4010d;
        if (screenSizeCategory != null) {
            return screenSizeCategory;
        }
        throw new IllegalStateException("An unexpected error occurred setting up views in BarcodeFind. \nThe screen category wasn't initialized while the views are being laid out and \npositioned.                  ");
    }
}
