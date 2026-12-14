package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.scandit.datacapture.barcode.ar.ui.annotations.BarcodeArInfoAnnotationDataHolder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class C extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeArInfoAnnotationDataHolder f4068a;

    public C(BarcodeArInfoAnnotationDataHolder barcodeArInfoAnnotationDataHolder) {
        this.f4068a = barcodeArInfoAnnotationDataHolder;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f4068a.f3548b.toPaddingAndCornerRadius$scandit_barcode_capture());
    }
}
