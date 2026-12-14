package com.scandit.datacapture.core.internal.module.ui.hint;

import android.content.Context;
import android.view.View;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.C3002e0;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.Z;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6885a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f6885a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.f6885a).invoke();
                return Unit.INSTANCE;
            default:
                C3002e0 c3002e0 = (C3002e0) this.f6885a;
                z1 z1Var = c3002e0.f4853f;
                Z action = new Z(c3002e0);
                z1Var.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                Context context = z1Var.f4975a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return (View) action.invoke(context);
        }
    }
}
