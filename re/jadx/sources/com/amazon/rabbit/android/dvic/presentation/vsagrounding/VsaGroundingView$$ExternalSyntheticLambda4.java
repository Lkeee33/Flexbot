package com.amazon.rabbit.android.dvic.presentation.vsagrounding;

import android.view.View;
import com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan.HelperQRScanView;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientSelectionFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class VsaGroundingView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VsaGroundingView$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                VsaGroundingView._init_$lambda$4((VsaGroundingView) obj, view);
                break;
            case 1:
                HelperQRScanView._init_$lambda$3((HelperQRScanView) obj, view);
                break;
            default:
                ((DeliveryRecipientSelectionFragment) obj).lambda$showCashloadModal$1(view);
                break;
        }
    }
}
