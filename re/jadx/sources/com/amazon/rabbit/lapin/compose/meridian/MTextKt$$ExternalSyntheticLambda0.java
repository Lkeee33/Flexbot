package com.amazon.rabbit.lapin.compose.meridian;

import android.view.View;
import com.amazon.rabbit.android.accesspoints.presentation.reconcileundelivered.ReconcileUndeliveredView;
import com.amazon.rabbit.android.delivery.displaydeliverysummary.DisplayDeliverySummaryView;
import com.amazon.rabbit.android.presentation.view.MultipleAccessCodesView;
import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class MTextKt$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MTextKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                ReconcileUndeliveredView.render$lambda$0((ReconcileUndeliveredView) obj, view);
                break;
            case 2:
                DisplayDeliverySummaryView.render$lambda$0((DisplayDeliverySummaryView) obj, view);
                break;
            case 3:
                ((MultipleAccessCodesView) obj).lambda$inflateView$1(view);
                break;
            default:
                ((ChallengeVerificationView) obj).resendChallengeCode();
                break;
        }
    }
}
