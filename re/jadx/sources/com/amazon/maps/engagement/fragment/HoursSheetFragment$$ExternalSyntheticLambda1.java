package com.amazon.maps.engagement.fragment;

import android.view.View;
import com.amazon.rabbit.android.answerquestion.taskhandler.AnswerQuestionView;
import com.amazon.rabbit.lmp.earnings.presentation.cashout.bric.CashoutView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class HoursSheetFragment$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HoursSheetFragment$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((HoursSheetFragment) obj).submitFeedback();
                break;
            case 1:
                AnswerQuestionView._init_$lambda$0((AnswerQuestionView) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            default:
                ((CashoutView) obj).cashoutFinalConfirmation();
                break;
        }
    }
}
