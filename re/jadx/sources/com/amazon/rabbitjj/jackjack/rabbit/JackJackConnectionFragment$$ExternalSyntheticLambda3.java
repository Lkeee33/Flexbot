package com.amazon.rabbitjj.jackjack.rabbit;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.followinstructionslistoverlay.FollowInstructionsListOverlayDialog;
import com.amazon.rabbit.android.presentation.stops.DeliveryStopArrivalFragment;
import com.amazon.rabbit.android.presentation.wayfinding.WayfindingSelectionFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class JackJackConnectionFragment$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ JackJackConnectionFragment$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                JackJackConnectionFragment.createTroubleshootContentView$lambda$0$1((Function0) obj, view);
                break;
            case 1:
                RabbitDrawerManager.setUpGammaViews$lambda$1((RabbitDrawerManager) obj, view);
                break;
            case 2:
                FollowInstructionsListOverlayDialog._init_$lambda$1((FollowInstructionsListOverlayDialog) obj, view);
                break;
            case 3:
                ((DeliveryStopArrivalFragment) obj).lambda$onCreateView$0(view);
                break;
            default:
                WayfindingSelectionFragment.onViewCreated$lambda$3((WayfindingSelectionFragment) obj, view);
                break;
        }
    }
}
