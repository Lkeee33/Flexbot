package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionRDSModal;
import com.amazon.lastmile.incidentreport.presentation.PhotoPreviewPresenter;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.serviceschecklist.ServicesChecklistView;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursEditFragment;
import com.amazon.rabbit.android.presentation.multiturn.failure.MultiTurnFailureView;
import com.amazon.rabbit.android.presentation.virtualid.PhotoUploadEntryActivity;
import com.amazon.rabbit.incidentreport.presentation.PhotoPreviewRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda25 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda25(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RabbitDrawerManager.mLaunchVirtualId$lambda$0((RabbitDrawerManager) obj, view);
                break;
            case 1:
                ServiceAreaSelectionRDSModal.initializeModalFooter$lambda$1$0((ServiceAreaSelectionRDSModal) obj, view);
                break;
            case 2:
                ServicesChecklistView._init_$lambda$1((ServicesChecklistView) obj, view);
                break;
            case 3:
                ((BusinessHoursEditFragment) obj).lambda$onCreateView$2(view);
                break;
            case 4:
                MultiTurnFailureView.checkOutClickListener$lambda$0((MultiTurnFailureView) obj, view);
                break;
            case 5:
                ((PhotoUploadEntryActivity) obj).onTakePhotoPressed();
                break;
            default:
                PhotoPreviewRenderer.renderFooterButtons$lambda$0$0((PhotoPreviewPresenter.Model) obj, view);
                break;
        }
    }
}
