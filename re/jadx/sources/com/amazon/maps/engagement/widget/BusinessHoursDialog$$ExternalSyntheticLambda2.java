package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.activityhub.challenges.widget.bric.ChallengesWidgetView;
import com.amazon.rabbit.android.onroad.presentation.wayfinding.UnscanPackagesDialog;
import com.amazon.rabbit.android.presentation.alert.dialog.CallSupportAgentDialog;
import com.amazon.rabbit.android.presentation.checkin.linkedhelper.linkedhelperdetails.LinkedCheckinHelperDetailsView;
import com.amazon.rabbit.android.presentation.home.dsp.OdometerFragment;
import com.amazon.rabbit.avd.presentation.challengerecipientage.ChallengeRecipientAgeView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursDialog$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursDialog$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BusinessHoursDialog.initializeViews$lambda$0$0((BusinessHoursDialog) obj, view);
                break;
            case 1:
                ChallengesWidgetView._init_$lambda$0((ChallengesWidgetView) obj, view);
                break;
            case 2:
                UnscanPackagesDialog.onViewCreated$lambda$1((UnscanPackagesDialog) obj, view);
                break;
            case 3:
                ((CallSupportAgentDialog) obj).lambda$enableCallSupportDirectly$5(view);
                break;
            case 4:
                LinkedCheckinHelperDetailsView._init_$lambda$1((LinkedCheckinHelperDetailsView) obj, view);
                break;
            case 5:
                ((OdometerFragment) obj).onContinueClicked(view);
                break;
            default:
                ChallengeRecipientAgeView.lambda$3$0((ChallengeRecipientAgeView) obj, view);
                break;
        }
    }
}
