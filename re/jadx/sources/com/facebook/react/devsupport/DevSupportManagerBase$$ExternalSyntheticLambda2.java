package com.facebook.react.devsupport;

import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amplifyframework.predictions.aws.operation.AWSIdentifyOperation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DevSupportManagerBase$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DevSupportManagerBase$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DevSupportManagerBase) obj).reload();
                break;
            case 1:
                RabbitDrawerManager.setKYCVisibilityAndMenuAction$lambda$0$0((RabbitDrawerManager) obj);
                break;
            default:
                ((AWSIdentifyOperation) obj).lambda$startLabelsDetection$1();
                break;
        }
    }
}
