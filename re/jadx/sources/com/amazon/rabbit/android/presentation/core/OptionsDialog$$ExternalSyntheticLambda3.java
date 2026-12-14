package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingModal;
import com.amazon.rabbit.activityhub.rewards.widget.bric.RewardsWidgetView;
import com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker.ConnectToELockerView;
import com.amazon.rabbit.android.onroad.core.selectexceptionreason.SelectExceptionReasonView;
import com.amazon.rabbit.android.presentation.stopdetail.StopDetailDrawerActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OptionsDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OptionsDialog$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((OptionsDialog) obj).lambda$onCreateView$0(view);
                break;
            case 1:
                PreferredSchedulingModal.initializeModalFooter$lambda$0$1((PreferredSchedulingModal) obj, view);
                break;
            case 2:
                RewardsWidgetView.renderRewardsBodyContent$lambda$1((RewardsWidgetView) obj, view);
                break;
            case 3:
                ConnectToELockerView._init_$lambda$1((ConnectToELockerView) obj, view);
                break;
            case 4:
                SelectExceptionReasonView.render$lambda$2((SelectExceptionReasonView) obj, view);
                break;
            default:
                ((StopDetailDrawerActivity) obj).lambda$onCreate$0(view);
                break;
        }
    }
}
