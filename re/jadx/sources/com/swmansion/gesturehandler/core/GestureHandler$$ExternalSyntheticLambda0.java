package com.swmansion.gesturehandler.core;

import com.amazon.lastmile.error.reporting.ReactNativeActivityFlagImpl;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOptionView;
import com.facebook.react.uimanager.events.EventDispatcherImpl;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class GestureHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ GestureHandler$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((GestureHandler) obj).cancel();
                break;
            case 1:
                ReactNativeActivityFlagImpl.scheduleReset$lambda$1((ReactNativeActivityFlagImpl) obj);
                break;
            case 2:
                SelectSingleOptionView._init_$lambda$1((SelectSingleOptionView) obj);
                break;
            case 3:
                ((EventDispatcherImpl) obj).stopFrameCallback();
                break;
            default:
                ((BasicSelfieCaptureViewController) obj).isHintBodyAnimatingIn = false;
                break;
        }
    }
}
