package com.scandit.datacapture.barcode.ar.ui;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.ui.DataCaptureView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class n extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Quadrilateral p0 = (Quadrilateral) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((DataCaptureView) this.receiver).mapFrameQuadrilateralToView(p0);
    }
}
