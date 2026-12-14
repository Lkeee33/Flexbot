package com.amazon.rds.swipebutton;

import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class RDSSwipeButton$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSSwipeButton$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RDSSwipeButton.completeSwipe$lambda$0((RDSSwipeButton) obj);
                break;
            default:
                ((DelayMetCommandHandler) obj).stopWork();
                break;
        }
    }
}
