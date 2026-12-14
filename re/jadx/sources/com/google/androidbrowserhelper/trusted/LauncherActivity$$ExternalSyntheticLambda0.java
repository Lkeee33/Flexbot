package com.google.androidbrowserhelper.trusted;

import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanView;
import com.amazon.rabbit.android.securedelivery.performreturnsproximitycheck.PerformReturnsProximityCheckView;
import com.amplifyframework.predictions.aws.operation.AWSIdentifyOperation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class LauncherActivity$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LauncherActivity$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((LauncherActivity) obj).mBrowserWasLaunched = true;
                break;
            case 1:
                ((LHYScanView) obj).hideLabelInViewBanner(false);
                break;
            case 2:
                PerformReturnsProximityCheckView.render$lambda$1((PerformReturnsProximityCheckView) obj);
                break;
            default:
                ((AWSIdentifyOperation) obj).lambda$startEntitiesDetection$2();
                break;
        }
    }
}
