package com.amazon.rabbit.android.eventbus.base;

import androidx.fragment.app.FragmentActivity;
import com.amazon.rabbit.android.react.FragmentHostLayout;
import com.amazon.rabbit.android.react.IndigoHomeUpdatesViewManager;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.z1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class MetricsEventBus$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MetricsEventBus$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MetricsEventBus$$ExternalSyntheticLambda0(Function1 function1, z1 z1Var) {
        this.$r8$classId = 2;
        this.f$0 = (Lambda) function1;
        this.f$1 = z1Var;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                super/*com.squareup.otto.Bus*/.register(this.f$1);
                break;
            case 1:
                IndigoHomeUpdatesViewManager.createViewInstance$lambda$1((FragmentActivity) this.f$0, (FragmentHostLayout) this.f$1);
                break;
            default:
                z1.a((Function1) this.f$0, (z1) this.f$1);
                break;
        }
    }
}
