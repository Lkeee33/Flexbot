package com.facebook.react.bridge;

import com.amazon.rabbit.android.presentation.scan.ScanditFragment;
import com.amazon.rabbit.android.robot.trackrobotmission.TrackRobotMissionView;
import com.scandit.datacapture.core.internal.sdk.feedback.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CatalystInstanceImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CatalystInstanceImpl$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((CatalystInstanceImpl) obj).lambda$initialize$3();
                break;
            case 1:
                ((ScanditFragment) obj).lambda$initCameraAsyncAndShow$4();
                break;
            case 2:
                TrackRobotMissionView.prolongedTripAlertRunnable$lambda$0((TrackRobotMissionView) obj);
                break;
            default:
                b.a((b) obj);
                break;
        }
    }
}
