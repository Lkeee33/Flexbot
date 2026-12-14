package com.amazon.driversafety.telematics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.presentation.instant.offers.IOHomeScreenFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class DataCollection$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DataCollection$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DataCollection.addStatusWatcher$lambda$0((DataCollection) this.f$0, (StatusWatcher) this.f$1);
                break;
            default:
                ((IOHomeScreenFragment) this.f$0).lambda$onSwitchInstantOffers$5((RabbitMetric) this.f$1);
                break;
        }
    }
}
