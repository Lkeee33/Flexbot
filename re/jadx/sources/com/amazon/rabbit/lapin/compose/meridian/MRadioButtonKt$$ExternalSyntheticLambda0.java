package com.amazon.rabbit.lapin.compose.meridian;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingModal;
import com.amazon.rabbit.activityhub.rewards.widget.bric.RewardsWidgetView;
import com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers.ConnectToCoreBleView;
import com.amazon.rabbit.android.presentation.view.FloatingViewService;
import com.amazon.rabbit.business.checkininfo.CheckinInfoFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class MRadioButtonKt$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MRadioButtonKt$$ExternalSyntheticLambda0(Object obj, int i2) {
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
                PreferredSchedulingModal.initializeModalFooter$lambda$0$0((PreferredSchedulingModal) obj, view);
                break;
            case 2:
                RewardsWidgetView.renderRewardsBodyContent$lambda$0$0((RewardsWidgetView) obj, view);
                break;
            case 3:
                ConnectToCoreBleView._init_$lambda$1((ConnectToCoreBleView) obj, view);
                break;
            case 4:
                ((FloatingViewService) obj).onAppIconClick();
                break;
            default:
                CheckinInfoFragment.setUpPrimaryButton$lambda$0((CheckinInfoFragment) obj, view);
                break;
        }
    }
}
