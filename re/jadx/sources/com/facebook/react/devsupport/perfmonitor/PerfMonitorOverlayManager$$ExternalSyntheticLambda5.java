package com.facebook.react.devsupport.perfmonitor;

import com.amazon.rabbit.incidentreport.presentation.TakingPhotoRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PerfMonitorOverlayManager$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PerfMonitorOverlayManager$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                PerfMonitorOverlayManager.enable$lambda$0((PerfMonitorOverlayManager) obj);
                break;
            default:
                TakingPhotoRenderer.access$initializeFotoapparat((TakingPhotoRenderer) obj);
                break;
        }
    }
}
