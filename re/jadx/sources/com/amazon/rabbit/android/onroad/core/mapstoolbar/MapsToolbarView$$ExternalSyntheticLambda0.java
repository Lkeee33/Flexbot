package com.amazon.rabbit.android.onroad.core.mapstoolbar;

import android.view.View;
import com.amazon.driversafety.rabbit.enforcement.atstopsummary.AtStopSummaryView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.keyreturn.LockboxKeyReturnView;
import com.amazon.rabbit.android.presentation.arrivalscan.DischargeQRCodeDialogFragment;
import com.amazon.rabbit.doorstepservices.presentation.fresh.confirminvoicereconciliation.ConfirmInvoiceReconciliationView;
import com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class MapsToolbarView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapsToolbarView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MapsToolbarView.lambda$0$0((MapsToolbarView) obj, view);
                break;
            case 1:
                AtStopSummaryView._init_$lambda$0((AtStopSummaryView) obj, view);
                break;
            case 2:
                LockboxKeyReturnView.lambda$0$0((LockboxKeyReturnView) obj, view);
                break;
            case 3:
                ((DischargeQRCodeDialogFragment) obj).dismiss();
                break;
            case 4:
                ConfirmInvoiceReconciliationView._init_$lambda$0((ConfirmInvoiceReconciliationView) obj, view);
                break;
            default:
                RouteScanInstructionsView._init_$lambda$0((RouteScanInstructionsView) obj, view);
                break;
        }
    }
}
