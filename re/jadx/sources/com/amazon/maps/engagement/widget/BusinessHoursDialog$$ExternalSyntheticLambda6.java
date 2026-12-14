package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vsagrounding.VsaGroundingView;
import com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan.HelperQRScanView;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientSelectionFragment;
import com.amazon.rabbit.android.presentation.returntostation.returnitemssummary.ReturnItemsSummaryView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursDialog$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursDialog$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BusinessHoursDialog) obj).dismiss();
                break;
            case 1:
                VsaGroundingView._init_$lambda$3((VsaGroundingView) obj, view);
                break;
            case 2:
                HelperQRScanView._init_$lambda$2((HelperQRScanView) obj, view);
                break;
            case 3:
                ((DeliveryRecipientSelectionFragment) obj).lambda$showCashloadModal$0(view);
                break;
            default:
                ReturnItemsSummaryView._init_$lambda$1((ReturnItemsSummaryView) obj, view);
                break;
        }
    }
}
