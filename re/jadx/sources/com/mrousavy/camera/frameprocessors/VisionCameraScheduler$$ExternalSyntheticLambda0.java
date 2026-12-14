package com.mrousavy.camera.frameprocessors;

import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class VisionCameraScheduler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VisionCameraScheduler$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((VisionCameraScheduler) obj).trigger();
                break;
            case 1:
                GuidedNonAmazonLockerActivity.finishStop$lambda$0((GuidedNonAmazonLockerActivity) obj);
                break;
            default:
                SideSheetBehavior.StateSettlingTracker stateSettlingTracker = (SideSheetBehavior.StateSettlingTracker) obj;
                stateSettlingTracker.isContinueSettlingRunnablePosted = false;
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.viewDragHelper != null && sideSheetBehavior.viewDragHelper.continueSettling(true)) {
                    stateSettlingTracker.continueSettlingToState(stateSettlingTracker.targetState);
                } else if (sideSheetBehavior.state == 2) {
                    sideSheetBehavior.setStateInternal(stateSettlingTracker.targetState);
                }
                break;
        }
    }
}
