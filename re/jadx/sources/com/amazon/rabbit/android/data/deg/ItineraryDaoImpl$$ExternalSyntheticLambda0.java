package com.amazon.rabbit.android.data.deg;

import com.amazon.lastmile.itinerary.models.bundles.StopBundle;
import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ItineraryDaoImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ItineraryDaoImpl$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ItineraryDaoImpl) this.f$0).executeStopAttributesSave((Map) this.f$1);
                break;
            default:
                GuidedNonAmazonLockerActivity.refreshPackageDataAfterReturn$lambda$0$5((GuidedNonAmazonLockerActivity) this.f$0, (StopBundle) this.f$1);
                break;
        }
    }
}
