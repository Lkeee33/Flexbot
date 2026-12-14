package com.scandit.datacapture.barcode.internal.module.ar.ui.highlight;

import android.content.Context;
import com.scandit.datacapture.barcode.ar.ui.BarcodeArView$requestHighlight$1;
import com.scandit.datacapture.barcode.ar.ui.highlight.BarcodeArHighlightProvider;
import com.scandit.datacapture.barcode.ar.ui.highlight.BarcodeArRectangleHighlight;
import com.scandit.datacapture.barcode.data.Barcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a implements BarcodeArHighlightProvider {
    @Override // com.scandit.datacapture.barcode.ar.ui.highlight.BarcodeArHighlightProvider
    public final void highlightForBarcode(Context context, Barcode barcode, BarcodeArHighlightProvider.Callback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BarcodeArView$requestHighlight$1) callback).f3472a.invoke(new BarcodeArRectangleHighlight(context, barcode));
    }
}
