package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.android.answerquestion.taskhandler.AnswerQuestionView;
import com.amazon.rabbit.lmp.earnings.presentation.cashout.bric.CashoutView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class UserConfirmationDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UserConfirmationDialog$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((UserConfirmationDialog) obj).lambda$onCreateDialog$0(view);
                break;
            case 1:
                AnswerQuestionView._init_$lambda$1((AnswerQuestionView) obj, view);
                break;
            default:
                ((CashoutView) obj).cashoutFinalConfirmation();
                break;
        }
    }
}
