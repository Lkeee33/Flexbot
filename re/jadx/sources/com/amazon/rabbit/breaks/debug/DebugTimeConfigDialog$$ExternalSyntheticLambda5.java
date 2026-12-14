package com.amazon.rabbit.breaks.debug;

import android.view.View;
import com.amazon.rabbit.android.payments.presentation.row.paymentsummary.bric.ShowPaymentSummaryView;
import com.amazon.rabbit.android.presentation.arrivalscan.ArrivalScanInstructionsDialog;
import com.amazon.rabbit.android.presentation.permissions.RequestPermissionsView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.C3023x;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class DebugTimeConfigDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DebugTimeConfigDialog$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DebugTimeConfigDialog) obj).showTimePicker();
                break;
            case 1:
                ShowPaymentSummaryView.render$lambda$0((ShowPaymentSummaryView) obj, view);
                break;
            case 2:
                ArrivalScanInstructionsDialog.onCreateView$lambda$0((ArrivalScanInstructionsDialog) obj, view);
                break;
            case 3:
                RequestPermissionsView.render$lambda$2((RequestPermissionsView) obj, view);
                break;
            default:
                C3023x.a((C3023x) obj, view);
                break;
        }
    }
}
