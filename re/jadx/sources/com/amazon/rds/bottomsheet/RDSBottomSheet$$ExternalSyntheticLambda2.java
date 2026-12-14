package com.amazon.rds.bottomsheet;

import android.view.View;
import com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.EWayBillDetailsView;
import com.amazon.rabbit.android.presentation.alcohol.ChallengeVerifiedDeliveryFragment;
import com.amazon.rabbit.android.presentation.capturesignature.CaptureSignatureView;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class RDSBottomSheet$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSBottomSheet$$ExternalSyntheticLambda2(Object obj, int i2) {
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
                ((RDSModal) obj).dismiss();
                break;
            case 2:
                EWayBillDetailsView.previousClickListener$lambda$0((EWayBillDetailsView) obj, view);
                break;
            case 3:
                ((ChallengeVerifiedDeliveryFragment) obj).lambda$onViewCreated$1(view);
                break;
            case 4:
                CaptureSignatureView._init_$lambda$0((CaptureSignatureView) obj, view);
                break;
            default:
                SinglePackageScanView.showDialog$lambda$0((SinglePackageScanView) obj, view);
                break;
        }
    }
}
