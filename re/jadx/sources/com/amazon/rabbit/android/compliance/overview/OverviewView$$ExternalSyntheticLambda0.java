package com.amazon.rabbit.android.compliance.overview;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.UnqualifiedRewardsTierFragment;
import com.amazon.lastmile.incidentreport.presentation.NeedEmergencyHelpPresenter;
import com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistView;
import com.amazon.rabbit.android.securedelivery.performconsentcheck.PerformConsentCheckView;
import com.amazon.rabbit.incidentreport.presentation.NeedEmergencyHelpRenderer;
import com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class OverviewView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OverviewView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                OverviewView._init_$lambda$1((OverviewView) obj, view);
                break;
            case 1:
                UnqualifiedRewardsTierFragment.attachOnClickButtonListener$lambda$2((UnqualifiedRewardsTierFragment) obj, view);
                break;
            case 2:
                ReplenishmentsChecklistView._init_$lambda$1((ReplenishmentsChecklistView) obj, view);
                break;
            case 3:
                PerformConsentCheckView._init_$lambda$0((PerformConsentCheckView) obj, view);
                break;
            case 4:
                NeedEmergencyHelpRenderer.renderModel$lambda$0$0((NeedEmergencyHelpPresenter.Model) obj, view);
                break;
            default:
                SignInPasswordView._init_$lambda$1((SignInPasswordView) obj, view);
                break;
        }
    }
}
