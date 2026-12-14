package com.amazon.rabbit.android.guidance.spotlight.bric;

import android.view.View;
import com.amazon.flex.scheduling.instantoffers.ui.alerts.InstantOfferErrorDialog;
import com.amazon.rabbit.android.dvic.business.avi.utils.ScanStateAVI;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable.AviAvailableView;
import com.amazon.rabbit.android.presentation.bottledeposit.DepositItemRouter;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ShowSpotlightDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ShowSpotlightDialog$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ShowSpotlightDialog.render$lambda$0$0((ShowSpotlightDialog) this.f$0, (ShowSpotlightViewState) this.f$1, view);
                break;
            case 1:
                InstantOfferErrorDialog.lambda$1$0((Function0) this.f$0, (InstantOfferErrorDialog) this.f$1, view);
                break;
            case 2:
                AviAvailableView.setupMainButton$lambda$0((ScanStateAVI) this.f$0, (AviAvailableView) this.f$1, view);
                break;
            default:
                DepositItemRouter.showWorkflowCompletionModal$lambda$0$1$0((DepositItemRouter) this.f$0, (RDSModal) this.f$1, view);
                break;
        }
    }
}
