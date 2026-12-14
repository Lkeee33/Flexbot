package com.amazon.driversafety.telematics;

import com.amazon.meridian.swipebutton.MeridianSwipeButton;
import com.amazon.rabbit.android.data.sync.broadcast.InstantOffersBroadcastReceiver;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class DataCollection$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DataCollection$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DataCollection.setupSensorMockingCapabilities$lambda$0((DataCollection) obj);
                break;
            case 1:
                MeridianSwipeButton.completeSwipe$lambda$0((MeridianSwipeButton) obj);
                break;
            case 2:
                ((InstantOffersBroadcastReceiver) obj).lambda$onInstantOffersOff$0();
                break;
            default:
                ((BasicSelfieCaptureViewController) obj).isFinalizingCoverAnimatingIn = false;
                break;
        }
    }
}
