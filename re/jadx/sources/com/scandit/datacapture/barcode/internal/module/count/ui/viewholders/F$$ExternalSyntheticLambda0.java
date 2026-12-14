package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.view.View;
import com.amazon.rabbit.android.presentation.alcohol.AgeVerifiedDeliveryFragment;
import com.amazon.rabbit.android.presentation.debug.EditTreatmentOverridesFragment;
import com.amazon.rabbit.android.presentation.home.ScheduledDriverHomeScreenFragment;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class F$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ F$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                F.a((F) obj, view);
                break;
            case 1:
                ((AgeVerifiedDeliveryFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 2:
                EditTreatmentOverridesFragment.onCreateView$lambda$0$4((EditTreatmentOverridesFragment) obj, view);
                break;
            case 3:
                ((ScheduledDriverHomeScreenFragment) obj).startOffersActivity();
                break;
            case 4:
                ((RDSModal) obj).dismiss();
                break;
            default:
                SinglePackageScanView.initView$lambda$0((SinglePackageScanView) obj, view);
                break;
        }
    }
}
