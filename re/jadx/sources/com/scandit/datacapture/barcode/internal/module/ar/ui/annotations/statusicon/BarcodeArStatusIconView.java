package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.statusicon;

import android.widget.RelativeLayout;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.scandit.datacapture.barcode.ar.ui.annotations.statusicon.BarcodeArStatusIconAnnotationAnchor;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.common.geometry.Size2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArStatusIconView extends RelativeLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarcodeArStatusIconView() {
        super(null);
        Intrinsics.checkNotNullParameter(null, "context");
        Intrinsics.checkNotNullParameter(null, OptionalModuleUtils.BARCODE);
        new com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.tip.a(null);
        new a();
        throw null;
    }

    public static final /* synthetic */ BarcodeArStatusIconAnnotationAnchor a(BarcodeArStatusIconView barcodeArStatusIconView) {
        barcodeArStatusIconView.getClass();
        return null;
    }

    public static final /* synthetic */ Quadrilateral b(BarcodeArStatusIconView barcodeArStatusIconView) {
        barcodeArStatusIconView.getClass();
        return null;
    }

    public static final /* synthetic */ Size2 c(BarcodeArStatusIconView barcodeArStatusIconView) {
        barcodeArStatusIconView.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
    }
}
