package com.scandit.datacapture.barcode.internal.module.count.ui;

import com.amazon.rabbit.android.business.schedulingoffers.GetPooledServiceAreasForProviderRunnable;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class p$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ p$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                p.a((p) obj);
                break;
            case 1:
                ((GetPooledServiceAreasForProviderRunnable) obj).lambda$getPooledServiceAreasForProvider$1();
                break;
            default:
                NavigationActivity.lambda$storeAddressForMapsFeedbackAsync$19((Stop) obj);
                break;
        }
    }
}
