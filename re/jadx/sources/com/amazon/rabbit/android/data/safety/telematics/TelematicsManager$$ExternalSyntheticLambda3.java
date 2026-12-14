package com.amazon.rabbit.android.data.safety.telematics;

import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionReconnectSyncTrigger;
import com.scandit.datacapture.barcode.hardwarebutton.HardwareButtonKeyListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class TelematicsManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TelematicsManager$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TelematicsManager.onOnDuty$lambda$2((TelematicsManager) obj);
                break;
            case 1:
                ((RouteInjectionReconnectSyncTrigger) obj).kickSync(0);
                break;
            default:
                HardwareButtonKeyListener.a((HardwareButtonKeyListener) obj);
                break;
        }
    }
}
