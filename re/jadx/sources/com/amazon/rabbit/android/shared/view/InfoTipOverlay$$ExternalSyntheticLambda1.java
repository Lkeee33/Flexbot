package com.amazon.rabbit.android.shared.view;

import android.view.View;
import com.amazon.flex.scheduling.offers.presentation.footerbuttonsview.DoubleButtonsFooterView;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary.SummaryView;
import com.amazon.rabbit.android.presentation.debug.EditTreatmentOverridesFragment;
import com.amazon.rabbit.android.presentation.home.ScheduledDriverHomeScreenFragment;
import com.amazon.rabbit.doorstepservices.presentation.enterpassword.EnterPasswordView;
import com.amazon.rabbit.returns.business.findanassociate.FindAnAssociateView;
import com.amazon.rds.buttonlayout.RDSButtonLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class InfoTipOverlay$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InfoTipOverlay$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                InfoTipOverlay.onAttachedToWindow$lambda$1((InfoTipOverlay) obj, view);
                break;
            case 1:
                DoubleButtonsFooterView.setSecondaryButtonOnClickListener$lambda$0((DoubleButtonsFooterView) obj, view);
                break;
            case 2:
                SummaryView._init_$lambda$0((SummaryView) obj, view);
                break;
            case 3:
                EditTreatmentOverridesFragment.onCreateView$lambda$0$3((EditTreatmentOverridesFragment) obj, view);
                break;
            case 4:
                ((ScheduledDriverHomeScreenFragment) obj).startFlow();
                break;
            case 5:
                EnterPasswordView.showNoInternetModal$lambda$1$0$0((RDSButtonLayout) obj, view);
                break;
            default:
                FindAnAssociateView.proceedToRefreshBtnClickListener$lambda$0((FindAnAssociateView) obj, view);
                break;
        }
    }
}
