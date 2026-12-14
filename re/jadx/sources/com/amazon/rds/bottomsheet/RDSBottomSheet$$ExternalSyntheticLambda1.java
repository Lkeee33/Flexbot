package com.amazon.rds.bottomsheet;

import android.view.View;
import com.amazon.flex.scheduling.ui.dialog.CourtesyPaymentDialogActivity;
import com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.EWayBillDetailsView;
import com.amazon.rabbit.android.onroad.presentation.stopsummary.StopSummaryView;
import com.amazon.rabbit.android.presentation.alcohol.ChallengeVerifiedDeliveryFragment;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class RDSBottomSheet$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSBottomSheet$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RDSBottomSheet) obj).dismissBottomSheet();
                break;
            case 1:
                CourtesyPaymentDialogActivity.bind$lambda$1$0((CourtesyPaymentDialogActivity) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            case 3:
                EWayBillDetailsView.nextClickListener$lambda$0((EWayBillDetailsView) obj, view);
                break;
            case 4:
                StopSummaryView._init_$lambda$1((StopSummaryView) obj, view);
                break;
            case 5:
                ((ChallengeVerifiedDeliveryFragment) obj).lambda$onViewCreated$0(view);
                break;
            default:
                SinglePackageScanView.initView$lambda$2((SinglePackageScanView) obj, view);
                break;
        }
    }
}
