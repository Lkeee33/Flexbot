package com.scandit.datacapture.barcode.ar.capture;

import android.content.Context;
import android.view.View;
import com.scandit.datacapture.barcode.capture.o;
import com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSession;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.P;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.X;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class c extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3455a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f3455a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new BarcodeArSessionProxyAdapter((NativeBarcodeArSession) ((BarcodeArSession) this.f3455a).f3447a.invoke());
            case 1:
                ((o) this.f3455a).invoke();
                return Unit.INSTANCE;
            default:
                X x2 = (X) this.f3455a;
                z1 z1Var = x2.f4810d;
                P action = new P(x2);
                z1Var.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                Context context = z1Var.f4975a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return (View) action.invoke(context);
        }
    }
}
