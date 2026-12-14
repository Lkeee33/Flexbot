package com.amazon.rabbit.android.shared.dialog;

import android.view.View;
import com.amazon.feedback.brics.DeliveryInstructionFeedbackIngressView;
import com.amazon.rabbit.android.answerquestion.singleselect.SingleSelectAnswerQuestionView;
import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;
import com.amazon.rabbit.incidentreport.presentation.WhoWasInvolvedRenderer;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class SupportFullscreenDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SupportFullscreenDialog$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SupportFullscreenDialog.closeListener$lambda$0((SupportFullscreenDialog) obj, view);
                break;
            case 1:
                DeliveryInstructionFeedbackIngressView.render$lambda$0((DeliveryInstructionFeedbackIngressView) obj, view);
                break;
            case 2:
                SingleSelectAnswerQuestionView._init_$lambda$1((SingleSelectAnswerQuestionView) obj, view);
                break;
            case 3:
                ((PickupStopArrivalFragment) obj).lambda$onCreateView$2(view);
                break;
            case 4:
                WhoWasInvolvedRenderer.createDeleteModalButtonLayout$lambda$0((WhoWasInvolvedRenderer) obj, view);
                break;
            default:
                PerfMonitorOverlayView.createToolbarDialog$lambda$8((PerfMonitorOverlayView) obj, view);
                break;
        }
    }
}
