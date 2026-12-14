package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanView;
import com.amazon.rabbit.android.presentation.autoassign.waiting.AutoAssignWaitView;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursEditFragment;
import com.amazon.rabbit.android.presentation.virtualid.PhotoUploadCaptureActivity;
import com.amazon.rabbit.android.securedelivery.performsecuredeliverylockaction.PerformSecureDeliveryLockActionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda23 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda23(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RabbitDrawerManager.setFeedbackVisibilityAndMenuAction$lambda$0((RabbitDrawerManager) obj, view);
                break;
            case 1:
                LHYScanView._init_$lambda$4((LHYScanView) obj, view);
                break;
            case 2:
                AutoAssignWaitView.proceedToScanClickListener$lambda$0((AutoAssignWaitView) obj, view);
                break;
            case 3:
                ((BusinessHoursEditFragment) obj).lambda$onCreateView$0(view);
                break;
            case 4:
                ((PhotoUploadCaptureActivity) obj).openWirelessSettings();
                break;
            default:
                PerformSecureDeliveryLockActionView._init_$lambda$0((PerformSecureDeliveryLockActionView) obj, view);
                break;
        }
    }
}
