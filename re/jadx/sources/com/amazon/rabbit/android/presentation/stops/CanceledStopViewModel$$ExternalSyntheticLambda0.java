package com.amazon.rabbit.android.presentation.stops;

import com.amazon.rabbit.android.presentation.itemverification.VerifyItemsFailureSummaryFragment;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class CanceledStopViewModel$$ExternalSyntheticLambda0 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CanceledStopViewModel$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return CanceledStopViewModel.bind$lambda$0((CanceledStopViewModel) obj);
            default:
                return VerifyItemsFailureSummaryFragment.onActivityCreated$lambda$0((VerifyItemsFailureSummaryFragment) obj);
        }
    }
}
