package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionRDSModal;
import com.amazon.lastmile.incidentreport.presentation.PhotoReviewPresenter;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursOverviewFragment;
import com.amazon.rabbit.android.presentation.multiturn.waiting.MultiTurnWaitingView;
import com.amazon.rabbit.incidentreport.presentation.PhotoReviewRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda27 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda27(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitDrawerManager) obj).onTriggerANR();
                break;
            case 1:
                ServiceAreaSelectionRDSModal.initializeModalFooter$lambda$2$0((ServiceAreaSelectionRDSModal) obj, view);
                break;
            case 2:
                ((BusinessHoursOverviewFragment) obj).lambda$onCreateView$0(view);
                break;
            case 3:
                MultiTurnWaitingView.checkOutClickListener$lambda$0((MultiTurnWaitingView) obj, view);
                break;
            default:
                PhotoReviewRenderer.renderFooterButtons$lambda$0$0((PhotoReviewPresenter.Model) obj, view);
                break;
        }
    }
}
