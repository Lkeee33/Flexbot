package com.scandit.datacapture.barcode.ar.ui;

import com.scandit.datacapture.barcode.data.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class m extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Barcode p0 = (Barcode) obj;
        Function1 p1 = (Function1) obj2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        BarcodeArView.access$requestAnnotation((BarcodeArView) this.receiver, p0, p1);
        return Unit.INSTANCE;
    }
}
