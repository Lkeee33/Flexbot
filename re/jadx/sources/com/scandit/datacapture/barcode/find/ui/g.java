package com.scandit.datacapture.barcode.find.ui;

import android.util.Size;
import com.scandit.datacapture.barcode.internal.module.ui.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class g extends FunctionReferenceImpl implements Function1 {
    public g() {
        super(1, a.f5486a, a.class, "isTallFormFactor", "isTallFormFactor(Landroid/util/Size;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Size p0 = (Size) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((a) this.receiver).getClass();
        return Boolean.valueOf(a.a(p0));
    }
}
