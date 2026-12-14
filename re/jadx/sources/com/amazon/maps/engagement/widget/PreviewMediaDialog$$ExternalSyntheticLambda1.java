package com.amazon.maps.engagement.widget;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric.SelfieReviewView;
import com.amazon.flex.scheduling.offers.filterdetails.FilterDetailsView;
import com.amazon.rabbit.android.questionverification.presentation.textquestions.TextQuestionView;
import com.amazon.rabbit.android.robot.pairwithrobot.PairWithRobotIngressFragment;
import com.amazon.rabbit.pickup.pickupsummary.PickupSummaryView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class PreviewMediaDialog$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PreviewMediaDialog$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                PreviewMediaDialog.createSimplePreviewViewStructure$lambda$0$0$1((PreviewMediaDialog) obj, view);
                break;
            case 1:
                SelfieReviewView._init_$lambda$1((SelfieReviewView) obj, view);
                break;
            case 2:
                FilterDetailsView.setOnClickListenerForSeeResults$lambda$0((FilterDetailsView) obj, view);
                break;
            case 3:
                ((AlertDialog) obj).dismiss();
                break;
            case 4:
                ((RDSModal) obj).dismiss();
                break;
            case 5:
                TextQuestionView._init_$lambda$1((TextQuestionView) obj, view);
                break;
            case 6:
                PairWithRobotIngressFragment.onCreateView$lambda$0$0((PairWithRobotIngressFragment) obj, view);
                break;
            default:
                PickupSummaryView.render$lambda$2((PickupSummaryView) obj, view);
                break;
        }
    }
}
