package com.amazon.rabbit.returns.business.instationscan;

import android.view.View;
import com.amazon.rabbit.android.presentation.workschedule.view.ScheduledDayDetailView;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.row.ScanStepRow;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.row.ScanStepViewHolder;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class InStationScanView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ InStationScanView$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                InStationScanView.showInStationScanWarningDialog$lambda$1$0((InStationScanView) this.f$0, (RDSModal) this.f$1, view);
                break;
            case 1:
                ((ScheduledDayDetailView) this.f$0).lambda$onForfeitClicked$5((RDSModal) this.f$1, view);
                break;
            default:
                ScanStepViewHolder.doRender$lambda$0((ScanStepViewHolder) this.f$0, (ScanStepRow) this.f$1, view);
                break;
        }
    }
}
