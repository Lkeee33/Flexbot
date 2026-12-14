package com.amazon.rabbit.android.presentation.core;

import com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda42 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda42(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RabbitDrawerManager.mLaunchVirtualId$lambda$0$0((RabbitDrawerManager) obj);
                break;
            default:
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$5((PerfMonitorOverlayManager) obj);
                break;
        }
    }
}
