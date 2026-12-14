package com.facebook.react.uimanager;

import android.hardware.camera2.CameraDevice;
import com.amazon.lastmile.error.reporting.ReactNativeActivityFlagImpl;
import com.amazon.rabbit.android.lasthundredyards.map.MapFragment;
import com.swmansion.gesturehandler.core.FlingGestureHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ViewManagerRegistry$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ViewManagerRegistry$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((ViewManagerRegistry$$ExternalSyntheticLambda4) obj).invoke();
                break;
            case 1:
                ((CameraDevice) obj).close();
                break;
            case 2:
                ((ReactNativeActivityFlagImpl) obj).reset();
                break;
            case 3:
                MapFragment.refreshMapMargins$lambda$0((MapFragment) obj);
                break;
            default:
                ((FlingGestureHandler) obj).fail();
                break;
        }
    }
}
