package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class e extends FunctionReferenceImpl implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5684a = new e();

    public e() {
        super(1, ToteView.class, "showSub", "showSub()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToteView p0 = (ToteView) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        String str = p0.subBarcode;
        if (str != null && str.length() != 0) {
            p0.f5677c.setAlpha(1.0f);
        }
        return Unit.INSTANCE;
    }
}
