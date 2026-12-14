package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionRDSModal;
import com.amazon.lastmile.incidentreport.presentation.PhotoPreviewPresenter;
import com.amazon.rabbit.android.presentation.multiturn.success.MultiTurnSuccessView;
import com.amazon.rabbit.incidentreport.presentation.PhotoPreviewRenderer;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputRadioGroupComponentKt;
import com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2RadioButtonBinding;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda26 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda26(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitDrawerManager) obj).onCrashApp();
                break;
            case 1:
                ServiceAreaSelectionRDSModal.initializeModalFooter$lambda$1$1((ServiceAreaSelectionRDSModal) obj, view);
                break;
            case 2:
                MultiTurnSuccessView.checkOutClickListener$lambda$0((MultiTurnSuccessView) obj, view);
                break;
            case 3:
                PhotoPreviewRenderer.renderFooterButtons$lambda$0$1((PhotoPreviewPresenter.Model) obj, view);
                break;
            default:
                InputRadioGroupComponentKt.makeView$lambda$20$lambda$14$lambda$10((Pi2RadioButtonBinding) obj, view);
                break;
        }
    }
}
