package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.android.answerquestion.freeform.FreeformAnswerQuestionView;
import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda7(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RabbitDrawerManager.setupNetworkLogger$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
            case 1:
                FreeformAnswerQuestionView._init_$lambda$0((FreeformAnswerQuestionView) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            default:
                ((PickupStopArrivalFragment) obj).lambda$onCreateView$0(view);
                break;
        }
    }
}
