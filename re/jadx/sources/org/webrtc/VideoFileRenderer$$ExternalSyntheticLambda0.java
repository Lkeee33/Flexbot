package org.webrtc;

import com.amazon.rabbit.android.forwardnode.presentation.loadingscreen.WaitForItineraryRefreshTaskHandlerRouter;
import com.amazon.rabbit.android.presentation.scan.barcode.EMDKLaserScannerFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class VideoFileRenderer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ VideoFileRenderer$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((VideoFileRenderer) this.f$0).lambda$onFrame$0((VideoFrame) this.f$1);
                break;
            case 1:
                WaitForItineraryRefreshTaskHandlerRouter.callTSMS$lambda$0((WaitForItineraryRefreshTaskHandlerRouter) this.f$0, (String) this.f$1);
                break;
            default:
                ((EMDKLaserScannerFragment) this.f$0).lambda$processBarcode$0((String) this.f$1);
                break;
        }
    }
}
