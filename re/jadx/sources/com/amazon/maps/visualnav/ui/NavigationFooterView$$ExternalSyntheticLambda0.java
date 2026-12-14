package com.amazon.maps.visualnav.ui;

import android.view.View;
import com.amazon.maps.engagement.fragment.DeliveryInstructionSheetFragment;
import com.amazon.rabbit.android.answerquestion.multiplechoice.MultipleSelectAnswerQuestionView;
import com.amazon.rabbit.android.presentation.biometrics.liveness.LivenessCheckView;
import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NavigationFooterView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationFooterView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NavigationFooterView.initializeListeners$lambda$0((NavigationFooterView) obj, view);
                break;
            case 1:
                ((DeliveryInstructionSheetFragment) obj).submitFeedback();
                break;
            case 2:
                MultipleSelectAnswerQuestionView._init_$lambda$1((MultipleSelectAnswerQuestionView) obj, view);
                break;
            case 3:
                LivenessCheckView.lambda$1$0((LivenessCheckView) obj, view);
                break;
            default:
                ((PickupStopArrivalFragment) obj).lambda$onCreateView$1(view);
                break;
        }
    }
}
