package com.scandit.datacapture.core.ui.control;

import android.content.Context;
import android.view.View;
import com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.p;
import com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.r;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7511a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f7511a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TorchSwitchControl.access$showImageForCurrentTorchState((TorchSwitchControl) this.f7511a);
                return Unit.INSTANCE;
            default:
                r rVar = (r) this.f7511a;
                z1 z1Var = rVar.f4626c;
                p action = new p(rVar, 0);
                z1Var.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                Context context = z1Var.f4975a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return (View) action.invoke(context);
        }
    }
}
