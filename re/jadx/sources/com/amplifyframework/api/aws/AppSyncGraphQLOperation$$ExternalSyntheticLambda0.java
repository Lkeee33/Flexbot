package com.amplifyframework.api.aws;

import com.amazon.driversafety.enforcement.manager.EnforcementManager;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientsFragment;
import com.withpersona.sdk2.inquiry.selfie.view.OldSelfieOverlayView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class AppSyncGraphQLOperation$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AppSyncGraphQLOperation$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AppSyncGraphQLOperation) obj).dispatchRequest();
                break;
            case 1:
                EnforcementManager.reset$lambda$0((EnforcementManager) obj);
                break;
            case 2:
                ((DeliveryRecipientsFragment) obj).lambda$showAddressImages$2();
                break;
            default:
                OldSelfieOverlayView.switchAnimation$lambda$17$lambda$16$lambda$15$lambda$14((Function0) obj);
                break;
        }
    }
}
