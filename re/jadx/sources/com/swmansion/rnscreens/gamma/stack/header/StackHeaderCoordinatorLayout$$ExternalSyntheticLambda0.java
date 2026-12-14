package com.swmansion.rnscreens.gamma.stack.header;

import com.amazon.rabbit.android.presentation.biometrics.sentinel.blockingV1.SentinelBlockingV1Interactor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class StackHeaderCoordinatorLayout$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StackHeaderCoordinatorLayout$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                StackHeaderCoordinatorLayout.onHeaderConfigChange$lambda$0$0((StackHeaderCoordinatorLayout) obj);
                break;
            default:
                ((SentinelBlockingV1Interactor) obj).presentRejectedMessage();
                break;
        }
    }
}
