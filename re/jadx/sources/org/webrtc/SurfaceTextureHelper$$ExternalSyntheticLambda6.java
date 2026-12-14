package org.webrtc;

import com.amazon.geospatial.ui.MapViewExpandableWidget;
import com.amazon.rabbit.android.robot.trackrobotmission.TrackRobotMissionView;
import com.scandit.datacapture.core.internal.sdk.feedback.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class SurfaceTextureHelper$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceTextureHelper$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurfaceTextureHelper) obj).lambda$forceFrame$3();
                break;
            case 1:
                ((MapViewExpandableWidget) obj).collapse();
                break;
            case 2:
                TrackRobotMissionView.takeOverTimerRunnable$lambda$0((TrackRobotMissionView) obj);
                break;
            default:
                b.c((b) obj);
                break;
        }
    }
}
